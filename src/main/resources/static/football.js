
const live = id => document.getElementById(id);
let busy = false;

async function provider(path, params) {
 const res = await fetch('/api/football/' + path + '?' + new URLSearchParams(params));
 const data = await res.json();

 if (!res.ok)
  throw Error(data.message || 'Request failed');

 if (data.errors && Object.keys(data.errors).length)
  throw Error(Object.values(data.errors).join('; '));

 return data.response || [];
}

async function runLive(fn) {
 if (busy) return;
 busy = true;

 try {
  live('liveStatus').textContent = 'Loading…';
  await fn();
 } catch (e) {
  live('liveStatus').textContent = e.message;
 } finally {
  busy = false;
 }
}

live('liveForm').addEventListener('submit', e => {
 e.preventDefault();

 runLive(async () => {
  live('livePlayer').replaceChildren();
  live('liveResults').replaceChildren();

  const rows = await provider('search', {
   name: live('liveName').value.trim()
  });

  for (const { player: p } of rows) {
   if (!p) continue;

   const option = document.createElement('option');
   option.value = p.id;
   option.textContent = [
    p.name,
    p.firstname,
    p.lastname,
    p.nationality,
    p.birth?.date
   ].filter(Boolean).join(' · ');

   live('livePlayer').append(option);
  }

  live('liveStatus').textContent = rows.length
      ? `${rows.length} profiles found. Select a player and load stats.`
      : 'No profiles found.';
 });
});

live('loadStats').addEventListener('click', () => runLive(async () => {

 live('liveResults').replaceChildren();

 if (!live('livePlayer').value)
  throw Error('Search and select a player first.');

 const season = live('liveSeason').value;

 if (!/^\d{4}$/.test(season))
  throw Error('Enter a four-digit season.');

 const rows = await provider('stats', {
  id: live('livePlayer').value,
  season
 });

 // PLAYER PROFILE
 if (rows.length && rows[0].player) {
  const p = rows[0].player;

  const profile = document.createElement('div');
  profile.className = 'player-profile';

  if (p.photo) {
   const photo = document.createElement('img');
   photo.src = p.photo;
   photo.alt = p.name || 'Player photograph';
   photo.className = 'player-photo';
   profile.append(photo);
  }

  const info = document.createElement('div');

  const name = document.createElement('h2');
  name.textContent = [p.firstname, p.lastname]
      .filter(Boolean).join(' ') || p.name;

  info.append(name);

  for (const detail of [
   `Nationality: ${p.nationality ?? '—'}`,
   `Age: ${p.age ?? '—'}`,
   `Height: ${p.height ?? '—'}`,
   `Weight: ${p.weight ?? '—'}`,
   `Season: ${season}`
  ]) {
   const line = document.createElement('p');
   line.textContent = detail;
   info.append(line);
  }

  profile.append(info);
  live('liveResults').append(profile);
 }

 // SEASON STATISTICS TABLE
 const table = document.createElement('table');
 const head = table.insertRow();

 for (const label of [
  'Player', 'Season', 'Club', 'Competition',
  'Position', 'Apps', 'Goals', 'Assists',
  'Minutes', 'G/90'
 ]) {
  const th = document.createElement('th');
  th.textContent = label;
  head.append(th);
 }

 let count = 0;

 for (const r of rows) {
  for (const s of r.statistics || []) {

   const g = s.goals?.total;
   const m = s.games?.minutes;
   const tr = table.insertRow();

   tr.insertCell().textContent = r.player?.name ?? '—';
   tr.insertCell().textContent = s.league?.season ?? '—';

   // CLUB LOGO AND NAME
   const clubCell = tr.insertCell();
   const club = document.createElement('div');
   club.className = 'club-info';

   if (s.team?.logo) {
    const logo = document.createElement('img');
    logo.src = s.team.logo;
    logo.alt = s.team.name || 'Club logo';
    logo.className = 'club-logo';
    club.append(logo);
   }

   const clubName = document.createElement('span');
   clubName.textContent = s.team?.name ?? '—';
   club.append(clubName);
   clubCell.append(club);

   for (const v of [
    s.league?.name,
    s.games?.position,
    s.games?.appearences ?? s.games?.appearances,
    g,
    s.goals?.assists,
    m,
    m > 0 && g != null
        ? (90 * g / m).toFixed(2)
        : null
   ]) {
    tr.insertCell().textContent = v ?? '—';
   }

   count++;
  }
 }

 if (count)
  live('liveResults').append(table);

 live('liveStatus').textContent = count
     ? `${count} competition/team records. Missing values shown as —.`
     : 'No statistics available for this season. Try another year.';
}));
