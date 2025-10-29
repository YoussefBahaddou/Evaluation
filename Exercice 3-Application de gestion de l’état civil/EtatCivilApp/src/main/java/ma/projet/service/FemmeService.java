package ma.projet.service;

import java.util.Date;
import java.util.List;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

public class FemmeService implements IDao<Femme> {

    @Override
    public boolean create(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Femme o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Femme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Femme.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Femme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Femme> query = session.createQuery("from Femme", Femme.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    public int getNombreEnfantsEntreDeuxDates(Femme femme, Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Long> query = session.createQuery(
                "select sum(m.nbrEnfant) from Mariage m where m.femme = :femme and m.dateDebut >= :dateDebut and m.dateDebut <= :dateFin",
                Long.class);
            query.setParameter("femme", femme);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            Long result = query.uniqueResult();
            return result != null ? result.intValue() : 0;
        } finally {
            session.close();
        }
    }

    public List<Femme> getFemmesMarieesAuMoinsDeuxFois() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Femme> query = session.createQuery(
                "select f from Femme f where (select count(m) from Mariage m where m.femme = f) >= 2",
                Femme.class);
            return query.list();
        } finally {
            session.close();
        }
    }

    public long getNombreHommesMariesAQuatreFemmesEntreDeuxDates(Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Mariage> mariageRoot = cq.from(Mariage.class);
            cq.select(cb.countDistinct(mariageRoot.get("homme")))
                .where(cb.and(
                    cb.greaterThanOrEqualTo(mariageRoot.get("dateDebut"), dateDebut),
                    cb.lessThanOrEqualTo(mariageRoot.get("dateDebut"), dateFin)
                ))
                .groupBy(mariageRoot.get("homme"))
                .having(cb.greaterThanOrEqualTo(cb.count(mariageRoot), 4L));
            Query<Long> query = session.createQuery(cq);
            return query.list().size();
        } finally {
            session.close();
        }
    }

    public void afficherMariagesDunHomme(Homme homme) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Mariage> query = session.createQuery(
                "from Mariage m where m.homme = :homme order by m.dateDebut",
                Mariage.class);
            query.setParameter("homme", homme);
            List<Mariage> mariages = query.list();

            System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
            System.out.println("Mariages En Cours :");
            int countEnCours = 1;
            for (Mariage m : mariages) {
                if (m.getDateFin() == null) {
                    System.out.println(countEnCours + ". Femme : " + m.getFemme().getNom() + " " + m.getFemme().getPrenom() +
                        "   Date Début : " + m.getDateDebut() + "    Nbr Enfants : " + m.getNbrEnfant());
                    countEnCours++;
                }
            }

            System.out.println("Mariages échoués :");
            int countEchoues = 1;
            for (Mariage m : mariages) {
                if (m.getDateFin() != null) {
                    System.out.println(countEchoues + ". Femme : " + m.getFemme().getNom() + " " + m.getFemme().getPrenom() +
                        "   Date Début : " + m.getDateDebut() + "    Date Fin : " + m.getDateFin() + "    Nbr Enfants : " + m.getNbrEnfant());
                    countEchoues++;
                }
            }
        } finally {
            session.close();
        }
    }
}
