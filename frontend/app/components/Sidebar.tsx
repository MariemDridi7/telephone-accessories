export default function Sidebar() {
  return (
    <aside style={{ width: '250px', padding: '1rem', backgroundColor: '#f3f4f6' }}>
      <h3>Filtres</h3>
      <ul style={{ listStyle: 'none', padding: 0 }}>
        <li>📱 Coques</li>
        <li>🔋 Chargeurs</li>
        <li>🎧 Écouteurs</li>
        <li>🛡️ Protecteurs</li>
      </ul>
    </aside>
  );
}
