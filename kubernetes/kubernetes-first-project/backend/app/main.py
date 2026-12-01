from fastapi import FastAPI, Depends
from sqlalchemy.orm import Session
from . import database
from prometheus_fastapi_instrumentator import Instrumentator
from fastapi.middleware.cors import CORSMiddleware

app = FastAPI()


app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Autorise les origines spécifiées
    allow_credentials=True,
    allow_methods=["*"],  # Autorise toutes les méthodes (GET, POST, etc.)
    allow_headers=["*"],  # Autorise tous les en-têtes
)

# Initialiser la base de données au démarrage
database.init_db()

# Exposer les métriques pour Prometheus sur /metrics
Instrumentator().instrument(app).expose(app)


# Dépendance pour obtenir une session de base de données
def get_db():
    db = database.SessionLocal()
    try:
        yield db
    finally:
        db.close()


@app.get("/")
def read_root():
    return {"message": "API Backend is running"}


# Le point de terminaison principal qui renvoie la liste des objets depuis la BDD.
@app.get("/api/items")
def read_items(db: Session = Depends(get_db)):
    items = db.query(database.Item).all()
    return items
