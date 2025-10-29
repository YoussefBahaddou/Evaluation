package ma.projet.test;

import ma.projet.classes.Commande;
import ma.projet.config.AppConfig;
import ma.projet.service.CommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

/**
 * TEST 3: Afficher les produits commandés dans une commande donnée
 * Format attendu selon l'exercice:
 * Commande : 4     Date : 14 Mars 2013
 * Liste des produits :
 * Référence   Prix    Quantité
 * ES12        120 DH  7
 * ZR85        100 DH  14
 * EE85        200 DH  5
 */
public class Test3_ProduitsParCommande {
    
    public static void main(String[] args) {
        // Create Spring Application Context
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Get beans from Spring container
        ProduitService produitService = context.getBean(ProduitService.class);
        CommandeService commandeService = context.getBean(CommandeService.class);
        
        try {
            System.out.println("====================================================");
            System.out.println("TEST 3: Afficher les produits d'une commande");
            System.out.println("====================================================\n");
            
            // Get all orders to display available ones
            List<Commande> commandes = commandeService.findAll();
            
            if (commandes == null || commandes.isEmpty()) {
                System.out.println("Aucune commande trouvée dans la base de données.");
                System.out.println("Veuillez exécuter TestApplication pour créer des commandes.");
                return;
            }
            
            System.out.println("Commandes disponibles:");
            for (Commande cmd : commandes) {
                System.out.println("  - Commande ID: " + cmd.getId() + ", Date: " + cmd.getDate());
            }
            
            // Display products for each order
            System.out.println("\n════════════════════════════════════════════════════");
            for (Commande cmd : commandes) {
                System.out.println();
                produitService.afficherProduitsParCommande(cmd.getId());
                System.out.println("────────────────────────────────────────────────────");
            }
            
            System.out.println("\n====================================================");
            System.out.println("TEST 3 terminé avec succès!");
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
