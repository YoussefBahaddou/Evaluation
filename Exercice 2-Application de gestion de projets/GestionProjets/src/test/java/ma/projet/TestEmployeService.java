package ma.projet;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployeService {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        EmployeService employeService = context.getBean(EmployeService.class);
        ProjetService projetService = context.getBean(ProjetService.class);
        TacheService tacheService = context.getBean(TacheService.class);
        EmployeTacheService employeTacheService = context.getBean(EmployeTacheService.class);

        try {
            // Create employees
            Employe emp1 = new Employe("Dupont", "Jean", "0123456789");
            Employe emp2 = new Employe("Martin", "Paul", "0987654321");
            employeService.create(emp1);
            employeService.create(emp2);

            // Create projects managed by emp1
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date dateDebut = sdf.parse("2023-01-01");
            Date dateFin = sdf.parse("2023-12-31");
            Projet projet1 = new Projet("Gestion de stock", dateDebut, dateFin, emp1);
            Projet projet2 = new Projet("Développement App", dateDebut, dateFin, emp1);
            projetService.create(projet1);
            projetService.create(projet2);

            // Create tasks
            Tache tache1 = new Tache("Analyse", sdf.parse("2023-02-01"), sdf.parse("2023-02-15"), 1500.0, projet1);
            Tache tache2 = new Tache("Conception", sdf.parse("2023-03-01"), sdf.parse("2023-03-15"), 2000.0, projet1);
            tacheService.create(tache1);
            tacheService.create(tache2);

            // Assign tasks to employees with real dates
            EmployeTache et1 = new EmployeTache(sdf.parse("2023-02-10"), sdf.parse("2023-02-20"), emp1, tache1);
            EmployeTache et2 = new EmployeTache(sdf.parse("2023-03-10"), sdf.parse("2023-03-15"), emp2, tache2);
            employeTacheService.create(et1);
            employeTacheService.create(et2);

            // Display tasks realized by emp1
            System.out.println("Tâches réalisées par " + emp1.getNom() + " " + emp1.getPrenom() + ":");
            List<Tache> tachesRealisees = employeService.getTachesRealiseesParEmploye(emp1);
            for (Tache t : tachesRealisees) {
                System.out.println(t.getNom());
            }

            // Display projects managed by emp1
            System.out.println("\nProjets gérés par " + emp1.getNom() + " " + emp1.getPrenom() + ":");
            List<Projet> projetsGeres = employeService.getProjetsGeresParEmploye(emp1);
            for (Projet p : projetsGeres) {
                System.out.println(p.getNom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
