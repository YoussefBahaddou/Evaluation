# Application de Gestion de Stock

Une application Java complète pour gérer le stock d'un magasin, développée avec **Hibernate**, **Spring Framework**, et **MySQL**.

---

## 📋 Table des Matières

- [À propos](#à-propos)
- [Technologies](#technologies)
- [Architecture](#architecture)
- [Prérequis](#prérequis)
- [Installation & Exécution](#installation--exécution)
- [Tests](#tests)
- [Fonctionnalités](#fonctionnalités)
- [Structure du Projet](#structure-du-projet)

---

## 📖 À propos

Cette application implémente un système de gestion de stock complet avec :
- Gestion des catégories et produits
- Gestion des commandes
- Requêtes avancées (par catégorie, par date, par prix)
- Architecture en couches (DAO, Service, Test)
- **Spring Dependency Injection** (utilisation de `getBean()` au lieu de `new`)

---

## 🛠 Technologies

| Technologie | Version | Usage |
|-------------|---------|-------|
| **Java** | 11+ | Langage de programmation |
| **Spring Framework** | 5.3.27 | Injection de dépendances, gestion transactionnelle |
| **Hibernate** | 5.3.7 | ORM (Object-Relational Mapping) |
| **MySQL** | 5.7+ | Base de données |
| **Maven** | 3.6+ | Gestion des dépendances |

---

## 🏗 Architecture

### Modèle de Données

```
┌─────────────┐         ┌──────────────┐
│  Categorie  │1──────*│   Produit    │
│ - id        │         │ - id         │
│ - code      │         │ - reference  │
│ - libelle   │         │ - prix       │
└─────────────┘         │ - categorie  │
                        └──────┬───────┘
                               │*
                               │
                               │
                        ┌──────┴───────┐
                        │LigneCommande │
                        │ - id         │
                        │ - quantite   │
                        │ - produit    │
                        │ - commande   │
                        └──────┬───────┘
                               │*
                               │
                        ┌──────┴───────┐
                        │  Commande    │
                        │ - id         │
                        │ - date       │
                        └──────────────┘
```

### Couches de l'Application

```
┌─────────────────────────────────────┐
│         Main / Tests                │  ← Point d'entrée
├─────────────────────────────────────┤
│         Services                    │  ← Logique métier
│  @Service + @Transactional          │
├─────────────────────────────────────┤
│         DAO (GenericDaoImpl)        │  ← Accès aux données
├─────────────────────────────────────┤
│         Hibernate                   │  ← ORM
├─────────────────────────────────────┤
│         MySQL                       │  ← Base de données
└─────────────────────────────────────┘
```

---

## ✅ Prérequis

1. **Java JDK 11** ou supérieur installé
2. **Maven 3.6+** installé
3. **MySQL** en cours d'exécution
4. **Configuration MySQL** :
   - Port : `3306` (ou `3307` selon votre config)
   - User : `root`
   - Password : (vide par défaut, ou modifiez `application.properties`)

---

## 🚀 Installation & Exécution

### 1. Cloner le projet
```bash
cd GestionStock
```

### 2. Vérifier la configuration MySQL
Ouvrir `src/main/resources/application.properties` et vérifier :
```properties
hibernate.connection.url=jdbc:mysql://localhost:3306/gestionstock?createDatabaseIfNotExist=true
hibernate.connection.username=root
hibernate.connection.password=
```
> La base de données `gestionstock` sera créée automatiquement.

### 3. Compiler et exécuter
```bash
mvn clean compile exec:java
```

**Cela va :**
- Créer la base de données et les tables automatiquement
- Insérer des données de test
- Exécuter tous les tests
- Afficher les résultats dans le terminal

---

## 🧪 Tests

### Exécuter le Programme Principal
```bash
mvn clean compile exec:java
```

### Exécuter les Tests Individuels

#### Test 1 : Produits par Catégorie
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.Test1_ProduitsParCategorie"
```

#### Test 2 : Produits Commandés entre Dates
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.Test2_ProduitsCommandesEntreDates"
```

#### Test 3 : Produits d'une Commande (Format Exercice)
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.Test3_ProduitsParCommande"
```

#### Test 4 : Produits > 100 DH (Requête Nommée)
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.Test4_ProduitsSuperieur100"
```

---

## ⚡ Fonctionnalités

### Fonctionnalités Principales

1. **Gestion des Catégories**
   - Créer, lire, modifier, supprimer des catégories

2. **Gestion des Produits**
   - CRUD complet
   - Afficher les produits par catégorie
   - Trouver les produits avec prix > 100 DH *(requête nommée)*

3. **Gestion des Commandes**
   - Créer des commandes avec plusieurs produits
   - Afficher les produits d'une commande (format détaillé)
   - Trouver les produits commandés entre deux dates

4. **Spring Dependency Injection**
   - Utilisation de `ApplicationContext` et `getBean()`
   - Services gérés par Spring (`@Service`)
   - Gestion transactionnelle (`@Transactional`)

### Méthodes Spécifiques (ProduitService)

| Méthode | Description |
|---------|-------------|
| `findByCategorie(int id)` | Liste des produits d'une catégorie |
| `findProduitsCommandesEntreDates(Date debut, Date fin)` | Produits commandés entre deux dates |
| `afficherProduitsParCommande(int id)` | Affichage formaté des produits d'une commande |
| `findProduitsSuperieurA100()` | Produits > 100 DH (utilise `@NamedQuery`) |

---

## 📁 Structure du Projet

```
GestionStock/
│
├── src/main/java/
│   └── ma/projet/
│       │
│       ├── Main.java                     # Point d'entrée principal (Spring)
│       │
│       ├── classes/                      # Entités JPA
│       │   ├── Categorie.java
│       │   ├── Produit.java             # Avec @NamedQuery
│       │   ├── Commande.java
│       │   └── LigneCommandeProduit.java
│       │
│       ├── config/                       # Configuration Spring
│       │   └── AppConfig.java           # @Configuration + @ComponentScan
│       │
│       ├── dao/                          # Couche DAO
│       │   ├── IDao.java                # Interface générique
│       │   └── GenericDaoImpl.java      # Implémentation CRUD
│       │
│       ├── service/                      # Couche Service
│       │   ├── CategorieService.java    # @Service
│       │   ├── ProduitService.java      # @Service (avec méthodes spécifiques)
│       │   ├── CommandeService.java     # @Service
│       │   └── LigneCommandeService.java # @Service
│       │
│       ├── test/                         # Programmes de test
│       │   ├── Test1_ProduitsParCategorie.java
│       │   ├── Test2_ProduitsCommandesEntreDates.java
│       │   ├── Test3_ProduitsParCommande.java
│       │   ├── Test4_ProduitsSuperieur100.java
│       │   └── TestApplication.java
│       │
│       └── util/
│           └── HibernateUtil.java        # Configuration Hibernate
│
├── src/main/resources/
│   └── application.properties            # Configuration DB
│
├── pom.xml                               # Dépendances Maven
└── README.md                             # Ce fichier
```

---

## 📊 Exemple de Sortie

Lorsque vous exécutez `mvn clean compile exec:java`, vous verrez :

```
╔═══════════════════════════════════════════════════════╗
║   APPLICATION DE GESTION DE STOCK                    ║
║   Using Spring Dependency Injection (getBean)        ║
╚═══════════════════════════════════════════════════════╝

>>> TEST 1: Création des Catégories
─────────────────────────────────────
✓ 3 catégories créées avec succès

>>> TEST 2: Affichage de toutes les Catégories
─────────────────────────────────────
  • Categorie{id=1, code='ELEC', libelle='Electronique'}
  • Categorie{id=2, code='INFO', libelle='Informatique'}
  • Categorie{id=3, code='MODE', libelle='Mode et Vêtements'}

>>> TEST 4: Produits par Catégorie
─────────────────────────────────────

📦 Catégorie: Electronique
   • TEL001          3500.00 DH
   • TEL002          8000.00 DH

📦 Catégorie: Informatique
   • LAP001          12500.00 DH
   • SOU001          250.00 DH

>>> TEST 5: Produits dont le prix > 100 DH
           (Requête Nommée)
─────────────────────────────────────
   • LAP001          12500.00 DH
   • TEL001          3500.00 DH
   • SOU001          250.00 DH
   • TEL002          8000.00 DH
   • JEAN01          450.00 DH
   Total: 5 produit(s)

>>> TEST 8: Affichage des Commandes avec Produits
           (Format selon l'exercice)
═══════════════════════════════════════════════════════

Commande : 1     Date : Thu Oct 24 09:44:15 WEST 2025
Liste des produits :
Référence   Prix        Quantité  
LAP001      12500.0 DH  2         
SOU001      250.0 DH    5         
───────────────────────────────────────────────────────

>>> TEST 10: Statistiques de la Base de Données
─────────────────────────────────────
   📊 Catégories: 3
   📦 Produits: 5
   🛒 Commandes: 2
   📋 Lignes de commande: 4

🔌 Hibernate SessionFactory fermé.
🔌 Spring ApplicationContext fermé.
```

---

## 🎯 Points Clés

### 1. Spring Dependency Injection
Au lieu d'utiliser `new` :
```java
// ❌ Avant
ProduitService produitService = new ProduitService();

// ✅ Maintenant (Spring)
ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
ProduitService produitService = context.getBean(ProduitService.class);
```

### 2. Requête Nommée (@NamedQuery)
Définie dans `Produit.java` :
```java
@NamedQuery(
    name = "Produit.findByPrixSuperieurA100",
    query = "SELECT p FROM Produit p WHERE p.prix > 100"
)
```

Utilisée dans `ProduitService` :
```java
public List<Produit> findProduitsSuperieurA100() {
    return session.createNamedQuery("Produit.findByPrixSuperieurA100", Produit.class).list();
}
```

### 3. Format d'Affichage selon l'Exercice
La méthode `afficherProduitsParCommande()` affiche :
```
Commande : 4     Date : 14 Mars 2013
Liste des produits :
Référence   Prix    Quantité
ES12        120 DH  7
ZR85        100 DH  14
```

### 4. Configuration Automatique
- Base de données créée automatiquement
- Tables générées depuis les entités
- Pas besoin de scripts SQL

---

## 🔧 Configuration MySQL

Si votre MySQL utilise un mot de passe ou un port différent, modifiez `src/main/resources/application.properties` :

```properties
hibernate.connection.url=jdbc:mysql://localhost:3306/gestionstock?createDatabaseIfNotExist=true
hibernate.connection.username=root
hibernate.connection.password=votre_mot_de_passe
```

---

## 📝 Commandes Utiles

### Vérifier MySQL
```sql
-- Se connecter à MySQL
mysql -u root -p

-- Vérifier la base de données
USE gestionstock;
SHOW TABLES;

-- Voir les données
SELECT * FROM Categorie;
SELECT * FROM Produit;
SELECT * FROM Commande;
```

### Réinitialiser la Base de Données
```sql
DROP DATABASE gestionstock;
```
Ensuite, relancer l'application : `mvn clean compile exec:java`

---

## ✅ Checklist des Exigences

- ✅ **Couche Persistance** : Entités + Configuration Hibernate
- ✅ **Interface IDao générique** : `IDao<T>` avec CRUD
- ✅ **Implémentation générique** : `GenericDaoImpl<T>`
- ✅ **4 Services** : Categorie, Produit, Commande, LigneCommande
- ✅ **Annotations Spring** : `@Service` et `@Transactional`
- ✅ **Produits par catégorie** : `findByCategorie()`
- ✅ **Produits entre dates** : `findProduitsCommandesEntreDates()`
- ✅ **Produits d'une commande** : `afficherProduitsParCommande()`
- ✅ **Prix > 100 DH** : Requête nommée `@NamedQuery`
- ✅ **Spring DI** : Utilisation de `getBean()` au lieu de `new`
- ✅ **Tests individuels** : 4 programmes de test séparés

---

## 👨‍💻 Auteur

Développé pour l'exercice de Gestion de Stock - EMSI

---

## 📄 Licence

Projet éducatif - EMSI 2025
