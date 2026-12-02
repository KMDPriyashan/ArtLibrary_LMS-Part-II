package Service;

import Model.BookDTO;
import Model.Entity.BookEntity;
import Repository.addBookRepository;
import db.HibernateUtil;
import scene.SceneManager;

public class addBookService {

    addBookRepository repository = new addBookRepository();

    public void bookDetailSaved(BookDTO bookDTO){
        repository.databaseSaveBookDetails(bookDTO);
    }

//    Connection connection = DBConnection.getInstance().getConnection();


}
