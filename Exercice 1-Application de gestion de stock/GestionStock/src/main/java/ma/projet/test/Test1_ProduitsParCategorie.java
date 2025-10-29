package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.config.AppConfig;
import ma.projet.service.CategorieService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

/**
 * TEST 1: Afficher la liste des produits par catégorie
 */
public class Test1_ProduitsParCategorie {
    
    public static void main(String[] args) {
        // Create Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get beans from Spring container
        ProduitService produitService = context.getBean(ProduitService.class);
        CategorieService categorieService = context.getBean(CategorieService.class);
        
        try {
            System.out.println("====================================================");
            System.out.println("TEST 1: Afficher les produits par catégorie");
            System.out.println("====================================================\n");
            
            // Get all categories
            List<Categorie> categories = categorieService.findAll();
            
            if (categories.isEmpty()) {
                System.out.println("Aucune catégorie trouvée dans la base de données.");
                System.out.println("Veuillez exécuter TestApplication pour créer des données.");
                return;
            }
            
            // Display products for each category
            for (Categorie categorie : categories) {
                System.out.println("\n>>> Catégorie: " + categorie.getLibelle() + 
                                 " (Code: " + categorie.getCode() + ")");
                System.out.println("─────────────────────────────────────────────");
                
                List<Produit> produits = produitService.findByCategorie(categorie.getId());
                
                if (produits == null || produits.isEmpty()) {
                    System.out.println("  Aucun produit dans cette catégorie");
                } else {
                    System.out.printf("  %-15s %-15s%n", "Référence", "Prix");
                    System.out.println("  " + "─".repeat(30));
                    for (Produit p : produits) {
                        System.out.printf("  %-15s %-15.2f DH%n", 
                            p.getReference(), p.getPrix());
                    }
                    System.out.println("\n  Total: " + produits.size() + " produit(s)");
                }
            }
            
            System.out.println("\n====================================================");
            System.out.println("TEST 1 terminé avec succès!");
            System.out.println("====================================================");
            
        } catch (Exception e) {
            System.err.println("ERREUR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
            ((AnnotationConfigApplicationContext) context).close();
        }
    }
}
