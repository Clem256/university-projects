<?php

declare(strict_types=1);

namespace DoctrineMigrations;

use Doctrine\DBAL\Schema\Schema;
use Doctrine\Migrations\AbstractMigration;

/**
 * Auto-generated Migration: Please modify to your needs!
 */
final class Version20250218142421 extends AbstractMigration
{
    public function getDescription(): string
    {
        return '';
    }

    public function up(Schema $schema): void
    {
        // this up() migration is auto-generated, please modify it to your needs
        $this->addSql('CREATE TEMPORARY TABLE __temp__article AS SELECT id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label FROM article');
        $this->addSql('DROP TABLE article');
        $this->addSql('CREATE TABLE article (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, categorie_id INTEGER NOT NULL, consommateur_id INTEGER DEFAULT NULL, shopping_list_id INTEGER DEFAULT NULL, name VARCHAR(255) NOT NULL, description VARCHAR(255) NOT NULL, price INTEGER NOT NULL, quantity INTEGER NOT NULL, state VARCHAR(255) NOT NULL, image VARCHAR(255) DEFAULT NULL, nutriscore VARCHAR(1) DEFAULT NULL, calorie INTEGER DEFAULT NULL, label VARCHAR(255) DEFAULT NULL, CONSTRAINT FK_23A0E66BCF5E72D FOREIGN KEY (categorie_id) REFERENCES categorie (id) ON UPDATE NO ACTION ON DELETE NO ACTION NOT DEFERRABLE INITIALLY IMMEDIATE, CONSTRAINT FK_23A0E66865AC8FB FOREIGN KEY (consommateur_id) REFERENCES user (id) ON UPDATE NO ACTION ON DELETE NO ACTION NOT DEFERRABLE INITIALLY IMMEDIATE, CONSTRAINT FK_23A0E6623245BF9 FOREIGN KEY (shopping_list_id) REFERENCES shopping_list (id) ON UPDATE NO ACTION ON DELETE NO ACTION NOT DEFERRABLE INITIALLY IMMEDIATE)');
        $this->addSql('INSERT INTO article (id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label) SELECT id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label FROM __temp__article');
        $this->addSql('DROP TABLE __temp__article');
        $this->addSql('CREATE INDEX IDX_23A0E6623245BF9 ON article (shopping_list_id)');
        $this->addSql('CREATE INDEX IDX_23A0E66865AC8FB ON article (consommateur_id)');
        $this->addSql('CREATE INDEX IDX_23A0E66BCF5E72D ON article (categorie_id)');
        $this->addSql('ALTER TABLE shopping_list ADD COLUMN nom VARCHAR(255) NOT NULL');
    }

    public function down(Schema $schema): void
    {
        // this down() migration is auto-generated, please modify it to your needs
        $this->addSql('CREATE TEMPORARY TABLE __temp__article AS SELECT id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label FROM article');
        $this->addSql('DROP TABLE article');
        $this->addSql('CREATE TABLE article (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, categorie_id INTEGER NOT NULL, consommateur_id INTEGER NOT NULL, shopping_list_id INTEGER NOT NULL, name VARCHAR(255) NOT NULL, description VARCHAR(255) NOT NULL, price INTEGER NOT NULL, quantity INTEGER NOT NULL, state VARCHAR(255) NOT NULL, image VARCHAR(255) DEFAULT NULL, nutriscore VARCHAR(1) DEFAULT NULL, calorie INTEGER DEFAULT NULL, label VARCHAR(255) DEFAULT NULL, CONSTRAINT FK_23A0E66BCF5E72D FOREIGN KEY (categorie_id) REFERENCES categorie (id) NOT DEFERRABLE INITIALLY IMMEDIATE, CONSTRAINT FK_23A0E66865AC8FB FOREIGN KEY (consommateur_id) REFERENCES "user" (id) NOT DEFERRABLE INITIALLY IMMEDIATE, CONSTRAINT FK_23A0E6623245BF9 FOREIGN KEY (shopping_list_id) REFERENCES shopping_list (id) NOT DEFERRABLE INITIALLY IMMEDIATE)');
        $this->addSql('INSERT INTO article (id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label) SELECT id, categorie_id, consommateur_id, shopping_list_id, name, description, price, quantity, state, image, nutriscore, calorie, label FROM __temp__article');
        $this->addSql('DROP TABLE __temp__article');
        $this->addSql('CREATE INDEX IDX_23A0E66BCF5E72D ON article (categorie_id)');
        $this->addSql('CREATE INDEX IDX_23A0E66865AC8FB ON article (consommateur_id)');
        $this->addSql('CREATE INDEX IDX_23A0E6623245BF9 ON article (shopping_list_id)');
        $this->addSql('CREATE TEMPORARY TABLE __temp__shopping_list AS SELECT id FROM shopping_list');
        $this->addSql('DROP TABLE shopping_list');
        $this->addSql('CREATE TABLE shopping_list (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)');
        $this->addSql('INSERT INTO shopping_list (id) SELECT id FROM __temp__shopping_list');
        $this->addSql('DROP TABLE __temp__shopping_list');
    }
}
