package Service.impl;

import Model.MemberDTO;
import Repository.addMemberRepository;
import Service.addMemberService;

public class addMemberServiceimpl implements addMemberService {

    addMemberRepository addMemberRepository = new addMemberRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void memebrDetailsSaved(MemberDTO memberDTO){
        addMemberRepository.databaseSaveMemberDetails(memberDTO);
    }
}
