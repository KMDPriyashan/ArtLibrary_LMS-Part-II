package Controller.Login;

import Service.loginService;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import scene.SceneManager;

import java.sql.SQLException;

public class loginPageController {

    loginService loginController = new loginService();

    public Button btnreset;
    public Button btnlogin;
    public TextField txtusername;
    public TextField txtpassword;

    public void btnResetOnAction(ActionEvent actionEvent) {

    }

    public void btnLoginOnAction(ActionEvent actionEvent) throws SQLException {
        if (loginController.loginCredintialCheck(txtusername.getText(),txtpassword.getText())){
            SceneManager.switchPage("/view/dashboard.fxml");
        }else {
            SceneManager.switchPage("/view/FailedNotification/loginFailedNotification.fxml");
        }

    }


}
