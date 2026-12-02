package Repository;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class loginRepository {

    Connection connection = DBConnection.getInstance().getConnection();

    public Boolean loginCredintialCheck(String username , String password) throws SQLException {
        String sql = "SELECT * FROM users";

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()){
            String DBusername = resultSet.getNString("username");
            String DBpassword = resultSet.getNString("password");

            if (username.equals(DBusername) && password.equals(DBpassword)){
                return true;
            }
        }

        return false;

    }
}
