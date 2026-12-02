package Service.impl;

import Controller.Books.ReturnBooks.returnBooksPageController;
import Repository.returnBookRepository;

public class returnBookServiceimpl {

    returnBookRepository returnBookRepository = new returnBookRepository();

    //get the values using By issueId
    public void getIssueBookDetailsByID(String issueBookID, returnBooksPageController pageController){
        returnBookRepository.loadIssueBookDetailsByID(issueBookID,pageController);
    }

    public void returnBookSaved(String txtIssueID,String ReturnDate, String FineAmount){
        returnBookRepository.databaseSaveReturnBooksDetails(txtIssueID,ReturnDate,FineAmount);
    }


}
