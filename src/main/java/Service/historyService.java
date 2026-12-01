package Service;

import Model.issueBookDTO;
import javafx.collections.ObservableList;

public interface historyService {
    public void getIssueBookDetails(ObservableList<issueBookDTO> issueBooks);
}
