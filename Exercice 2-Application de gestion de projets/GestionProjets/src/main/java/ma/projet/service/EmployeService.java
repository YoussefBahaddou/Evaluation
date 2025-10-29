package ma.projet.service;

import java.util.List;
import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class EmployeService implements IDao<Employe> {

    @Override
    public boolean create(Employe o) {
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
    public boolean update(Employe o) {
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
    public boolean delete(Employe o) {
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
    public Employe findById(int id) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return (Employe) session.get(Employe.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Employe> findAll() {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Employe").list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des tâches réalisées par un employé
    public List<Tache> getTachesRealiseesParEmploye(Employe employe) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery(
                    "select distinct t from Tache t join t.employeTaches et " +
                    "where et.employe = :employe and et.dateDebutReelle is not null and et.dateFinReelle is not null")
                    .setParameter("employe", employe)
                    .list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des projets gérés par un employé
    public List<Projet> getProjetsGeresParEmploye(Employe employe) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Projet p where p.chefDeProjet = :employe")
                    .setParameter("employe", employe)
                    .list();
        } finally {
            session.close();
        }
    }
}
