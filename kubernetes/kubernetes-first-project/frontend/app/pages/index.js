import { useState, useEffect } from "react";

export default function Home() {
  const [items, setItems] = useState([]);
  const [error, setError] = useState(null);

  useEffect(() => {
    // L'URL de l'API est injectée via une variable d'environnement au moment du build.
    const apiUrl =
      process.env.NEXT_PUBLIC_API_URL || "http://localhost:8000/api";

    async function fetchData() {
      try {
        const res = await fetch(`${apiUrl}/items`);
        if (!res.ok) {
          throw new Error(`Erreur HTTP: ${res.status}`);
        }
        const data = await res.json();
        setItems(data);
      } catch (e) {
        console.error("Impossible de fetch les données:", e);
        setError(
          "Impossible de charger les données depuis l'API. Vérifiez que le backend est accessible.",
        );
      }
    }

    fetchData();
  }, []);

  return (
    <div className="container">
      <header>
        <h1>Liste d'objets depuis l'API</h1>
        <p>
          Cette page est servie par un frontend Next.js et récupère ses données
          depuis une API FastAPI, le tout tournant sur Kubernetes.
        </p>
      </header>
      <main>
        {error ? (
          <p className="error">{error}</p>
        ) : items.length > 0 ? (
          <ul>
            {items.map((item) => (
              <li key={item.id}>
                <strong>{item.name}:</strong> {item.description}
              </li>
            ))}
          </ul>
        ) : (
          <p>Chargement des données...</p>
        )}
      </main>
      <footer>
        <p>Projet Kubernetes - 2025</p>
      </footer>
    </div>
  );
}
