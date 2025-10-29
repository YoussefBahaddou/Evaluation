package ma.projet.service;

import java.util.List;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class ProjetService implements IDao<Projet> {

    @Override
    public boolean create(Projet o) {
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
    public boolean update(Projet o) {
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
    public boolean delete(Projet o) {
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
    public Projet findById(int id) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return (Projet) session.get(Projet.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Projet> findAll() {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Projet").list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des tâches planifiées pour un projet
    public List<Tache> getTachesPlanifiees(Projet projet) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Tache t where t.projet = :projet")
                    .setParameter("projet", projet)
                    .list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des tâches réalisées avec les dates réelles
    public List<Object[]> getTachesRealiseesAvecDates(Projet projet) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery(
                    "select t, et.dateDebutReelle, et.dateFinReelle " +
                    "from Tache t join t.employeTaches et " +
                    "where t.projet = :projet and et.dateDebutReelle is not null and et.dateFinReelle is not null")
                    .setParameter("projet", projet)
                    .list();
        } finally {
            session.close();
        }
    }
}
