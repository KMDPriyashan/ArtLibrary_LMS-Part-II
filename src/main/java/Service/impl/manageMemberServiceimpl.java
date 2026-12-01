package Service.impl;

import Model.MemberDTO;
import Repository.manageMemberRepository;
import Service.manageMemberService;
import db.DBConnection;
import javafx.collections.ObservableList;

import java.sql.Connection;

public class manageMemberServiceimpl implements manageMemberService {

    manageMemberRepository memebrRepository = new manageMemberRepository();

    Connection connection = DBConnection.getInstance().getConnection();

    public void getMemberDetails(ObservableList<MemberDTO> memberList){
        memebrRepository.loadMemberDetails(memberList);
    }

}
