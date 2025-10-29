package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.dao.GenericDaoImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CategorieService extends GenericDaoImpl<Categorie> {
    // You can add custom methods specific to Categorie here
}
