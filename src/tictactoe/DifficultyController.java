/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tictactoe;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author FAISAL IQBAL
 */
public class DifficultyController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    public void Round1(MouseEvent event) throws Exception
    {
        Parent root = FXMLLoader.load(getClass().getResource("EasyLevel.fxml"));
        Stage stage = (Stage)((Node)(event.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();   
    }
    
    public void Round2(MouseEvent event) throws Exception
    {
        Parent root = FXMLLoader.load(getClass().getResource("MediumLevel.fxml"));
        Stage stage = (Stage)((Node)(event.getSource())).getScene().getWindow();
        Scene scene = new Scene (root);
        stage.setScene(scene);
        stage.show();
    }
    
    public void Round3(MouseEvent event) throws Exception
    {
        Parent root = FXMLLoader.load(getClass().getResource("HardLevel.fxml"));
        Stage stage =(Stage)((Node)(event.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }    
    
    public void Return(MouseEvent event) throws Exception
    {
        Parent root = FXMLLoader.load(getClass().getResource("TicTacToe.fxml"));
        Stage stage =(Stage)((Node)(event.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}