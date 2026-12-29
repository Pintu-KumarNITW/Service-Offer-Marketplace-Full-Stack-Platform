export function headers(token) {
  return { 'Content-Type': 'application/json', ...(token && { Authorization: `Bearer ${token}` }) };
}
export async function api(path, token, body) {
  const r = await fetch('/api' + path, {
    method: body ? 'POST' : 'GET',
    headers: headers(token),
    body: body && JSON.stringify(body),
  });
  const data = await r.json().catch(() => ({}));
  if (!r.ok) throw new Error(data.message || `Request failed (${r.status})`);
  return data;
}
