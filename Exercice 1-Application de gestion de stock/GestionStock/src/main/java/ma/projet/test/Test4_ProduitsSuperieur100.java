package ma.projet.test;

import ma.projet.classes.Produit;
import ma.projet.config.AppConfig;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

/**
 * TEST 4: Afficher la liste des produits dont le prix est supérieur à 100 DH
 * en utilisant une requête nommée (Named Query)
 */
public class Test4_ProduitsSuperieur100 {
    
    public static void main(String[] args) {
        // Create Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get bean from Spring container
        ProduitService produitService = context.getBean(ProduitService.class);
        
        try {
            System.out.println("====================================================");
            System.out.println("TEST 4: Produits dont le prix > 100 DH");
            System.out.println("       (Requête nommée)");
            System.out.println("====================================================\n");
            
            // Use named query as required by the exercise
            List<Produit> produits = produitService.findProduitsSuperieurA100();
            
            if (produits == null || produits.isEmpty()) {
                System.out.println("Aucun produit trouvé avec un prix supérieur à 100 DH.");
                System.out.println("Astuce: Exécutez TestApplication pour créer des produits.");
            } else {
                System.out.println("Produits dont le prix est supérieur à 100 DH:\n");
                System.out.printf("%-10s %-20s %-15s %-20s%n", 
                    "ID", "Référence", "Prix", "Catégorie");
                System.out.println("─".repeat(70));
                
                for (Produit p : produits) {
                    System.out.printf("%-10d %-20s %-15.2f DH %-20s%n",
                        p.getId(),
                        p.getReference(),
                        p.getPrix(),
                        p.getCategorie() != null ? p.getCategorie().getLibelle() : "N/A");
                }
                
                System.out.println("\nTotal: " + produits.size() + " produit(s)");
                
                // Calculate statistics
                double totalValue = produits.stream()
                    .mapToDouble(Produit::getPrix)
                    .sum();
                double avgPrice = produits.stream()
                    .mapToDouble(Produit::getPrix)
                    .average()
                    .orElse(0.0);
                
                System.out.println("\n--- Statistiques ---");
                System.out.printf("Valeur totale: %.2f DH%n", totalValue);
                System.out.printf("Prix moyen: %.2f DH%n", avgPrice);
            }
            
            System.out.println("\n====================================================");
            System.out.println("TEST 4 terminé avec succès!");
            System.out.println("Note: Requête nommée utilisée (voir @NamedQuery dans Produit.java)");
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
