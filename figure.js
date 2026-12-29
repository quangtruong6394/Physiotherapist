/* The jointed wooden figure. Needs vendor/three.min.js.
   Figure.mount(canvas, {onPick, onFrame}) returns {select(area), pose(area, amount), canvas}. */
const Figure = (() => {
  // Rotations in radians. Pairs are [x, y, z] per joint; L/R apply to one side, a bare name to both.
  // z on shoulders and hips means "away from the body" on either side.
  const REST = { shoulder: [0, 0, .16], elbow: [-.22, 0, 0], hip: [0, 0, .07] };
  const POSES = {
    neck:     { yaw: .15, swing: true, neck: [0, .95, 0], shoulder: [0, 0, .16], elbow: [-.22, 0, 0] },
    shoulder: { yaw: .35, shoulder: [-.25, 0, 2.3], elbow: [-.12, 0, 0] },
    elbow:    { yaw: .75, elbow: [-2.15, 0, 0], shoulder: [-.12, 0, .16] },
    wrist:    { yaw: .95, swing: true, wrist: [.95, 0, 0], shoulder: [-1.35, 0, .1], elbow: [-.1, 0, 0], hold: ['shoulder', 'elbow'] },
    back:     { yaw: 1.15, pelvis: [1.0, 0, 0], hip: [-1.28, 0, .07], knee: [.42, 0, 0], ankle: [-.14, 0, 0], shoulder: [-1.0, 0, .1], neck: [-.25, 0, 0], elbow: [-.1, 0, 0] },
    hip:      { yaw: .1, hipR: [0, 0, .8], hipL: [0, 0, .03], pelvis: [0, 0, .06], shoulder: [0, 0, .6], elbow: [-.3, 0, 0] },
    knee:     { yaw: 1.0, pelvis: [.6, 0, 0], hip: [-1.75, 0, .14], knee: [1.75, 0, 0], ankle: [-.6, 0, 0], shoulder: [-2.0, 0, .08], neck: [-.35, 0, 0], elbow: [-.1, 0, 0] },
    ankle:    { yaw: 1.0, ankle: [.62, 0, 0], shoulder: [-.2, 0, .42], elbow: [-.3, 0, 0] },
    run:      { yaw: 1.15, toe: -.2, pelvis: [.18, 0, 0], hipR: [-1.45, 0, .03], kneeR: [1.6, 0, 0], ankleR: [-.1, 0, 0], hipL: [.32, 0, .03], kneeL: [.18, 0, 0], ankleL: [.1, 0, 0],
                shoulderL: [-.95, 0, .1], elbowL: [-1.6, 0, 0], shoulderR: [.75, 0, .12], elbowR: [-1.5, 0, 0] },
    sore:     { yaw: .45, shoulderR: [-1.7, 0, .75], elbowR: [-2.45, 0, 0], shoulderL: [0, 0, .16], neck: [.12, .1, -.26], elbowL: [-.3, 0, 0] },
    reach:    { yaw: 1.2, shoulderR: [-1.95, 0, .1], shoulderL: [-.2, 0, .3], chest: [-.08, 0, .1], neck: [-.3, 0, 0], ankle: [.3, 0, 0], elbow: [-.1, 0, 0] }
  };
  const PICK = { neck: ['neck'], shoulder: ['shoulderL', 'shoulderR'], elbow: ['elbowL', 'elbowR'], wrist: ['wristL', 'wristR'],
                 back: ['chest'], hip: ['hipL', 'hipR'], knee: ['kneeL', 'kneeR'], ankle: ['ankleL', 'ankleR'] };
  const MARK = { hip: 'hipR', back: 'chest', neck: 'neck' };

  function woodTexture() {
    const c = document.createElement('canvas'); c.width = 256; c.height = 512;
    const g = c.getContext('2d');
    g.fillStyle = '#e3ae6c'; g.fillRect(0, 0, 256, 512);
    let seed = 7; const rnd = () => (seed = seed * 16807 % 2147483647) / 2147483647;
    for (let i = 0; i < 70; i++) {
      const x = rnd() * 256, w = 2 + rnd() * 7, k = rnd() * 6;
      g.strokeStyle = rnd() > .4 ? `rgba(150,84,32,${.05 + rnd() * .15})` : `rgba(255,226,170,${.1 + rnd() * .2})`;
      g.lineWidth = w; g.beginPath();
      for (let y = 0; y <= 512; y += 16) g.lineTo(x + Math.sin(y / 90 + k) * w * 1.4, y);
      g.stroke();
    }
    const t = new THREE.CanvasTexture(c); t.colorSpace = THREE.SRGBColorSpace; t.wrapS = THREE.RepeatWrapping; return t;
  }

  function mount(canvas, opts = {}) {
    const renderer = new THREE.WebGLRenderer({ canvas, antialias: true, alpha: true, preserveDrawingBuffer: !!opts.still });
    renderer.shadowMap.enabled = true; renderer.shadowMap.type = THREE.PCFSoftShadowMap;
    const scene = new THREE.Scene(), cam = new THREE.PerspectiveCamera(26, 1, .1, 30);
    scene.add(new THREE.HemisphereLight(0xe4f2ff, 0xc99a3a, 1.7));
    const sun = new THREE.DirectionalLight(0xfff0d8, 2.7); sun.position.set(-1.5, 4.6, 2.6); sun.castShadow = true;
    sun.shadow.mapSize.set(1024, 1024); sun.shadow.radius = 5; sun.shadow.bias = -.0006; sun.shadow.normalBias = .012;
    Object.assign(sun.shadow.camera, { left: -1.6, right: 1.6, top: 2, bottom: -1.6 }); scene.add(sun);
    const rim = new THREE.DirectionalLight(0xbfe0ff, 1.1); rim.position.set(3, 2, -3); scene.add(rim);

    const tex = woodTexture();
    const wood = new THREE.MeshStandardMaterial({ map: tex, roughness: .52 });
    const dark = new THREE.MeshStandardMaterial({ map: tex, color: 0xb98a63, roughness: .6 });
    const red = new THREE.MeshStandardMaterial({ color: 0xe23a1e, roughness: .32 });
    const solid = m => { m.castShadow = m.receiveShadow = true; return m; };

    const turn = new THREE.Group(), J = {}; scene.add(turn);
    const joint = (name, parent, x, y, z, r) => {
      const g = new THREE.Group(); g.position.set(x, y, z); parent.add(g);
      if (r) g.add(g.userData.ball = solid(new THREE.Mesh(new THREE.SphereGeometry(r, 32, 24), red)));
      return J[name] = g;
    };
    // A piece of wood turned on a lathe: points are [radius, height]
    const lathe = (parent, pts, flat = 1, mat = wood) => {
      const curve = new THREE.SplineCurve(pts.map(p => new THREE.Vector2(p[0], p[1])));
      const m = solid(new THREE.Mesh(new THREE.LatheGeometry(curve.getPoints(40).map(p => new THREE.Vector2(Math.max(p.x, 0), p.y)), 40), mat));
      m.scale.z = flat; parent.add(m); return m;
    };
    const limb = (parent, len, a, b, c) => lathe(parent, [[0, -len + .025], [c * .8, -len + .03], [c, -len + .07], [(b + c) / 2, -len * .62], [b, -len * .32], [a, -.05], [a * .7, -.022], [0, -.018]]);

    const pelvis = joint('pelvis', turn, 0, .94, 0);
    lathe(pelvis, [[0, -.085], [.07, -.08], [.135, -.03], [.14, .02], [.1, .07], [.05, .085], [0, .087]], .72);
    const chest = joint('chest', pelvis, 0, .125, 0, .062);
    lathe(chest, [[0, .035], [.06, .04], [.105, .08], [.135, .17], [.165, .27], [.15, .335], [.08, .372], [0, .378]], .64);
    const neck = joint('neck', chest, 0, .405, 0, .042);
    lathe(neck, [[0, .02], [.035, .025], [.066, .065], [.09, .15], [.082, .215], [.045, .262], [0, .272]], 1.12);
    for (const [side, s] of [['L', 1], ['R', -1]]) {
      const sh = joint('shoulder' + side, chest, s * .2, .29, 0, .052); limb(sh, .29, .045, .05, .034);
      const el = joint('elbow' + side, sh, 0, -.29, 0, .037); limb(el, .255, .036, .04, .025);
      const wr = joint('wrist' + side, el, 0, -.255, 0, .027);
      lathe(wr, [[0, -.175], [.02, -.17], [.034, -.13], [.04, -.08], [.028, -.03], [0, -.018]], .5).rotation.y = Math.PI / 2;
      const thumb = lathe(wr, [[0, -.08], [.012, -.075], [.014, -.04], [0, 0]]); thumb.position.set(0, -.045, .026); thumb.rotation.x = -.5;
      const hp = joint('hip' + side, pelvis, s * .088, -.055, 0, .062); limb(hp, .42, .066, .07, .043);
      const kn = joint('knee' + side, hp, 0, -.42, 0, .047); limb(kn, .385, .042, .054, .03);
      const an = joint('ankle' + side, kn, 0, -.385, 0, .036);
      const f = solid(new THREE.Mesh(new THREE.SphereGeometry(1, 32, 24), wood)); f.scale.set(.047, .038, .125); f.position.set(0, -.045, .055); an.add(f);
      for (const [n, z] of [['toe', .13], ['heel', -.045]]) { const p = new THREE.Object3D(); p.position.set(0, -.083, z); an.add(p); J[n + side] = p; }
    }
    // Turned base, and the soft shadow it throws on the ground
    const base = lathe(turn, [[.43, -.1], [.435, -.08], [.405, -.055], [.42, -.03], [.41, -.008], [.38, 0], [.2, 0], [0, 0]], 1, dark);
    base.castShadow = false;
    const ground = new THREE.Mesh(new THREE.PlaneGeometry(6, 6), new THREE.ShadowMaterial({ opacity: .3 }));
    ground.rotation.x = -Math.PI / 2; ground.position.y = -.1; ground.receiveShadow = true; ground.visible = !opts.still; scene.add(ground);

    const hits = [];
    for (const area in PICK) for (const n of PICK[area]) {
      const h = new THREE.Mesh(new THREE.SphereGeometry(.105), new THREE.MeshBasicMaterial({ visible: false })); h.userData.area = area; J[n].add(h); hits.push(h);
    }

    const names = Object.keys(J).filter(n => !/toe|heel/.test(n)), cur = {};
    names.forEach(n => cur[n] = [0, 0, 0]);
    const lookup = (p, n) => p[n] || p[n.replace(/[LR]$/, '')];
    const v = new THREE.Vector3();
    let area = 'shoulder', yaw = .35, drag = 0, start = 0;

    function apply(name, amount, k) {
      const p = POSES[name];
      for (const n of names) {
        const rest = lookup(REST, n) || [0, 0, 0], to = lookup(p, n) || rest, plain = n.replace(/[LR]$/, '');
        const a = p.hold && p.hold.includes(plain) ? 1 : amount;
        for (let i = 0; i < 3; i++) cur[n][i] += (rest[i] + (to[i] - rest[i]) * a - cur[n][i]) * k;
        const mirror = n.endsWith('R') ? -1 : 1;
        J[n].rotation.set(cur[n][0], cur[n][1], cur[n][2] * mirror);
      }
      // Keep the lowest foot on the base and the left toe where it stands
      pelvis.position.set(0, .94, 0); turn.updateMatrixWorld(true);
      const at = n => turn.worldToLocal(J[n].getWorldPosition(v.clone()));
      const toe = at('toeL');
      pelvis.position.set(.115 - toe.x, .94 - Math.min(toe.y, at('toeR').y, at('heelL').y, at('heelR').y), (p.toe ?? .1) - toe.z);
      turn.rotation.y = yaw + drag;
    }
    function size() {
      const w = canvas.clientWidth, h = canvas.clientHeight; if (!w || !h) return;
      renderer.setPixelRatio(opts.still ? 1 : Math.min(devicePixelRatio, 2)); renderer.setSize(w, h, false);
      cam.aspect = w / h; const t = Math.tan(cam.fov * Math.PI / 360);
      const d = Math.max(2.2 / 2 / t, 1.62 / 2 / t / cam.aspect);
      cam.position.set(0, 1.12, d); cam.lookAt(0, .87, 0); cam.updateProjectionMatrix();
    }
    function draw() {
      const picked = PICK[area] || [];
      names.forEach(n => J[n].userData.ball && J[n].userData.ball.scale.setScalar(!opts.still && picked.includes(n) ? 1.28 : 1));
      renderer.render(scene, cam);
      if (opts.onFrame && PICK[area]) {
        J[MARK[area] || area + 'L'].getWorldPosition(v).project(cam);
        opts.onFrame((v.x + 1) / 2 * canvas.clientWidth, (1 - v.y) / 2 * canvas.clientHeight);
      }
    }
    const api = {
      canvas,
      select(a) { area = a; drag = 0; start = performance.now(); if (still) api.pose(a, .9); },
      pose(a, amount) { area = a; yaw = POSES[a].yaw; size(); apply(a, amount, 1); draw(); }
    };
    const still = opts.still || matchMedia('(prefers-reduced-motion: reduce)').matches;
    size();
    if (opts.still) return api;

    let on = true, last = 0;
    function tick(now) {
      if (!on) return;
      const dt = Math.min((now - last) / 1000, .05); last = now;
      const s = (now - start) / 1000, p = POSES[area];
      const amount = p.swing ? Math.sin(s * 1.5) : Math.min(1, Math.max(0, .5 - .72 * Math.cos(s * 1.7)));
      yaw += (p.yaw - yaw) * (1 - Math.exp(-dt * 4));
      apply(area, amount, 1 - Math.exp(-dt * 7)); draw(); requestAnimationFrame(tick);
    }
    const go = () => { last = performance.now(); requestAnimationFrame(tick); };
    new ResizeObserver(() => { size(); still ? api.pose(area, .9) : draw(); }).observe(canvas);
    if (still) api.pose(area, .9);
    else {
      api.pose(area, .95); start = performance.now() - 1500; go();
      new IntersectionObserver(e => { const was = on; on = e[e.length - 1].isIntersecting; if (on && !was) go(); }).observe(canvas);
    }

    const ray = new THREE.Raycaster();
    const areaAt = e => {
      const r = canvas.getBoundingClientRect();
      ray.setFromCamera(new THREE.Vector2((e.clientX - r.left) / r.width * 2 - 1, 1 - (e.clientY - r.top) / r.height * 2), cam);
      // The joint whose centre is nearest the pointer wins where targets overlap
      const h = ray.intersectObjects(hits).sort((a, b) => ray.ray.distanceToPoint(a.object.getWorldPosition(new THREE.Vector3())) - ray.ray.distanceToPoint(b.object.getWorldPosition(new THREE.Vector3())))[0];
      return h && h.object.userData.area;
    };
    let down = null;
    canvas.addEventListener('pointerdown', e => { down = { x: e.clientX, from: drag, moved: false }; canvas.setPointerCapture(e.pointerId); });
    canvas.addEventListener('pointermove', e => {
      if (!down) { canvas.style.cursor = areaAt(e) ? 'pointer' : 'grab'; return; }
      const dx = e.clientX - down.x; if (Math.abs(dx) > 6) down.moved = true;
      if (down.moved) { drag = down.from + dx * .01; if (still) { apply(area, .9, 1); draw(); } }
    });
    canvas.addEventListener('pointerup', e => { if (down && !down.moved) { const a = areaAt(e); if (a && opts.onPick) opts.onPick(a); } down = null; });
    canvas.addEventListener('pointercancel', () => down = null);
    return api;
  }
  return { mount };
})();
