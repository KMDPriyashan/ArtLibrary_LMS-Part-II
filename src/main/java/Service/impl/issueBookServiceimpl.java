package Service.impl;

import Model.issueBookDTO;
import Repository.issueBookRepository;
import Service.issueBookService;

public class issueBookServiceimpl implements issueBookService {

    issueBookRepository issueBookRepository = new issueBookRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void issueBookSaved(issueBookDTO issuebook){
        issueBookRepository.databaseSaveIssueBookDetails(issuebook);
    }
}
