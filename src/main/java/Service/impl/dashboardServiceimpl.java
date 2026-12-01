package Service.impl;

import Model.MemberDTO;
import Repository.dashboardRepository;
import Service.dashboardService;
import db.DBConnection;
import javafx.collections.ObservableList;

import java.sql.Connection;

public class dashboardServiceimpl implements dashboardService {

    dashboardRepository dashboardRepository = new dashboardRepository();

    Connection connection = DBConnection.getInstance().getConnection();

    public int bookCountChanges(){
        int bookCounts = dashboardRepository.changeDashboardBookCounts();
        return bookCounts;
    }

    public int memberCountChanges(){
        int memberCounts = dashboardRepository.changeDashboardMemberCounts();
        return memberCounts;
    }

    public int issueBookCountChanges(){
        int issueBookCount = dashboardRepository.changeDashboardissueBookCounts();
        return issueBookCount;
    }

    public void getMemberDetails(ObservableList<MemberDTO> memberList){
        dashboardRepository.loadMemberDetails(memberList);
    }
}
