from fastapi import FastAPI, Depends, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from sqlalchemy import create_engine, Column, Integer, String, Float
from sqlalchemy.orm import sessionmaker, Session
from sqlalchemy.ext.declarative import declarative_base
from typing import List

# --- Configuration de la base de données ---
# On place la base de données dans un sous-dossier pour une meilleure gestion des volumes
DATABASE_URL = "sqlite:///./data/movies.db"
engine = create_engine(DATABASE_URL, connect_args={"check_same_thread": False})
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)
Base = declarative_base()


# --- Modèle de données SQLAlchemy ---
class MovieDB(Base):
    __tablename__ = "movies"
    id = Column(Integer, primary_key=True, index=True)
    title = Column(String, index=True)
    director = Column(String)
    year = Column(Integer)
    rating = Column(Float)
    description = Column(String)


# --- Schémas Pydantic (pour la validation des données de l'API) ---
from pydantic import BaseModel


class Movie(BaseModel):
    id: int
    title: str
    director: str
    year: int
    rating: float
    description: str

    class Config:
        # 'orm_mode' est déprécié, 'from_attributes' est le nouvel alias pour Pydantic V2
        from_attributes = True


# --- Initialisation de l'application FastAPI ---
app = FastAPI(
    title="Ciné-Base API",
    description="Une API simple pour gérer une liste de films.",
    version="1.0.0",
)

# --- Middleware CORS ---
# Autorise le frontend (qui tournera sur un port différent) à communiquer avec l'API.
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Accepte toutes les origines pour la simplicité de l'exercice
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


# --- Dépendance pour obtenir la session de base de données ---
def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()


# --- Événement de démarrage de l'application ---
@app.on_event("startup")
def on_startup():
    """
    Cette fonction est exécutée au démarrage de l'API.
    Elle crée les tables dans la base de données et insère des données initiales si la table est vide.
    """
    # S'assurer que le dossier de la base de données existe
    import os

    db_dir = os.path.dirname(DATABASE_URL.replace("sqlite:///", ""))
    if db_dir and not os.path.exists(db_dir):
        os.makedirs(db_dir)

    Base.metadata.create_all(bind=engine)
    db = SessionLocal()
    # On vérifie s'il y a déjà des films pour éviter de les ajouter à chaque redémarrage
    if db.query(MovieDB).count() == 0:
        initial_movies = [
            MovieDB(
                title="Inception",
                director="Christopher Nolan",
                year=2010,
                rating=8.8,
                description="Un voleur qui dérobe des secrets d'entreprise via l'utilisation de la technologie du partage de rêves se voit offrir une chance de rédemption.",
            ),
            MovieDB(
                title="The Matrix",
                director="Wachowski",
                year=1999,
                rating=8.7,
                description="Un pirate informatique apprend d'un mystérieux rebelle la vraie nature de sa réalité et son rôle dans la guerre contre ses contrôleurs.",
            ),
            MovieDB(
                title="Pulp Fiction",
                director="Quentin Tarantino",
                year=1994,
                rating=8.9,
                description="Les vies de deux tueurs à gages, d'un boxeur, de la femme d'un gangster et d'un couple de braqueurs s'entremêlent dans quatre histoires de violence et de rédemption.",
            ),
            MovieDB(
                title="Le Seigneur des Anneaux : La Communauté de l'Anneau",
                director="Peter Jackson",
                year=2001,
                rating=8.8,
                description="Un humble Hobbit de la Comté et huit compagnons se lancent dans un voyage pour détruire le puissant Anneau Unique et sauver la Terre du Milieu du Seigneur des Ténèbres Sauron.",
            ),
            MovieDB(
                title="Le Voyage de Chihiro",
                director="Hayao Miyazaki",
                year=2001,
                rating=8.6,
                description="Pendant le déménagement de sa famille vers la banlieue, une jeune fille de 10 ans erre dans un monde gouverné par les dieux, les sorcières et les esprits, où les humains sont transformés en bêtes.",
            ),
        ]
        db.add_all(initial_movies)
        db.commit()
    db.close()


# --- Routes de l'API ---


@app.get("/", summary="Message de bienvenue")
def read_root():
    """Retourne un message de bienvenue pour l'API."""
    return {"message": "Bienvenue sur l'API Ciné-Base !"}


@app.get("/movies", response_model=List[Movie], summary="Lister tous les films")
def get_all_movies(db: Session = Depends(get_db)):
    """Récupère la liste complète des films depuis la base de données."""
    movies = db.query(MovieDB).all()
    return movies


@app.get(
    "/movies/{movie_id}", response_model=Movie, summary="Obtenir un film par son ID"
)
def get_movie_by_id(movie_id: int, db: Session = Depends(get_db)):
    """
    Récupère les détails d'un film spécifique en utilisant son identifiant.
    Retourne une erreur 404 si le film n'est pas trouvé.
    """
    movie = db.query(MovieDB).filter(MovieDB.id == movie_id).first()
    if movie is None:
        raise HTTPException(status_code=404, detail="Film non trouvé")
    return movie
