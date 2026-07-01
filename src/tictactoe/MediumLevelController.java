package tictactoe;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author FAISAL IQBAL
 */
public class MediumLevelController implements Initializable {

    @FXML
    private Button first;
    @FXML
    private Button second;
    @FXML
    private Button third;
    @FXML
    private Button four;
    @FXML
    private Button five;
    @FXML
    private Button six;
    @FXML
    private Button seven;
    @FXML
    private Button eight;
    @FXML
    private Button nine;
    @FXML
    private Button ten;
    @FXML
    private Button eleven;
    @FXML
    private Button twelve;
    @FXML
    private Button thirteen;
    @FXML
    private Button fourteen;
    @FXML
    private Button fifteen;
    @FXML
    private Button sixteen;
    
    private int firstPlayer = 0;
    FontAwesomeIcon icon;
    private boolean Case1 = false;
    private boolean Case2 = false;
    private boolean Case3 = false;
    private boolean Case4 = false;
    private boolean Case5 = false;
    private boolean Case6 = false;
    private boolean Case7 = false;
    private boolean Case8 = false;
    private boolean Case9 = false;
    private boolean Case10 = false;
    private boolean GameOver = false;
    private boolean winner1 = false;
    private boolean winner2 = false;

    int[][] board = new int[4][4];
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) 
    {   
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 4; j++)
            {
                board[i][j] = 0;
            }
        }
    }
    public boolean PlayerOne()
    {
        
        if (firstPlayer % 2 == 0)
        {
            firstPlayer = 1;
            return true;
        }
            
        else
        {
            firstPlayer = 0;
            return false;
        }       
    }
    
    public void SetUpButton(MouseEvent event)
    {
        if (GameOver)
            return;
        
        if (event.getSource() == first)
        {
            if (first.getGraphic() == null)
            {
                if (PlayerOne())
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    first.setGraphic(icon);
                    board[0][0] = 1;
                }
                else
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    first.setGraphic(icon);
                    board[0][0] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == second)
        {
            if (second.getGraphic() == null)
            {
                if (PlayerOne())
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    second.setGraphic(icon);
                    board[0][1] = 1;
                }
                else
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    second.setGraphic(icon);
                    board[0][1] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == third) 
        {
            if (third.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    third.setGraphic(icon);
                    board[0][2] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    third.setGraphic(icon);
                    board[0][2] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == four) 
        {
            if (four.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    four.setGraphic(icon);
                    board[0][3] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    four.setGraphic(icon);
                    board[0][3] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == five) 
        {
            if (five.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    five.setGraphic(icon);
                    board[1][0] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    five.setGraphic(icon);
                    board[1][0] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == six) 
        {
            if (six.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    six.setGraphic(icon);
                    board[1][1] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    six.setGraphic(icon);
                    board[1][1] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == seven) 
        {
            if (seven.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    seven.setGraphic(icon);
                    board[1][2] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    seven.setGraphic(icon);
                    board[1][2] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        } 
        else if (event.getSource() == eight) 
        {
            if (eight.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    eight.setGraphic(icon);
                    board[1][3] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    eight.setGraphic(icon);
                    board[1][3] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == nine) 
        {
            if (nine.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    nine.setGraphic(icon);
                    board[2][0] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    nine.setGraphic(icon);
                    board[2][0] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == ten) 
        {
            if (ten.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    ten.setGraphic(icon);
                    board[2][1] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    ten.setGraphic(icon);
                    board[2][1] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == eleven) 
        {
            if (eleven.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    eleven.setGraphic(icon);
                    board[2][2] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    eleven.setGraphic(icon);
                    board[2][2] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == twelve) 
        {
            if (twelve.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    twelve.setGraphic(icon);
                    board[2][3] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    twelve.setGraphic(icon);
                    board[2][3] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == thirteen) 
        {
            if (thirteen.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    thirteen.setGraphic(icon);
                    board[3][0] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    thirteen.setGraphic(icon);
                    board[3][0] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == fourteen) 
        {
            if (fourteen.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    fourteen.setGraphic(icon);
                    board[3][1] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    fourteen.setGraphic(icon);
                    board[3][1] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == fifteen) 
        {
            if (fifteen.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    fifteen.setGraphic(icon);
                    board[3][2] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    fifteen.setGraphic(icon);
                    board[3][2] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
        else if (event.getSource() == sixteen) 
        {
            if (sixteen.getGraphic() == null) 
            {
                if (PlayerOne()) 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    sixteen.setGraphic(icon);
                    board[3][3] = 1;
                } 
                else 
                {
                    icon = new FontAwesomeIcon();
                    icon.setFill(Color.WHITE);
                    icon.setSize("3em");
                    icon.setText("");
                    sixteen.setGraphic(icon);
                    board[3][3] = 2;
                }
                if (isGameOver()) 
                {
                    GameOver = true;
                    FinalDisplay();
                }
            }
        }
    }
    
    public boolean isGameOver()
    {
        if (board[0][0] == 1 && board[0][1] == 1 && board[0][2] == 1 && board[0][3] == 1)
        {
            winner1 = true;
            Case1 = true;
            FinalDisplay();
            return true;
        }   else if (board[1][0] == 1 && board[1][1] == 1 && board[1][2] == 1 && board[1][3] == 1)
        {
            winner1 = true;
            Case2 = true;
            FinalDisplay();
            return true;
        }   else if (board[2][0] == 1 && board[2][1] == 1 && board[2][2] == 1 && board[2][3] == 1)
        {
            winner1 = true;
            Case3 = true;
            FinalDisplay();
            return true;
        }   else if (board[3][0] == 1 && board[3][1] == 1 && board[3][2] == 1 && board[3][3] == 1)
        {
            winner1 = true;
            Case4 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][0] == 1 && board[1][0] == 1 && board[2][0] == 1 && board[3][0] == 1)
        {
            winner1 = true;
            Case5 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][1] == 1 && board[1][1] == 1 && board[2][1] == 1 && board[3][1] == 1)
        {
            winner1 = true;
            Case6 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][2] == 1 && board[1][2] == 1 && board[2][2] == 1 && board[3][2] == 1)
        {
            winner1 = true;
            Case7 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][3] == 1 && board[1][3] == 1 && board[2][3] == 1 && board[3][3] == 1)
        {
            winner1 = true;
            Case8 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][0] == 1 && board[1][1] == 1 && board[2][2] == 1 && board[3][3] == 1)
        {
            winner1 = true;
            Case9 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][3] == 1 && board[1][2] == 1 && board[2][1] == 1 && board[3][0] == 1)
        {
            winner1 = true;
            Case10 = true;
            FinalDisplay();
            return true;
        }
        
        if (board[0][0] == 2 && board[0][1] == 2 && board[0][2] == 2 && board[0][3] == 2)
        {
            winner2 = true;
            Case1 = true;
            FinalDisplay();
            return true;
        }   else if (board[1][0] == 2 && board[1][1] == 2 && board[1][2] == 2 && board[1][3] == 2)
        {
            winner2 = true;
            Case2 = true;
            FinalDisplay();
            return true;
        }   else if (board[2][0] == 2 && board[2][1] == 2 && board[2][2] == 2 && board[2][3] == 2)
        {
            winner2 = true;
            Case3 = true;
            FinalDisplay();
            return true;
        }   else if (board[3][0] == 2 && board[3][1] == 2 && board[3][2] == 2 && board[3][3] == 2)
        {
            winner2 = true;
            Case4 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][0] == 2 && board[1][0] == 2 && board[2][0] == 2 && board[3][0] == 2)
        {
            winner2 = true;
            Case5 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][1] == 2 && board[1][1] == 2 && board[2][1] == 2 && board[3][1] == 2)
        {
            winner2 = true;
            Case6 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][2] == 2 && board[1][2] == 2 && board[2][2] == 2 && board[3][2] == 2)
        {
            winner2 = true;
            Case7 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][3] == 2 && board[1][3] == 2 && board[2][3] == 2 && board[3][3] == 2)
        {
            winner2 = true;
            Case8 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][0] == 2 && board[1][1] == 2 && board[2][2] == 2 && board[3][3] == 2)
        {
            winner2 = true;
            Case9 = true;
            FinalDisplay();
            return true;
        }   else if (board[0][3] == 2 && board[1][2] == 2 && board[2][1] == 2 && board[3][0] ==2)
        {
            winner2 = true;
            Case10 = true;
            FinalDisplay();
            return true;
        }
        
        return false;
    }
    
    public void FinalDisplay()
    {
        if (Case1)
        {
            first.setStyle("-fx-background-color: #5edb67;");
            second.setStyle("-fx-background-color: #5edb67;");
            third.setStyle("-fx-background-color: #5edb67;");
            four.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case2)
        {
            five.setStyle("-fx-background-color: #5edb67;");
            six.setStyle("-fx-background-color: #5edb67;");
            seven.setStyle("-fx-background-color: #5edb67;");
            eight.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case3)
        {
            nine.setStyle("-fx-background-color: #5edb67;");
            ten.setStyle("-fx-background-color: #5edb67;");
            eleven.setStyle("-fx-background-color: #5edb67;");
            twelve.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case4)
        {
            thirteen.setStyle("-fx-background-color: #5edb67;");
            fourteen.setStyle("-fx-background-color: #5edb67;");
            fifteen.setStyle("-fx-background-color: #5edb67;");
            sixteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case5)
        {
            first.setStyle("-fx-background-color: #5edb67;");
            five.setStyle("-fx-background-color: #5edb67;");
            nine.setStyle("-fx-background-color: #5edb67;");
            thirteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case6)
        {
            second.setStyle("-fx-background-color: #5edb67;");
            six.setStyle("-fx-background-color: #5edb67;");
            ten.setStyle("-fx-background-color: #5edb67;");
            fourteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case7)
        {
            third.setStyle("-fx-background-color: #5edb67;");
            seven.setStyle("-fx-background-color: #5edb67;");
            eleven.setStyle("-fx-background-color: #5edb67;");
            fifteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case8)
        {
            four.setStyle("-fx-background-color: #5edb67;");
            eight.setStyle("-fx-background-color: #5edb67;");
            twelve.setStyle("-fx-background-color: #5edb67;");
            sixteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case9)
        {
            first.setStyle("-fx-background-color: #5edb67;");
            six.setStyle("-fx-background-color: #5edb67;");
            eleven.setStyle("-fx-background-color: #5edb67;");
            sixteen.setStyle("-fx-background-color: #5edb67;");
        }
        else if (Case10)
        {
            four.setStyle("-fx-background-color: #5edb67;");
            seven.setStyle("-fx-background-color: #5edb67;");
            ten.setStyle("-fx-background-color: #5edb67;");
            thirteen.setStyle("-fx-background-color: #5edb67;");
        }
    }

    @FXML
    private void Return(MouseEvent event) throws IOException 
    {
        Parent root = FXMLLoader.load(getClass().getResource("Difficulty.fxml"));
        Stage stage =(Stage)((Node)(event.getSource())).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void Restart(MouseEvent event) 
    {
        first.setGraphic(null);
        first.setStyle("-fx-background-color: #002C54;");
        second.setGraphic(null);
        second.setStyle("-fx-background-color: #002C54;");
        third.setGraphic(null);
        third.setStyle("-fx-background-color: #002C54;");
        four.setGraphic(null);
        four.setStyle("-fx-background-color: #002C54;");
        five.setGraphic(null);
        five.setStyle("-fx-background-color: #002C54;");
        six.setGraphic(null);
        six.setStyle("-fx-background-color: #002C54;");
        seven.setGraphic(null);
        seven.setStyle("-fx-background-color: #002C54;");
        eight.setGraphic(null);
        eight.setStyle("-fx-background-color: #002C54;");
        nine.setGraphic(null);
        nine.setStyle("-fx-background-color: #002C54;");
        ten.setGraphic(null);
        ten.setStyle("-fx-background-color: #002C54;");
        eleven.setGraphic(null);
        eleven.setStyle("-fx-background-color: #002C54;");
        twelve.setGraphic(null);
        twelve.setStyle("-fx-background-color: #002C54;");
        thirteen.setGraphic(null);
        thirteen.setStyle("-fx-background-color: #002C54;");
        fourteen.setGraphic(null);
        fourteen.setStyle("-fx-background-color: #002C54;");
        fifteen.setGraphic(null);
        fifteen.setStyle("-fx-background-color: #002C54;");
        sixteen.setGraphic(null);
        sixteen.setStyle("-fx-background-color: #002C54;");
        
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 4; j++)
            {
                board[i][j] = 0;
            }
        }
        
        GameOver = false;
        Case1 = false;
        Case2 = false;
        Case3 = false;
        Case4 = false;
        Case5 = false;
        Case6 = false;
        Case7 = false;
        Case8 = false;
        Case9 = false;
        Case10 = false;
        firstPlayer = 0;
    }
    
    public void nextLevel(MouseEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("HardLevel.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
    public void PreviousLevel(MouseEvent event) throws IOException
    {
        Parent root = FXMLLoader.load(getClass().getResource("EasyLevel.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    
}