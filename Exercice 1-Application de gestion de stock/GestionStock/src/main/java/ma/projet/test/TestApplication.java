package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

import java.util.Date;
import java.util.List;

public class TestApplication {
    
    public static void main(String[] args) {
        // Initialize services
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneService = new LigneCommandeService();
        
        System.out.println("=================================================");
        System.out.println("  APPLICATION DE GESTION DE STOCK - TEST");
        System.out.println("=================================================\n");
        
        try {
            // TEST 1: Create Categories
            System.out.println(">>> TEST 1: Creating Categories...");
            Categorie cat1 = new Categorie("ELEC", "Electronique");
            Categorie cat2 = new Categorie("INFO", "Informatique");
            Categorie cat3 = new Categorie("MODE", "Mode et Vetements");
            
            categorieService.create(cat1);
            categorieService.create(cat2);
            categorieService.create(cat3);
            System.out.println("✓ 3 categories created successfully\n");
            
            // TEST 2: Display all categories
            System.out.println(">>> TEST 2: Displaying All Categories...");
            List<Categorie> categories = categorieService.findAll();
            categories.forEach(System.out::println);
            System.out.println();
            
            // TEST 3: Create Products
            System.out.println(">>> TEST 3: Creating Products...");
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
            System.out.println("✓ 5 products created successfully\n");
            
            // TEST 4: Display all products
            System.out.println(">>> TEST 4: Displaying All Products...");
            List<Produit> produits = produitService.findAll();
            produits.forEach(System.out::println);
            System.out.println();
            
            // TEST 5: Find products by category
            System.out.println(">>> TEST 5: Finding Products in 'Electronique' Category...");
            List<Produit> produitsElec = produitService.findByCategorie(cat1.getId());
            produitsElec.forEach(System.out::println);
            System.out.println();
            
            // TEST 6: Find products with price > 1000
            System.out.println(">>> TEST 6: Finding Products with Price > 1000 DH...");
            List<Produit> expensiveProducts = produitService.findByPriceGreaterThan(1000.0f);
            expensiveProducts.forEach(System.out::println);
            System.out.println();
            
            // TEST 7: Create Orders
            System.out.println(">>> TEST 7: Creating Orders...");
            Commande cmd1 = new Commande(new Date());
            Commande cmd2 = new Commande(new Date());
            
            commandeService.create(cmd1);
            commandeService.create(cmd2);
            System.out.println("✓ 2 orders created successfully\n");
            
            // TEST 8: Create Order Line Items (products in orders)
            System.out.println(">>> TEST 8: Adding Products to Orders...");
            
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
            System.out.println("✓ Order line items created successfully\n");
            
            // TEST 9: Display orders with their products
            System.out.println(">>> TEST 9: Displaying Orders with Products...");
            List<Commande> commandes = commandeService.findAll();
            for (Commande cmd : commandes) {
                System.out.println(cmd);
                List<LigneCommandeProduit> lignes = ligneService.findByCommande(cmd.getId());
                double total = 0;
                for (LigneCommandeProduit ligne : lignes) {
                    double subtotal = ligne.getProduit().getPrix() * ligne.getQuantite();
                    System.out.println("  - " + ligne.getProduit().getReference() + 
                                     " x" + ligne.getQuantite() + 
                                     " = " + subtotal + " DH");
                    total += subtotal;
                }
                System.out.println("  TOTAL: " + total + " DH\n");
            }
            
            // TEST 10: Update a product
            System.out.println(">>> TEST 10: Updating Product Price...");
            Produit produitToUpdate = produitService.findById(p1.getId());
            System.out.println("Before: " + produitToUpdate);
            produitToUpdate.setPrix(11999.00f);
            produitService.update(produitToUpdate);
            System.out.println("After: " + produitService.findById(p1.getId()));
            System.out.println();
            
            // TEST 11: Find products containing a specific product
            System.out.println(">>> TEST 11: Finding Orders Containing Product 'LAP001'...");
            List<LigneCommandeProduit> ordersWithLaptop = ligneService.findByProduit(p1.getId());
            for (LigneCommandeProduit ligne : ordersWithLaptop) {
                System.out.println("Order #" + ligne.getCommande().getId() + 
                                 " - Quantity: " + ligne.getQuantite());
            }
            System.out.println();
            
            // TEST 12: Delete a category (will fail if products exist)
            System.out.println(">>> TEST 12: Attempting to Delete an Empty Category...");
            Categorie emptyCategory = new Categorie("TEST", "Test Category");
            categorieService.create(emptyCategory);
            System.out.println("Created: " + emptyCategory);
            categorieService.delete(emptyCategory);
            System.out.println("✓ Empty category deleted successfully\n");
            
            // TEST 13: Statistics
            System.out.println(">>> TEST 13: Database Statistics...");
            System.out.println("Total Categories: " + categorieService.findAll().size());
            System.out.println("Total Products: " + produitService.findAll().size());
            System.out.println("Total Orders: " + commandeService.findAll().size());
            System.out.println("Total Order Lines: " + ligneService.findAll().size());
            
            System.out.println("\n=================================================");
            System.out.println("  ALL TESTS COMPLETED SUCCESSFULLY! ✓");
            System.out.println("=================================================");
            
        } catch (Exception e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close Hibernate session factory
            HibernateUtil.shutdown();
            System.out.println("\nHibernate SessionFactory closed.");
        }
    }
}
