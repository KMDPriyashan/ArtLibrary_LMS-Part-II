package Service;

import Model.Entity.MemberEntity;
import Model.MemberDTO;
import Repository.addMemberRepository;
import db.HibernateUtil;
import scene.SceneManager;

public class addMemberService {

    addMemberRepository addMemberRepository = new addMemberRepository();

//    Connection connection = DBConnection.getInstance().getConnection();

    public void memebrDetailsSaved(MemberDTO memberDTO){
        addMemberRepository.databaseSaveMemberDetails(memberDTO);
    }
}
