package ma.projet;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestProjetService {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        EmployeService employeService = context.getBean(EmployeService.class);
        ProjetService projetService = context.getBean(ProjetService.class);
        TacheService tacheService = context.getBean(TacheService.class);

        try {
            // Create an employee
            Employe emp = new Employe("Dupont", "Jean", "0123456789");
            employeService.create(emp);

            // Create a project
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dateDebut = sdf.parse("2023-01-01");
            Date dateFin = sdf.parse("2023-12-31");
            Projet projet = new Projet("Gestion de stock", dateDebut, dateFin, emp);
            projetService.create(projet);

            // Create tasks
            Tache tache1 = new Tache("Analyse", sdf.parse("2023-02-01"), sdf.parse("2023-02-15"), 1500.0, projet);
            Tache tache2 = new Tache("Conception", sdf.parse("2023-03-01"), sdf.parse("2023-03-15"), 2000.0, projet);
            tacheService.create(tache1);
            tacheService.create(tache2);

            // Display tasks planned for the project
            System.out.println("Tâches planifiées pour le projet " + projet.getNom() + ":");
            List<Tache> tachesPlanifiees = projetService.getTachesPlanifiees(projet);
            for (Tache t : tachesPlanifiees) {
                System.out.println(t.getNom() + " - " + t.getDateDebut() + " à " + t.getDateFin());
            }

            // Display tasks realized with real dates (assuming some EmployeTache are created)
            System.out.println("\nTâches réalisées avec dates réelles pour le projet " + projet.getNom() + ":");
            List<Object[]> tachesRealisees = projetService.getTachesRealiseesAvecDates(projet);
            for (Object[] obj : tachesRealisees) {
                Tache t = (Tache) obj[0];
                Date debutReelle = (Date) obj[1];
                Date finReelle = (Date) obj[2];
                System.out.println(t.getNom() + " - " + debutReelle + " à " + finReelle);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
