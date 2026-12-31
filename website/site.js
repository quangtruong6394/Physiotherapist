{
  // Where booking requests go: the https address of a form service that
  // accepts JSON and emails the clinic. It must be one the clinic may use for health information.
  // Leave empty to run as a preview, which tells the visitor nothing was sent.
  const BOOKING_ENDPOINT = '';

  // The site's top folder, worked out from this script's address, so pictures load from any page
  const ROOT = new URL('.', document.currentScript.src).href;

  const FEES = { first: 145, followUp: 100 };

  // The words for this page's language, from texts.js. The clinic always receives English ones.
  const LANG = document.documentElement.lang, T = TEXTS[LANG.slice(0, 2)] || TEXTS.en;
  const AREAS = T.areas, CASES = T.cases;

  const $ = id => document.getElementById(id);
  let figure = null, chosen = 'shoulder';

  // Every page loads this file; each part runs only where its section exists
  if ($('areas')) {
  // Hero: the figure, the buttons and the answer all follow one choice
  $('areas').innerHTML = Object.entries(AREAS).map(([k, a]) => `<button type="button" data-area="${k}">${a[0]}</button>`).join('');
  // The form is absent once the clinic uses a booking platform
  if ($('area')) $('area').innerHTML = Object.entries(AREAS).map(([k, a]) => `<option value="${k}">${a[0]}</option>`).join('') + `<option value="other">${T.otherArea}</option>`;

  function choose(k) {
    chosen = k;
    const [name, text, move, how, mine] = AREAS[k];
    $('aName').textContent = name; $('aText').textContent = text; $('aMove').textContent = move; $('aHow').textContent = how;
    $('aBook').textContent = T.bookFor(mine || name.toLowerCase()); $('tag').textContent = name; if ($('area')) $('area').value = k;
    document.querySelectorAll('#areas button').forEach(b => b.setAttribute('aria-pressed', b.dataset.area === k));
    if (figure) figure.select(k); else $('poster').src = `${ROOT}img/${k}.webp`;
  }
  $('areas').addEventListener('click', e => { const b = e.target.closest('button'); if (b) choose(b.dataset.area); });
  choose('shoulder');
  // The 3D files load after this one, so the buttons work without waiting for them
  document.addEventListener('DOMContentLoaded', async () => {
    try {
      const stage = document.querySelector('.stage');
      figure = await Figure.mount($('figure'), {
        onPick: choose,
        onFrame(x, y) {
          const w = $('tag').offsetWidth, left = Math.min(x + 22, stage.clientWidth - w);
          $('tag').style.transform = `translate(${Math.max(0, left)}px,${y - 16}px)`;
        }
      });
      stage.classList.add('live'); figure.select(chosen); $('tag').hidden = false;
    } catch (err) { figure = null; } // No 3D, or she did not load: the still pictures take over
  });

  }

  if ($('cases')) $('cases').innerHTML = CASES.map(([img, h, p]) => `<article><span class="pic"><img src="${ROOT}img/${img}.webp" width="560" height="640" loading="lazy" alt=""></span><h3>${h}</h3><p>${p}</p></article>`).join('');

  // Menu: a choice, a click elsewhere or Escape closes the open list
  const closeMenu = () => { const d = document.querySelector('#menu [open]'); if (d) d.open = false; return d; };
  document.addEventListener('click', e => { if (!e.target.closest('#menu summary')) closeMenu(); });
  document.addEventListener('keydown', e => { if (e.key === 'Escape') { const d = closeMenu(); if (d) d.querySelector('summary').focus(); } });

  // Cost estimate
  if ($('calc')) {
  const cad = n => T.dollars(n.toLocaleString(T.numbers, { minimumFractionDigits: n % 1 ? 2 : 0, maximumFractionDigits: 2 }));
  function estimate() {
    const n = +$('visits').value, max = Math.max(0, +$('max').value || 0), pct = +$('cover').value;
    const total = FEES.first + (n - 1) * FEES.followUp, share = total * pct / 100, plan = Math.min(share, max);
    $('visitsOut').textContent = n; $('planPays').textContent = cad(plan); $('youPay').textContent = cad(total - plan);
    $('barPlan').style.width = plan / total * 100 + '%'; $('barYou').style.width = 100 - plan / total * 100 + '%';
    $('calcNote').textContent = T.calcNote(cad(total), share > max);
  }
  $('calc').addEventListener('input', estimate); $('calc').addEventListener('submit', e => e.preventDefault());
  estimate();
  }

  // Booking request
  if ($('request')) {
  const day = $('day'), pad = n => String(n).padStart(2, '0');
  const iso = d => `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
  day.min = iso(new Date());
  const checkDay = () => {
    const d = day.value && new Date(day.value + 'T12:00');
    const wd = d ? d.getDay() : -1, t = $('time').selectedIndex;
    day.setCustomValidity(wd === 0 ? T.closedSunday : wd > 4 && t === 2 ? T.eveningDays : '');
  };
  day.addEventListener('input', checkDay); $('time').addEventListener('change', checkDay);

  $('request').addEventListener('submit', async e => {
    e.preventDefault();
    const form = e.target, data = Object.fromEntries(new FormData(form)), out = $('result'), send = form.querySelector('button');
    const date = locale => new Date(data.day + 'T12:00').toLocaleDateString(locale, { weekday: 'long', month: 'long', day: 'numeric' });
    const shown = id => $(id).selectedOptions[0].textContent;
    const when = `${date(LANG)}, ${shown('time').split(',')[0].toLowerCase()}`;
    data.area = TEXTS.en.areas[data.area]?.[0] ?? TEXTS.en.otherArea;
    data.language = LANG.slice(0, 2);
    data._subject = `Booking request: ${data.name}, ${date('en-CA')}, ${data.time.split(',')[0].toLowerCase()}`;
    if (!BOOKING_ENDPOINT) { out.textContent = T.preview(shown('kind'), when); return; }
    send.disabled = true; out.textContent = T.sending;
    try {
      const r = await fetch(BOOKING_ENDPOINT, { method: 'POST', headers: { 'Content-Type': 'application/json', Accept: 'application/json' }, body: JSON.stringify(data) });
      if (!r.ok) throw new Error(r.status);
      form.reset(); out.textContent = T.sent(when);
    } catch (err) { out.textContent = T.failed(form.dataset.phone); }
    send.disabled = false;
  });
  }
}
