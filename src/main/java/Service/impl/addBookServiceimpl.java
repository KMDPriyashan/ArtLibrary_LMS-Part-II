package Service.impl;

import Model.BookDTO;
import Repository.addBookRepository;
import Service.addBookService;

public class addBookServiceimpl implements addBookService {

    addBookRepository repository = new addBookRepository();

    public void bookDetailSaved(BookDTO bookDTO){
        repository.databaseSaveBookDetails(bookDTO);
    }

//    Connection connection = DBConnection.getInstance().getConnection();


}
