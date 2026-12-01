package Service;

import Repository.loginRepository;
import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class loginService {

    loginRepository loginRepository = new loginRepository();

    Connection connection = DBConnection.getInstance().getConnection();

    public boolean authentication(String username , String password) throws SQLException {
        Boolean logined = loginRepository.loginCredintialCheck(username, password);
        return logined;
    }

}
