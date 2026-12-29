const hobbyNames = ['Rəsm','Gitara','Foto','Piano','Aşpazlıq','Toxuculuq'];
let students = [], queue = [], hobbies = hobbyNames.map(() => []);
let tab = 0, filter = 'all';

const $ = id => document.getElementById(id);
const esc = t => String(t).replace(/[&<>"]/g, c => `&#${c.charCodeAt(0)};`);
const full = s => `${s.name} ${s.surname}`;
const btn = (text, action, go) => `<button class="${go ? 'go' : ''}" data-a="${action}">${text}</button>`;
const picker = () => `<select id="who" aria-label="Tələbə">${students.map(s => `<option value="${s.id}">${s.id} | ${full(s)}</option>`).join('')}</select>`;
const chosen = () => students.find(s => s.id === +$('who').value);
const table = list => `<div class="scroll"><table><tr><th>Id</th><th>Ad və soyad</th><th>Qrup</th><th>Bal</th></tr>${list.map(s => `<tr><td>${s.id}</td><td>${full(s)}</td><td>${esc(s.group)}</td><td>${s.grade}</td></tr>`).join('')}</table></div>`;

function repeated(key) {
  const count = {};
  students.forEach(s => count[key(s)] = (count[key(s)] || 0) + 1);
  return students.filter(s => count[key(s)] > 1);
}

function tree() {
  let i = 0, html = '';
  for (let n = 1; i < students.length; n++) {
    html += `<div>${students.slice(i, i + n).map(s => `<span>${s.name}</span>`).join('')}</div>`;
    i += n;
  }
  return `<div class="tree">${html}</div>`;
}

const tabs = [
  ['Tələbələr', () => `<div class="row">${btn('Hamısı','all',filter==='all')}${btn('Təkrarlanan adlar','name',filter==='name')}${btn('Təkrarlanan ad və soyad','full',filter==='full')}</div>` +
    table(filter === 'all' ? students : repeated(filter === 'name' ? s => s.name : full))],
  ['Yolka və qrup', () => `<div class="row">${picker()}<input id="group" placeholder="Yeni qrup" aria-label="Yeni qrup">${btn('Qrupu dəyiş','group',true)}${btn('Məlumatı göstər','info')}</div>${tree()}`],
  ['Hobbilər', () => `<div class="row">${picker()}<select id="hobby" aria-label="Hobbi">${hobbyNames.map((h,i) => `<option value="${i}">${h}</option>`).join('')}</select>${btn('Əlavə et','join',true)}${btn('Sil','leave')}</div>` +
    `<div class="scroll"><table>${hobbyNames.map((h,i) => `<tr><th>${h}</th><td>${hobbies[i].map(s => `${full(s)} (${s.id})`).join(', ') || 'Hələ heç kim yoxdur'}</td></tr>`).join('')}</table></div>`],
  ['İmtahan növbəsi', () => `<div class="row">${picker()}${btn('Növbəyə əlavə et','add',true)}${btn('Hamısını növbəyə yaz','fill')}${btn('Birincini imtahana göndər','next')}</div>` +
    (queue.length ? `<p>Növbədə ${queue.length} tələbə. Birinci: ${full(queue[0])}. Sonuncu: ${full(queue.at(-1))}.</p><ol class="queue">${queue.map((s,i) => `<li>${i+1}. ${full(s)}<small>${s.id}, ${esc(s.group)}</small></li>`).join('')}</ol>` : '<p>Növbə boşdur. Tələbə seçib əlavə edin.</p>')]
];

// Serverden gelen melumati ekrana uygunlasdirir
async function call(query, method) {
  try {
    const response = await fetch('/api' + query, {method});
    const {message, state} = await response.json();
    const byId = id => state.students.find(s => s.id === id);
    students = state.students;
    queue = state.queue.map(byId);
    hobbies = state.hobbies.map(list => list.map(byId));
    render();
    $('msg').textContent = message;
  } catch {
    $('msg').textContent = 'Serverə qoşulmaq olmadı. Java-da Server class-ı işləyirmi?';
  }
}

function render() {
  const keep = ['who','hobby'].map(id => [id, $(id)?.value]);
  $('nav').innerHTML = tabs.map((t,i) => `<button data-t="${i}" aria-selected="${i === tab}">${t[0]}</button>`).join('');
  $('view').innerHTML = tabs[tab][1]();
  keep.forEach(([id, v]) => { if (v !== undefined && $(id)) $(id).value = v; });
}

document.addEventListener('click', e => {
  const b = e.target.closest('button');
  if (!b) return;
  const a = b.dataset.a;
  if (b.dataset.t || ['all','name','full'].includes(a)) {
    if (a) filter = a; else tab = +b.dataset.t;
    render();
    $('msg').textContent = '';
    return;
  }
  const query = new URLSearchParams({a, id: $('who')?.value || '', hobby: $('hobby')?.value || '', group: $('group')?.value || ''});
  call('?' + query, 'POST');
});
render();
call('', 'GET');
