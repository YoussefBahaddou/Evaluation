package ma.projet;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.config.AppConfig;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Date;
import java.util.List;

/**
 * Main Application Entry Point
 * Uses Spring ApplicationContext to get beans instead of 'new' keyword
 */
public class Main {
    
    public static void main(String[] args) {
        // Create Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get beans from Spring container instead of using 'new'
        CategorieService categorieService = context.getBean(CategorieService.class);
        ProduitService produitService = context.getBean(ProduitService.class);
        CommandeService commandeService = context.getBean(CommandeService.class);
        LigneCommandeService ligneService = context.getBean(LigneCommandeService.class);
        
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║   APPLICATION DE GESTION DE STOCK                    ║");
        System.out.println("║   Using Spring Dependency Injection (getBean)        ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");
        
        try {
            // TEST 1: Create Categories
            System.out.println(">>> TEST 1: Création des Catégories");
            System.out.println("─────────────────────────────────────");
            Categorie cat1 = new Categorie("ELEC", "Electronique");
            Categorie cat2 = new Categorie("INFO", "Informatique");
            Categorie cat3 = new Categorie("MODE", "Mode et Vêtements");
            
            categorieService.create(cat1);
            categorieService.create(cat2);
            categorieService.create(cat3);
            System.out.println("✓ 3 catégories créées avec succès\n");
            
            // TEST 2: Display all categories
            System.out.println(">>> TEST 2: Affichage de toutes les Catégories");
            System.out.println("─────────────────────────────────────");
            List<Categorie> categories = categorieService.findAll();
            categories.forEach(cat -> System.out.println("  • " + cat));
            System.out.println();
            
            // TEST 3: Create Products
            System.out.println(">>> TEST 3: Création des Produits");
            System.out.println("─────────────────────────────────────");
            Produit p1 = new Produit("LAP001", 12500.00f, cat2);
            Produit p2 = new Produit("TEL001", 3500.00f, cat1);
            Produit p3 = new Produit("SOU001", 250.00f, cat2);
            Produit p4 = new Produit("TEL002", 8000.00f, cat1);
            Produit p5 = new Produit("JEAN01", 450.00f, cat3);
            
            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);
            produitService.create(p5);
            System.out.println("✓ 5 produits créés avec succès\n");
            
            // TEST 4: Display products by category
            System.out.println(">>> TEST 4: Produits par Catégorie");
            System.out.println("─────────────────────────────────────");
            for (Categorie cat : categories) {
                System.out.println("\n📦 Catégorie: " + cat.getLibelle());
                List<Produit> produits = produitService.findByCategorie(cat.getId());
                if (produits != null && !produits.isEmpty()) {
                    produits.forEach(p -> System.out.printf("   • %-15s %.2f DH%n", 
                        p.getReference(), p.getPrix()));
                } else {
                    System.out.println("   (Aucun produit)");
                }
            }
            System.out.println();
            
            // TEST 5: Products with price > 100 DH (Named Query)
            System.out.println(">>> TEST 5: Produits dont le prix > 100 DH");
            System.out.println("           (Requête Nommée)");
            System.out.println("─────────────────────────────────────");
            List<Produit> produitsSuperieur100 = produitService.findProduitsSuperieurA100();
            if (produitsSuperieur100 != null && !produitsSuperieur100.isEmpty()) {
                produitsSuperieur100.forEach(p -> 
                    System.out.printf("   • %-15s %.2f DH%n", p.getReference(), p.getPrix()));
                System.out.println("   Total: " + produitsSuperieur100.size() + " produit(s)");
            }
            System.out.println();
            
            // TEST 6: Create Orders
            System.out.println(">>> TEST 6: Création des Commandes");
            System.out.println("─────────────────────────────────────");
            Commande cmd1 = new Commande(new Date());
            Commande cmd2 = new Commande(new Date());
            
            commandeService.create(cmd1);
            commandeService.create(cmd2);
            System.out.println("✓ 2 commandes créées avec succès\n");
            
            // TEST 7: Add products to orders
            System.out.println(">>> TEST 7: Ajout de produits aux commandes");
            System.out.println("─────────────────────────────────────");
            
            // Order 1: 2 laptops + 5 mice
            LigneCommandeProduit ligne1 = new LigneCommandeProduit(2, p1, cmd1);
            LigneCommandeProduit ligne2 = new LigneCommandeProduit(5, p3, cmd1);
            
            // Order 2: 1 phone + 3 jeans
            LigneCommandeProduit ligne3 = new LigneCommandeProduit(1, p2, cmd2);
            LigneCommandeProduit ligne4 = new LigneCommandeProduit(3, p5, cmd2);
            
            ligneService.create(ligne1);
            ligneService.create(ligne2);
            ligneService.create(ligne3);
            ligneService.create(ligne4);
            System.out.println("✓ Lignes de commande créées avec succès\n");
            
            // TEST 8: Display orders with products (Formatted as per exercise)
            System.out.println(">>> TEST 8: Affichage des Commandes avec Produits");
            System.out.println("           (Format selon l'exercice)");
            System.out.println("═══════════════════════════════════════════════════════");
            List<Commande> commandes = commandeService.findAll();
            for (Commande cmd : commandes) {
                System.out.println();
                produitService.afficherProduitsParCommande(cmd.getId());
                System.out.println("───────────────────────────────────────────────────────");
            }
            System.out.println();
            
            // TEST 9: Products ordered between dates
            System.out.println(">>> TEST 9: Produits commandés entre deux dates");
            System.out.println("─────────────────────────────────────");
            java.util.Calendar cal = java.util.Calendar.getInstance();
            Date dateFin = cal.getTime();
            cal.add(java.util.Calendar.DAY_OF_MONTH, -30);
            Date dateDebut = cal.getTime();
            
            List<Produit> produitsCommandes = produitService.findProduitsCommandesEntreDates(dateDebut, dateFin);
            if (produitsCommandes != null && !produitsCommandes.isEmpty()) {
                produitsCommandes.forEach(p -> 
                    System.out.printf("   • %-15s %.2f DH%n", p.getReference(), p.getPrix()));
                System.out.println("   Total: " + produitsCommandes.size() + " produit(s) commandé(s)");
            }
            System.out.println();
            
            // TEST 10: Statistics
            System.out.println(">>> TEST 10: Statistiques de la Base de Données");
            System.out.println("─────────────────────────────────────");
            System.out.println("   📊 Catégories: " + categorieService.findAll().size());
            System.out.println("   📦 Produits: " + produitService.findAll().size());
            System.out.println("   🛒 Commandes: " + commandeService.findAll().size());
            System.out.println("   📋 Lignes de commande: " + ligneService.findAll().size());
            
        } catch (Exception e) {
            System.err.println("\n❌ ERREUR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close Hibernate session factory
            HibernateUtil.shutdown();
            System.out.println("\n🔌 Hibernate SessionFactory fermé.");
            
            // Close Spring context
            ((AnnotationConfigApplicationContext) context).close();
            System.out.println("🔌 Spring ApplicationContext fermé.");
        }
    }
}
