package Service;

import Model.Entity.issuBookEntity;
import Model.issueBookDTO;
import Repository.issueBookRepository;
import db.HibernateUtil;
import scene.SceneManager;

public class issueBookService {

    issueBookRepository issueBookRepository = new issueBookRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void issueBookSaved(issueBookDTO issuebook){
        issueBookRepository.databaseSaveIssueBookDetails(issuebook);
    }
}
