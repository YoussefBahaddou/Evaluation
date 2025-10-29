package ma.projet;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ParseException
    {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        FemmeService fs = new FemmeService();
        HommeService hs = new HommeService();
        MariageService ms = new MariageService();

        // Créer 10 femmes
        Femme f1 = new Femme("ALAMI", "KARIMA", "0612345678", "Adresse1", sdf.parse("01/01/1980"));
        Femme f2 = new Femme("RAMI", "SALIMA", "0612345679", "Adresse2", sdf.parse("02/02/1981"));
        Femme f3 = new Femme("ALI", "AMAL", "0612345680", "Adresse3", sdf.parse("03/03/1982"));
        Femme f4 = new Femme("ALAOUI", "WAFA", "0612345681", "Adresse4", sdf.parse("04/04/1983"));
        Femme f5 = new Femme("BENALI", "FATIMA", "0612345682", "Adresse5", sdf.parse("05/05/1984"));
        Femme f6 = new Femme("TAMRI", "ZINEB", "0612345683", "Adresse6", sdf.parse("06/06/1985"));
        Femme f7 = new Femme("ELHAJJ", "NADIA", "0612345684", "Adresse7", sdf.parse("07/07/1986"));
        Femme f8 = new Femme("BOUKHARI", "SAMIRA", "0612345685", "Adresse8", sdf.parse("08/08/1987"));
        Femme f9 = new Femme("MOHAMMED", "LAYLA", "0612345686", "Adresse9", sdf.parse("09/09/1988"));
        Femme f10 = new Femme("AHMED", "HANANE", "0612345687", "Adresse10", sdf.parse("10/10/1989"));

        fs.create(f1);
        fs.create(f2);
        fs.create(f3);
        fs.create(f4);
        fs.create(f5);
        fs.create(f6);
        fs.create(f7);
        fs.create(f8);
        fs.create(f9);
        fs.create(f10);

        // Créer 5 hommes
        Homme h1 = new Homme("SAFI", "SAID", "0612345690", "AdresseH1", sdf.parse("01/01/1975"));
        Homme h2 = new Homme("BENSAID", "OMAR", "0612345691", "AdresseH2", sdf.parse("02/02/1976"));
        Homme h3 = new Homme("ELMOURABIT", "YOUSSEF", "0612345692", "AdresseH3", sdf.parse("03/03/1977"));
        Homme h4 = new Homme("TANGI", "MOHAMED", "0612345693", "AdresseH4", sdf.parse("04/04/1978"));
        Homme h5 = new Homme("ELFAKIR", "AHMED", "0612345694", "AdresseH5", sdf.parse("05/05/1979"));

        hs.create(h1);
        hs.create(h2);
        hs.create(h3);
        hs.create(h4);
        hs.create(h5);

        // Créer mariages
        Mariage m1 = new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f1);
        Mariage m2 = new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f2);
        Mariage m3 = new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f3);
        Mariage m4 = new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f4);

        ms.create(m1);
        ms.create(m2);
        ms.create(m3);
        ms.create(m4);

        // Afficher la liste des femmes
        System.out.println("Liste des femmes :");
        List<Femme> femmes = fs.findAll();
        for (Femme f : femmes) {
            System.out.println(f.getNom() + " " + f.getPrenom());
        }

        // Afficher la femme la plus âgée
        Femme plusAgee = femmes.stream().max((f1_, f2_) -> f1_.getDateNaissance().compareTo(f2_.getDateNaissance())).orElse(null);
        if (plusAgee != null) {
            System.out.println("Femme la plus âgée : " + plusAgee.getNom() + " " + plusAgee.getPrenom());
        }

        // Afficher les épouses d’un homme donné
        System.out.println("Épouses de " + h1.getNom() + " " + h1.getPrenom() + " :");
        List<Femme> epouses = hs.getEpousesEntreDeuxDates(h1, sdf.parse("01/01/1980"), sdf.parse("31/12/2005"));
        for (Femme f : epouses) {
            System.out.println(f.getNom() + " " + f.getPrenom());
        }

        // Afficher le nombre d’enfants d’une femme entre deux dates
        int nbrEnfants = fs.getNombreEnfantsEntreDeuxDates(f2, sdf.parse("01/01/1980"), sdf.parse("31/12/2005"));
        System.out.println("Nombre d'enfants de " + f2.getNom() + " " + f2.getPrenom() + " : " + nbrEnfants);

        // Afficher les femmes mariées deux fois ou plus
        System.out.println("Femmes mariées au moins deux fois :");
        List<Femme> femmesMarieesDeuxFois = fs.getFemmesMarieesAuMoinsDeuxFois();
        for (Femme f : femmesMarieesDeuxFois) {
            System.out.println(f.getNom() + " " + f.getPrenom());
        }

        // Afficher les hommes mariés à quatre femmes entre deux dates
        long nbrHommes = fs.getNombreHommesMariesAQuatreFemmesEntreDeuxDates(sdf.parse("01/01/1980"), sdf.parse("31/12/2005"));
        System.out.println("Nombre d'hommes mariés à quatre femmes : " + nbrHommes);

        // Afficher les mariages d’un homme avec tous les détails
        fs.afficherMariagesDunHomme(h1);
    }
}
