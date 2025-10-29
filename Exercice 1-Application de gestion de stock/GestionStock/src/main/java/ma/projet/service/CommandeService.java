package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.dao.GenericDaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class CommandeService extends GenericDaoImpl<Commande> {
    
    /**
     * Find orders between two dates
     */
    public List<Commande> findBetweenDates(Date startDate, Date endDate) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Commande c WHERE c.date BETWEEN :startDate AND :endDate", Commande.class)
                .setParameter("startDate", startDate)
                .setParameter("endDate", endDate)
                .list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
