package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.dao.GenericDaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class ProduitService extends GenericDaoImpl<Produit> {
    
    /**
     * Find products by category ID
     */
    public List<Produit> findByCategorie(int categorieId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Produit p WHERE p.categorie.id = :categorieId", Produit.class)
                .setParameter("categorieId", categorieId)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Find products with price greater than specified amount
     */
    public List<Produit> findByPriceGreaterThan(float price) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Produit p WHERE p.prix > :price", Produit.class)
                .setParameter("price", price)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * EXERCICE REQUIREMENT: Find products with price > 100 DH using named query
     */
    public List<Produit> findProduitsSuperieurA100() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Produit.findByPrixSuperieurA100", Produit.class)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * EXERCICE REQUIREMENT: Find products ordered between two dates
     */
    public List<Produit> findProduitsCommandesEntreDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Get distinct products from orders between dates
            return session.createQuery(
                "SELECT DISTINCT lcp.produit FROM LigneCommandeProduit lcp " +
                "WHERE lcp.commande.date BETWEEN :dateDebut AND :dateFin",
                Produit.class)
                .setParameter("dateDebut", dateDebut)
                .setParameter("dateFin", dateFin)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * EXERCICE REQUIREMENT: Find products in a specific order with details
     * Returns the line items (which include product, quantity, etc.)
     */
    public List<LigneCommandeProduit> findProduitsParCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM LigneCommandeProduit lcp " +
                "WHERE lcp.commande.id = :commandeId",
                LigneCommandeProduit.class)
                .setParameter("commandeId", commandeId)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * EXERCICE REQUIREMENT: Display products in an order with formatted output
     */
    public void afficherProduitsParCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<LigneCommandeProduit> lignes = session.createQuery(
                "FROM LigneCommandeProduit lcp " +
                "LEFT JOIN FETCH lcp.produit p " +
                "LEFT JOIN FETCH lcp.commande c " +
                "WHERE lcp.commande.id = :commandeId",
                LigneCommandeProduit.class)
                .setParameter("commandeId", commandeId)
                .list();
            
            if (lignes.isEmpty()) {
                System.out.println("Aucun produit trouvé pour cette commande.");
                return;
            }
            
            // Display as required in exercise
            LigneCommandeProduit first = lignes.get(0);
            System.out.println("Commande : " + commandeId + 
                             "     Date : " + first.getCommande().getDate());
            System.out.println("Liste des produits :");
            System.out.printf("%-12s %-12s %-10s%n", "Référence", "Prix", "Quantité");
            
            for (LigneCommandeProduit ligne : lignes) {
                System.out.printf("%-12s %-12s %-10d%n",
                    ligne.getProduit().getReference(),
                    ligne.getProduit().getPrix() + " DH",
                    ligne.getQuantite());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
