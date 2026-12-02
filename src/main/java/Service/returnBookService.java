package Service;

import Controller.Books.ReturnBooks.returnBooksPageController;

public interface returnBookService {

    public void getIssueBookDetailsByID(String issueBookID, returnBooksPageController pageController);
    public void returnBookSaved(String txtIssueID,String ReturnDate, String FineAmount);
}
