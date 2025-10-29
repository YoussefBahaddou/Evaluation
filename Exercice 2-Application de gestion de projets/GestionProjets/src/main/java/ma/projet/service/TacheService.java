package ma.projet.service;

import java.util.Date;
import java.util.List;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class TacheService implements IDao<Tache> {

    @Override
    public boolean create(Tache o) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Tache o) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Tache o) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Tache findById(int id) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return (Tache) session.get(Tache.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Tache> findAll() {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Tache").list();
        } finally {
            session.close();
        }
    }

    // Afficher les tâches dont le prix est supérieur à 1000 DH (requête nommée)
    public List<Tache> getTachesPrixSuperieur1000() {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.getNamedQuery("Tache.findByPrixGreaterThan")
                    .setParameter("prix", 1000.0)
                    .list();
        } finally {
            session.close();
        }
    }

    // Afficher les tâches réalisées entre deux dates
    public List<Tache> getTachesRealiseesEntreDates(Date dateDebut, Date dateFin) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery(
                    "select distinct t from Tache t join t.employeTaches et " +
                    "where et.dateDebutReelle >= :dateDebut and et.dateFinReelle <= :dateFin")
                    .setParameter("dateDebut", dateDebut)
                    .setParameter("dateFin", dateFin)
                    .list();
        } finally {
            session.close();
        }
    }
}
