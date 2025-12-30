package application;

import java.net.URL;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import dao.AdminDao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.Admin;
import navigation.PageNavigator;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button button_giris;

    @FXML
    private TextField textfield_email;

    @FXML
    private PasswordField textfielt_sifre;

    @FXML
    void button_giris_click(ActionEvent event) {
    String girilenMail=textfield_email.getText();
    String girilenSifre=textfielt_sifre.getText();
    //c r u d
    AdminDao adminDao= new AdminDao();
   Admin gyAdmin= adminDao.login(girilenMail, girilenSifre);
   if(gyAdmin!=null)
   {
	   JOptionPane.showMessageDialog(null, "giriş başarılı Hoşgeldin"+gyAdmin.getAdminAd());
	  

	   PageNavigator.navigate( "/application/AdminPanel.fxml",  666, 400     );
   }
   else {
	   JOptionPane.showMessageDialog(null, "başarız");
	   
   	}
    }

    @FXML
    void initialize() {
        assert button_giris != null : "fx:id=\"button_giris\" was not injected: check your FXML file 'Login.fxml'.";
        assert textfield_email != null : "fx:id=\"textfield_email\" was not injected: check your FXML file 'Login.fxml'.";
        assert textfielt_sifre != null : "fx:id=\"textfielt_sifre\" was not injected: check your FXML file 'Login.fxml'.";

    }

}
