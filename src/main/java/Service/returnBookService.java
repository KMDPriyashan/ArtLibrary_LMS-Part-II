package Service;

import Controller.Books.ReturnBooks.returnBooksPageController;
import Repository.returnBookRepository;
import db.DBConnection;
import scene.SceneManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class returnBookService {

    returnBookRepository returnBookRepository = new returnBookRepository();

    //get the values using By issueId
    public void getIssueBookDetailsByID(String issueBookID, returnBooksPageController pageController){
        returnBookRepository.loadIssueBookDetailsByID(issueBookID,pageController);
    }

    public void returnBookSaved(String txtIssueID,String ReturnDate, String FineAmount){
        returnBookRepository.databaseSaveReturnBooksDetails(txtIssueID,ReturnDate,FineAmount);
    }


}
