package Service;

import Model.MemberDTO;
import javafx.collections.ObservableList;

public interface manageMemberService {

    public void getMemberDetails(ObservableList<MemberDTO> memberList);
}
