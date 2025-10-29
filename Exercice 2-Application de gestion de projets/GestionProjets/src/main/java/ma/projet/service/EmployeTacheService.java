package ma.projet.service;

import java.util.List;
import ma.projet.classes.EmployeTache;
import ma.projet.dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

@Service
public class EmployeTacheService implements IDao<EmployeTache> {

    @Override
    public boolean create(EmployeTache o) {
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
    public boolean update(EmployeTache o) {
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
    public boolean delete(EmployeTache o) {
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
    public EmployeTache findById(int id) {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return (EmployeTache) session.get(EmployeTache.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<EmployeTache> findAll() {
        Session session = ma.projet.util.HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from EmployeTache").list();
        } finally {
            session.close();
        }
    }
}
