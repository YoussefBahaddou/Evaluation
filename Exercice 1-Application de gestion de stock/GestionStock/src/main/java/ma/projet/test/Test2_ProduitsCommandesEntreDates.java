package ma.projet.test;

import ma.projet.classes.Produit;
import ma.projet.config.AppConfig;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * TEST 2: Afficher les produits commandés entre deux dates
 */
public class Test2_ProduitsCommandesEntreDates {
    
    public static void main(String[] args) {
        // Create Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get bean from Spring container
        ProduitService produitService = context.getBean(ProduitService.class);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        
        try {
            System.out.println("====================================================");
            System.out.println("TEST 2: Produits commandés entre deux dates");
            System.out.println("====================================================\n");
            
            // Define date range - last 30 days to today
            Calendar cal = Calendar.getInstance();
            Date dateFin = cal.getTime();
            cal.add(Calendar.DAY_OF_MONTH, -30);
            Date dateDebut = cal.getTime();
            
            System.out.println("Période: " + sdf.format(dateDebut) + " - " + sdf.format(dateFin));
            System.out.println("─────────────────────────────────────────────────────");
            
            List<Produit> produits = produitService.findProduitsCommandesEntreDates(dateDebut, dateFin);
            
            if (produits == null || produits.isEmpty()) {
                System.out.println("\nAucun produit commandé durant cette période.");
                System.out.println("Astuce: Exécutez TestApplication pour créer des commandes.");
            } else {
                System.out.println("\nProduits commandés durant cette période:");
                System.out.printf("%-15s %-20s %-15s%n", "ID", "Référence", "Prix");
                System.out.println("─".repeat(50));
                
                for (Produit p : produits) {
                    System.out.printf("%-15d %-20s %-15.2f DH%n",
                        p.getId(), p.getReference(), p.getPrix());
                }
                
                System.out.println("\nTotal: " + produits.size() + " produit(s) différent(s) commandé(s)");
            }
            
            System.out.println("\n====================================================");
            System.out.println("TEST 2 terminé avec succès!");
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
