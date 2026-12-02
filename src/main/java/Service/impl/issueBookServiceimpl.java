package Service.impl;

import Model.issueBookDTO;
import Repository.issueBookRepository;

public class issueBookServiceimpl {

    issueBookRepository issueBookRepository = new issueBookRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void issueBookSaved(issueBookDTO issuebook){
        issueBookRepository.databaseSaveIssueBookDetails(issuebook);
    }
}
