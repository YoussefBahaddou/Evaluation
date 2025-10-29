package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.GenericDaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LigneCommandeService extends GenericDaoImpl<LigneCommandeProduit> {
    
    /**
     * Find all line items for a specific order
     */
    public List<LigneCommandeProduit> findByCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM LigneCommandeProduit lcp WHERE lcp.commande.id = :commandeId", 
                LigneCommandeProduit.class)
                .setParameter("commandeId", commandeId)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Find all orders containing a specific product
     */
    public List<LigneCommandeProduit> findByProduit(int produitId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM LigneCommandeProduit lcp WHERE lcp.produit.id = :produitId", 
                LigneCommandeProduit.class)
                .setParameter("produitId", produitId)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
