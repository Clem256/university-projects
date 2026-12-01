import os
from sqlalchemy import create_engine, Column, Integer, String
from sqlalchemy.orm import sessionmaker
from sqlalchemy.ext.declarative import declarative_base

# Le chemin vers la base de données, configurable via une variable d'environnement.
DATABASE_URL = os.getenv("DATABASE_URL", "sqlite:///./app_data/items.db")

# Connexion à la base de données. L'argument `check_same_thread` est spécifique à SQLite.
engine = create_engine(DATABASE_URL, connect_args={"check_same_thread": False})
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)
Base = declarative_base()


# Modèle SQLAlchemy pour notre table 'items'
class Item(Base):
    __tablename__ = "items"
    id = Column(Integer, primary_key=True, index=True)
    name = Column(String, index=True)
    description = Column(String)


# Fonction pour créer la base de données et la peupler avec des données initiales
def init_db():
    # S'assure que le dossier pour la BDD existe
    db_path = DATABASE_URL.split("///")[-1]
    db_dir = os.path.dirname(db_path)
    if db_dir:
        os.makedirs(db_dir, exist_ok=True)

    Base.metadata.create_all(bind=engine)
    db = SessionLocal()
    if db.query(Item).count() == 0:
        initial_items = [
            Item(name="Livre", description="Un roman de science-fiction."),
            Item(name="Stylo", description="Un stylo à encre bleue."),
            Item(name="Clavier", description="Un clavier mécanique rétro-éclairé."),
        ]
        db.add_all(initial_items)
        db.commit()
    db.close()
