package Service;

import Model.MemberDTO;
import Repository.dashboardRepository;
import javafx.collections.ObservableList;

public interface dashboardService {

    public int bookCountChanges();
    public int memberCountChanges();
    public int issueBookCountChanges();
    public void getMemberDetails(ObservableList<MemberDTO> memberList);
}
