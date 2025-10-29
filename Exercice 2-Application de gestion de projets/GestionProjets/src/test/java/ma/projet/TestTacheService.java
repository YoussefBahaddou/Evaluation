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

public class TestTacheService {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        EmployeService employeService = context.getBean(EmployeService.class);
        ProjetService projetService = context.getBean(ProjetService.class);
        TacheService tacheService = context.getBean(TacheService.class);

        try {
            // Create an employee
            Employe emp = new Employe("Martin", "Paul", "0987654321");
            employeService.create(emp);

            // Create a project
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dateDebut = sdf.parse("2023-01-01");
            Date dateFin = sdf.parse("2023-12-31");
            Projet projet = new Projet("Développement App", dateDebut, dateFin, emp);
            projetService.create(projet);

            // Create tasks with different prices
            Tache tache1 = new Tache("Analyse", sdf.parse("2023-02-01"), sdf.parse("2023-02-15"), 800.0, projet);
            Tache tache2 = new Tache("Conception", sdf.parse("2023-03-01"), sdf.parse("2023-03-15"), 1200.0, projet);
            Tache tache3 = new Tache("Développement", sdf.parse("2023-04-01"), sdf.parse("2023-04-30"), 2500.0, projet);
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);

            // Display tasks with price > 1000 DH
            System.out.println("Tâches avec prix > 1000 DH:");
            List<Tache> tachesPrixSup = tacheService.getTachesPrixSuperieur1000();
            for (Tache t : tachesPrixSup) {
                System.out.println(t.getNom() + " - Prix: " + t.getPrix() + " DH");
            }

            // Display tasks realized between dates (assuming some EmployeTache are created with real dates)
            Date debutRecherche = sdf.parse("2023-02-01");
            Date finRecherche = sdf.parse("2023-04-30");
            System.out.println("\nTâches réalisées entre " + debutRecherche + " et " + finRecherche + ":");
            List<Tache> tachesEntreDates = tacheService.getTachesRealiseesEntreDates(debutRecherche, finRecherche);
            for (Tache t : tachesEntreDates) {
                System.out.println(t.getNom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
