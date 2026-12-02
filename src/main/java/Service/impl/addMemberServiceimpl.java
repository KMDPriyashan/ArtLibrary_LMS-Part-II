package Service.impl;

import Model.MemberDTO;
import Repository.addMemberRepository;

public class addMemberServiceimpl {

    addMemberRepository addMemberRepository = new addMemberRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void memebrDetailsSaved(MemberDTO memberDTO){
        addMemberRepository.databaseSaveMemberDetails(memberDTO);
    }
}
