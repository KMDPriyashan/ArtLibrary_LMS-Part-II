package Controller.Books;

import Model.BookDTO;
import Service.addBookService;
import Service.impl.addBookServiceimpl;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class addBookPageController {
    public TextField txtBookID;
    public TextField txtBookTitle;
    public TextField txtAuthorName;
    public TextField txtbookCategory;
    public TextField txtBookYear;
    public TextField txtBookQty;
    public Button btnClear;
    public Button btnaddBook;
    public Button btnbackHome;
    public Button btnAddBook;
    public Button btnAddmembers;
    public Button btnManageMember;
    public Button btnIssueBooks;
    public Button btnreturnBooks;
    public Button btnHistory;

    addBookService addBookService = new addBookServiceimpl();

    public void btnAddBookOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/addBook.fxml");
    }

    public void btnAddmemberOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/addMember.fxml");
    }

    public void btnManageMemberOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/manageMember.fxml");
    }

    public void btnIssueBooksOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/newIssueBook.fxml");
    }

    public void btnreturnBooksOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/returnBooks.fxml");
    }

    public void btnHistoryOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/historyPage.fxml");
    }

    public void btnbackHomeOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/dashboard.fxml");
    }

    public void btnAddBookFormClearOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/FailedNotification/AddBookFaildNotification.fxml");
    }

    public void btnPageAddBookOnAction(ActionEvent actionEvent) {

        int year = Integer.parseInt(txtBookYear.getText().trim());
        int qty = Integer.parseInt(txtBookQty.getText().trim());

        BookDTO book = new BookDTO(
                txtBookID.getText().trim(),
                txtBookTitle.getText().trim(),
                txtAuthorName.getText().trim(),
                txtBookYear.getText().trim(),
                year,
                qty
        );

        addBookService.bookDetailSaved(book);
    }
    public void btndashboardOnAction(ActionEvent actionEvent) {
        SceneManager.switchPage("/view/dashboard.fxml");
    }
}
