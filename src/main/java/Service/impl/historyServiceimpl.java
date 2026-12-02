package Service.impl;

import Model.issueBookDTO;
import Repository.historyRepository;
import db.DBConnection;
import javafx.collections.ObservableList;

import java.sql.Connection;


public class historyServiceimpl {

    historyRepository historyRepository = new historyRepository();

    Connection connection = DBConnection.getInstance().getConnection();

    public void getIssueBookDetails(ObservableList<issueBookDTO> issueBooks){
        historyRepository.loadIssueBookDetails(issueBooks);

    }

}
