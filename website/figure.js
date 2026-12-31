/* The sporty woman who shows each movement: a Microsoft Rocketbox avatar, see woman/LICENSE.txt. Needs vendor/three.min.js.
   Figure.mount(canvas, {onPick, onFrame}) loads her, then gives {select(area), pose(area, amount), canvas}. */
const Figure = (() => {
  // Rotations in radians. Pairs are [x, y, z] per joint; L/R apply to one side, a bare name to both.
  // z on shoulders and hips means "away from the body" on either side.
  const REST = { shoulder: [0, 0, .16], elbow: [-.22, 0, 0], hip: [0, 0, .07] };
  // tempo: seconds to lift, hold, lower and rest. counter: her left hand rests on a counter.
  const POSES = {
    neck:     { yaw: .15, swing: true, pause: true, neck: [0, .95, 0], shoulder: [0, 0, .16], elbow: [-.22, 0, 0] },
    shoulder: { yaw: .35, shoulder: [-.25, 0, 2.3], elbow: [-.12, 0, 0] },
    elbow:    { yaw: .75, tempo: [1.2, .5, 3, .6], palm: -1.1, elbow: [-2.15, 0, 0], shoulder: [-.12, 0, .16] },
    wrist:    { yaw: .95, palm: 1.45, swing: true, wrist: [.95, 0, 0], shoulder: [-1.35, 0, .1], elbow: [-.1, 0, 0], hold: ['shoulder', 'elbow'] },
    back:     { yaw: 1.15, pelvis: [1.0, 0, 0], hip: [-1.28, 0, .07], knee: [.42, 0, 0], ankle: [-.14, 0, 0], shoulder: [-1.0, 0, .1], neck: [-.25, 0, 0], elbow: [-.1, 0, 0] },
    hip:      { yaw: .1, tempo: [1.4, .6, 1.8, .6], counter: true, hipR: [0, 0, .5], hipL: [0, 0, .03], pelvis: [0, 0, .02], shoulder: [0, 0, .22], elbow: [-.25, 0, 0] },
    knee:     { yaw: 1.0, palm: 1.3, pelvis: [.6, 0, 0], hip: [-1.75, 0, .14], knee: [1.75, 0, 0], ankle: [-.6, 0, 0], shoulder: [-2.0, 0, .08], neck: [-.35, 0, 0], elbow: [-.1, 0, 0] },
    ankle:    { yaw: 1.0, tempo: [1.2, .6, 3, .6], counter: true, ankle: [.62, 0, 0], shoulder: [-.2, 0, .42], elbow: [-.3, 0, 0] },
    run:      { yaw: 1.15, toe: -.04, pelvis: [.18, 0, 0], hipR: [-1.45, 0, .03], kneeR: [1.6, 0, 0], ankleR: [-.1, 0, 0], hipL: [.32, 0, .03], kneeL: [.18, 0, 0], ankleL: [.1, 0, 0],
                shoulderL: [-.95, 0, .1], elbowL: [-1.6, 0, 0], shoulderR: [.75, 0, .12], elbowR: [-1.5, 0, 0] },
    sore:     { yaw: .45, shoulderR: [-1.7, 0, .75], elbowR: [-2.45, 0, 0], shoulderL: [0, 0, .16], neck: [.12, .1, -.26], elbowL: [-.3, 0, 0] },
    reach:    { yaw: 1.2, shoulderR: [-1.95, 0, .1], shoulderL: [-.2, 0, .3], chest: [-.08, 0, .1], neck: [-.3, 0, 0], ankle: [.3, 0, 0], elbow: [-.1, 0, 0] }
  };
  const PICK = { neck: ['neck'], shoulder: ['shoulderL', 'shoulderR'], elbow: ['elbowL', 'elbowR'], wrist: ['wristL', 'wristR'],
                 back: ['chest'], hip: ['hipL', 'hipR'], knee: ['kneeL', 'kneeR'], ankle: ['ankleL', 'ankleR'] };
  const MARK = { hip: 'hipR', back: 'chest', neck: 'neck' };

  const ROOT = new URL('.', document.currentScript.src).href;
  // The bones in woman.bin that follow each joint here
  const BONE = { Pelvis: 'pelvis', Spine: '~chest', Spine2: 'chest', Neck: 'neck', Head: 'head', LEyeBlinkTop: 'lidL', REyeBlinkTop: 'lidR', LMouthCorner: 'smileL', RMouthCorner: 'smileR' };
  for (const s of ['L', 'R']) for (const [b, n] of [['Clavicle', 'clav'], ['UpperArm', 'shoulder'], ['Forearm', 'elbow'], ['Hand', 'wrist'], ['Thigh', 'hip'], ['Calf', 'knee'], ['Foot', 'ankle'], ['Toe0', 'tip']]) BONE[s + '_' + b] = n + s;

  // Loads the woman once, however many canvases show her
  let loading;
  const load = () => loading ||= (async () => {
    const picture = async (name, color) => {
      const t = await new THREE.TextureLoader().loadAsync(`${ROOT}woman/${name}.webp`);
      if (color) t.colorSpace = THREE.SRGBColorSpace;
      t.anisotropy = 4; return t;
    };
    const file = fetch(ROOT + 'woman/woman.bin').then(r => { if (!r.ok) throw new Error(r.status); return r.arrayBuffer(); });
    const [buf, body, bodyN, head, headN, hair] = await Promise.all([file, picture('body', true), picture('body-normal'), picture('head', true), picture('head-normal'), picture('hair', true)]);
    let p = 4 + new DataView(buf).getUint32(0, true);
    const info = JSON.parse(new TextDecoder().decode(new Uint8Array(buf, 4, p - 4))), n = info.count;
    const take = (Type, len) => { const a = new Type(buf, p, len); p += a.byteLength; return a; };
    const pos = take(Int16Array, n * 4), nor = take(Int8Array, n * 4), uv = take(Uint16Array, n * 2), bone = take(Uint8Array, n * 4), weight = take(Uint8Array, n * 4);
    return { info, pos, nor, uv, bone, weight, index: take(Uint16Array, info.groups.reduce((a, b) => a + b)), body, bodyN, head, headN, hair };
  })();

  async function mount(canvas, opts = {}) {
    const W = await load();
    const renderer = new THREE.WebGLRenderer({ canvas, antialias: true, alpha: true, preserveDrawingBuffer: !!opts.still });
    renderer.shadowMap.enabled = true; renderer.shadowMap.type = THREE.PCFSoftShadowMap;
    const scene = new THREE.Scene(), cam = new THREE.PerspectiveCamera(26, 1, .1, 30);
    scene.add(new THREE.HemisphereLight(0xeaf4ff, 0xd9b98a, 2));
    const sun = new THREE.DirectionalLight(0xfff0dc, 2.3); sun.position.set(-1.3, 3.6, 3.4); sun.castShadow = true;
    sun.shadow.mapSize.set(2048, 2048); sun.shadow.radius = 4; sun.shadow.bias = -.0005; sun.shadow.normalBias = .012;
    Object.assign(sun.shadow.camera, { left: -1.6, right: 1.6, top: 2, bottom: -1.6 }); scene.add(sun);
    const rim = new THREE.DirectionalLight(0xcfe6ff, 1.2); rim.position.set(3, 2, -3); scene.add(rim);
    const solid = m => { m.castShadow = m.receiveShadow = true; return m; };

    // Joints. At rotation 0 every limb hangs straight down; the model itself stands with its arms held out.
    const turn = new THREE.Group(), J = {}, at = {}, rest = {}, v = new THREE.Vector3(), half = {}; scene.add(turn);
    W.info.bones.forEach((b, i) => at[BONE[b]] = new THREE.Vector3(...W.info.at[i])); at.chest = at['~chest'];
    const UP = { pelvis: null, chest: 'pelvis', neck: 'chest', head: 'neck', lidL: 'head', lidR: 'head', smileL: 'head', smileR: 'head' };
    for (const s of ['L', 'R']) Object.assign(UP, { ['clav' + s]: 'chest', ['shoulder' + s]: 'clav' + s, ['elbow' + s]: 'shoulder' + s, ['wrist' + s]: 'elbow' + s, ['hip' + s]: 'pelvis', ['knee' + s]: 'hip' + s, ['ankle' + s]: 'knee' + s, ['tip' + s]: 'ankle' + s });
    const LIMB = { shoulder: 'elbow', elbow: 'wrist', hip: 'knee', knee: 'ankle' }, plainName = n => n.replace(/[LR]$/, '');
    const hang = new THREE.Vector3(0, -1, 0), q = new THREE.Quaternion(), facing = {}, aim = {};
    for (const n in UP) {
      const up = UP[n], g = J[n] = new THREE.Group(), next = LIMB[plainName(n)];
      facing[n] = new THREE.Quaternion();
      if (next) {
        aim[n] = at[next + n.slice(-1)].clone().sub(at[n]).normalize();
        facing[n] = aim[up] ? new THREE.Quaternion().setFromUnitVectors(aim[up], aim[n]).multiply(facing[up]) : new THREE.Quaternion().setFromUnitVectors(hang, aim[n]);
      } else if (/wrist/.test(n)) facing[n].copy(facing[up]);
      if (up) { q.copy(facing[up]).invert(); g.position.copy(at[n]).sub(at[up]).applyQuaternion(q); g.quaternion.copy(q).multiply(facing[n]); J[up].add(g); }
      else { g.position.copy(at[n]); turn.add(g); }
      rest[n] = g.position.clone();
      // A helper turned half way at each bend keeps elbows, knees and shoulders full
      if (/chest|shoulder|elbow|wrist|hip|knee|ankle/.test(n)) { const h = new THREE.Group(); h.position.copy(g.position); h.quaternion.copy(g.quaternion); J[up].add(h); half[n] = { h, from: g.quaternion.clone() }; }
    }
    for (const s of ['L', 'R']) for (const [n, z] of [['toe', at['tip' + s].z - at['ankle' + s].z], ['heel', -.045]]) {
      const p = new THREE.Object3D(); p.position.set(n === 'toe' ? at['tip' + s].x - at['ankle' + s].x : 0, -at['ankle' + s].y, z); J['ankle' + s].add(p); J[n + s] = p;
    }

    // Skin
    const names = Object.keys(UP), slots = [...names, ...Object.keys(half).map(n => '~' + n)], slot = Object.fromEntries(slots.map((n, i) => [n, i]));
    const own = W.info.bones.map(b => BONE[b]), P = new Float32Array(W.pos.length / 4 * 3), sI = new Uint8Array(W.bone.length), sW = new Float32Array(W.bone.length);
    for (let i = 0; i < W.info.count; i++) {
      for (let k = 0; k < 3; k++) P[i * 3 + k] = W.pos[i * 4 + k] / 16000;
      const w = {}; for (let k = 0; k < 4; k++) if (W.weight[i * 4 + k]) w[own[W.bone[i * 4 + k]]] = W.weight[i * 4 + k] / 255;
      for (const n in half) if (n !== 'chest' && w[n] && w[UP[n]]) { const m = Math.min(w[n], w[UP[n]]); w[n] -= m; w[UP[n]] -= m; w['~' + n] = 2 * m; }
      const top = Object.entries(w).filter(e => e[1] > .001).sort((a, b) => b[1] - a[1]).slice(0, 4), sum = top.reduce((a, b) => a + b[1], 0);
      top.forEach(([n, x], k) => { sI[i * 4 + k] = slot[n]; sW[i * 4 + k] = x / sum; });
    }
    const geo = new THREE.BufferGeometry();
    geo.setAttribute('position', new THREE.BufferAttribute(P, 3));
    geo.setAttribute('normal', new THREE.InterleavedBufferAttribute(new THREE.InterleavedBuffer(W.nor, 4), 3, 0, true));
    geo.setAttribute('uv', new THREE.BufferAttribute(W.uv, 2, true));
    geo.setAttribute('skinIndex', new THREE.BufferAttribute(sI, 4)); geo.setAttribute('skinWeight', new THREE.BufferAttribute(sW, 4));
    geo.setIndex(new THREE.BufferAttribute(W.index, 1));
    W.info.groups.reduce((from, len, i) => { geo.addGroup(from, len, i); return from + len; }, 0);
    const look = (map, normalMap, o) => new THREE.MeshStandardMaterial({ map, normalMap, roughness: .72, ...o });
    const body = solid(new THREE.SkinnedMesh(geo, [look(W.body, W.bodyN), look(W.head, W.headN, { roughness: .62 }), look(W.hair, null, { transparent: true, depthWrite: false, alphaTest: .04, roughness: .95, side: THREE.DoubleSide })]));
    body.frustumCulled = false; scene.add(body); turn.updateMatrixWorld(true);
    body.bind(new THREE.Skeleton(slots.map(n => n[0] === '~' ? half[n.slice(1)].h : J[n])), new THREE.Matrix4());
    const pelvis = J.pelvis;
    for (const s of ['L', 'R']) J['smile' + s].position.y += .0045;

    // A round exercise platform, and the soft shadow it throws on the ground
    const disc = (r, h, y, color) => { const o = solid(new THREE.Mesh(new THREE.CylinderGeometry(r, r, h, 64), new THREE.MeshStandardMaterial({ color, roughness: .5 }))); o.position.y = y; o.castShadow = false; turn.add(o); };
    disc(.41, .05, -.027, 0xf8f6f1); disc(.425, .035, -.07, 0xe23a1e);
    // The counter she holds for balance. It fades in beside her for the movements that need it.
    const counter = new THREE.Group(), TOP = 1.02, GRIP = new THREE.Vector3(.31, TOP + .03, .1); counter.visible = false; turn.add(counter);
    const counterLook = [[.42, .04, .52, .45, TOP - .02, 0xd9b48a], [.17, TOP + .05, .46, .555, (TOP - .04 - .09) / 2, 0xf8f6f1]].map(([w, h, d, x, y, color]) => {
      const m = new THREE.MeshStandardMaterial({ color, roughness: .55, transparent: true }), o = solid(new THREE.Mesh(new THREE.BoxGeometry(w, h, d), m)); o.position.set(x, y, 0); counter.add(o); return m;
    });
    const ground = new THREE.Mesh(new THREE.PlaneGeometry(6, 6), new THREE.ShadowMaterial({ opacity: .3 }));
    ground.rotation.x = -Math.PI / 2; ground.position.y = -.1; ground.receiveShadow = true; ground.visible = !opts.still; scene.add(ground);

    const hits = [];
    for (const area in PICK) for (const n of PICK[area]) {
      const h = new THREE.Mesh(new THREE.SphereGeometry(.105), new THREE.MeshBasicMaterial({ visible: false })); h.userData.area = area; J[n].add(h); hits.push(h);
    }

    // A soft glow over the chosen joints
    const glow = document.createElement('canvas'); glow.width = glow.height = 64;
    const gc = glow.getContext('2d'), gr = gc.createRadialGradient(32, 32, 4, 32, 32, 32);
    gr.addColorStop(0, 'rgba(255,214,60,.75)'); gr.addColorStop(.55, 'rgba(247,150,40,.4)'); gr.addColorStop(1, 'rgba(247,120,40,0)'); gc.fillStyle = gr; gc.fillRect(0, 0, 64, 64);
    const glowMat = new THREE.SpriteMaterial({ map: new THREE.CanvasTexture(glow), depthTest: false, transparent: true }), halos = [];
    for (const area in PICK) for (const n of PICK[area]) { const o = new THREE.Sprite(glowMat); o.visible = false; J[n].add(o); halos.push([o, n, area]); }

    const moving = names.filter(n => !/clav|head|lid|smile|tip/.test(n)), cur = {}, turnY = a => new THREE.Quaternion().setFromAxisAngle(new THREE.Vector3(0, 1, 0), a);
    moving.forEach(n => cur[n] = [0, 0, 0]);
    const lookup = (p, n) => p[n] || p[plainName(n)];
    let area = 'shoulder', yaw = .35, drag = 0, start = 0, palm = .3, grip = 0;

    // Bends the left arm so the hand stays flat on the counter, however the body moves
    const UPPER = rest.elbowL.length(), FORE = rest.wristL.length(), quat = () => new THREE.Quaternion();
    const inTurn = o => quat().copy(turn.getWorldQuaternion(quat())).invert().multiply(o.getWorldQuaternion(quat()));
    function hold(w) {
      turn.updateMatrixWorld(true);
      const from = turn.worldToLocal(J.shoulderL.getWorldPosition(new THREE.Vector3())), to = GRIP.clone().sub(from);
      const d = Math.min(to.length(), UPPER + FORE - .002), dir = to.normalize(), a = (UPPER * UPPER - FORE * FORE + d * d) / 2 / d;
      const back = new THREE.Vector3(.5, -.1, -1); back.addScaledVector(dir, -back.dot(dir)).normalize();
      const elbow = dir.clone().multiplyScalar(a).addScaledVector(back, Math.sqrt(Math.max(0, UPPER * UPPER - a * a))), fore = dir.clone().multiplyScalar(d).sub(elbow);
      const y = elbow.clone().normalize().negate(), bend = elbow.angleTo(fore), z = fore.clone().addScaledVector(y, -fore.dot(y)).normalize(), x = y.clone().cross(z);
      const upper = quat().setFromRotationMatrix(new THREE.Matrix4().makeBasis(x, y, z)), lower = quat().setFromEuler(new THREE.Euler(-bend, -.7, 0));
      const flat = quat().setFromRotationMatrix(new THREE.Matrix4().makeBasis(new THREE.Vector3(0, 1, 0), new THREE.Vector3(0, 0, -1), new THREE.Vector3(-1, 0, 0)));
      const wrist = upper.clone().multiply(lower).invert().multiply(flat);
      J.shoulderL.quaternion.slerp(inTurn(J.clavL).invert().multiply(upper), w); J.elbowL.quaternion.slerp(lower, w); J.wristL.quaternion.slerp(wrist, w);
    }

    function apply(name, amount, k) {
      const p = POSES[name];
      palm += ((p.palm ?? .3) - palm) * k;
      for (const n of moving) {
        const still = lookup(REST, n) || [0, 0, 0], to = lookup(p, n) || still, plain = plainName(n);
        const a = p.hold && p.hold.includes(plain) ? 1 : amount;
        for (let i = 0; i < 3; i++) cur[n][i] += (still[i] + (to[i] - still[i]) * a - cur[n][i]) * k;
        const mirror = n.endsWith('R') ? -1 : 1; let [x, y, z] = cur[n];
        if (plain === 'neck') { J.neck.rotation.set(x * .4, y * .4, z * .4); J.head.rotation.set(x * .6, y * .6, z * .6); continue; }
        // The shoulder blade takes part of a high reach
        if (plain === 'shoulder') { const lift = Math.max(0, z - .9) * .28; J['clav' + n.slice(-1)].rotation.z = lift * mirror; z -= lift; }
        J[n].rotation.set(x, (plain === 'elbow' ? y - palm / 2 : y) * mirror, z * mirror);
        if (plain === 'wrist') J[n].quaternion.premultiply(turnY(palm / 2 * mirror)).multiply(turnY(-palm * mirror));
      }
      for (const s of ['L', 'R']) {
        // Toes stay flat when the heel lifts
        const lean = cur.pelvis[0] + cur['hip' + s][0] + cur['knee' + s][0] + cur['ankle' + s][0];
        J['tip' + s].rotation.x = -Math.max(0, Math.min(.75, lean));
      }
      // Keep the lowest foot on the base and the left toe where it stands
      pelvis.position.set(0, rest.pelvis.y, 0); turn.updateMatrixWorld(true);
      const spot = n => turn.worldToLocal(J[n].getWorldPosition(v.clone()));
      const toe = spot('toeL');
      pelvis.position.set(.13 - toe.x, rest.pelvis.y - Math.min(toe.y, spot('toeR').y, spot('heelL').y, spot('heelR').y), (p.toe ?? .08) - toe.z);
      grip += ((p.counter ? 1 : 0) - grip) * k;
      counter.visible = grip > .02; counterLook.forEach(m => { m.opacity = Math.min(1, grip * 1.1); m.transparent = m.opacity < 1; });
      if (counter.visible) hold(grip);
      for (const n in half) half[n].h.quaternion.slerpQuaternions(half[n].from, J[n].quaternion, .5);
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
      // A blink every few seconds
      const t = performance.now() / 1000 % 4.2, shut = opts.still ? 0 : Math.max(0, 1 - Math.abs(t - .12) / .11);
      for (const s of ['L', 'R']) J['lid' + s].position.y = rest['lid' + s].y - .0105 * shut;
      const beat = .17 + .025 * Math.sin(performance.now() / 260);
      halos.forEach(([o, n, a]) => { o.visible = !opts.still && a === area; o.scale.setScalar(a === 'back' ? beat * 1.5 : beat); });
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

    // How far into the movement she is after s seconds: 0 at rest, 1 at the end (-1 on the other side)
    function motion(p, s) {
      // Turning far past the end and cutting it off there gives the pause on each side
      if (p.swing) return p.pause ? Math.max(-1, Math.min(1, 1.6 * Math.sin(s * .95))) : Math.sin(s * 1.5);
      if (!p.tempo) return Math.min(1, Math.max(0, .5 - .72 * Math.cos(s * 1.7)));
      const [lift, stay, lower, wait] = p.tempo, ease = t => t * t * (3 - 2 * t); s %= lift + stay + lower + wait;
      if (s < lift) return ease(s / lift);
      if (s < lift + stay) return 1;
      return s < lift + stay + lower ? 1 - ease((s - lift - stay) / lower) : 0;
    }
    let on = true, last = 0;
    function tick(now) {
      if (!on) return;
      const dt = Math.min(Math.max(0, now - last) / 1000, .05); last = now;
      const s = (now - start) / 1000, p = POSES[area];
      const amount = motion(p, s);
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
