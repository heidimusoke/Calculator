/* Name: Heidi Ruth Musoke
   Project: A simple calculator application using java
   Class: Year 2
*/

//Import java packages
import java.util.*;
import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.scene.shape.*;
import javafx.scene.paint.*;
import javafx.event.ActionEvent;
import javafx.scene.input.*;
import java.text.DecimalFormat;


public class Calculator2 extends Application
{
   //instance variables
   //private ChoiceBox <String> mathOperator;
   private TextField result;
   private Button calculate;
   private Button numbers;
   private GridPane numberPad;
   private ArrayList<Button> keys;
   private ListView<String> historyList;
   private Label history;
   private Button one, two, three, four, five, six, seven, eight, nine, zero, plus, minus, div, mul, ce, backspace, dot,equals;
   private Boolean previouslyEquals = false; //flag variable to indicate whether the last button pressed was the equals sign
   private Boolean previouslyOperator = false; //flag variable to indicte whether th elast button pressed was an operator

   @Override
   public void start(Stage primaryStage)
     {
      createNumberGrid();
      
      VBox calculationPane = new VBox(resultPane(),numberPad);
      calculationPane.setFillWidth(true);
      
      VBox historyPane = new VBox(createHistoryPane());
      
      HBox mainPane= new HBox(10, calculationPane,historyPane);
      
      Scene scene = new Scene(mainPane,450,314);
      scene.getStylesheets().add("Calculator.css");
      
      primaryStage.setScene(scene);
      primaryStage.setTitle("Calculator");
      primaryStage.setMaxHeight(450);
      primaryStage.setMinHeight(280);
      primaryStage.setMaxWidth(600);
      primaryStage.setMinWidth(450);
      primaryStage.show();
      
      result.applyCss();
      result.requestLayout();
      result.requestFocus();
      
     
     }
 
    public static void main(String[]args)
    {
       launch(args);
    }
    
    //Paner to display previus calculations often referred to as the history pane
    private VBox createHistoryPane()
    {
      historyList = new ListView<>();
      historyList.setBackground(Background.EMPTY);
      historyList.getStyleClass().add("list-view");
      
      history = new Label("History");
      history.setId("history-label");
      VBox pane = new VBox(20, history, historyList);
      pane.setPadding(new Insets(10));
      pane.setPrefWidth(120);
      pane.setMinWidth(120); //Prevent it from collapsing      
      return pane;
    }
    
    //Pane to display the clicked characters and calculated answer
    private HBox resultPane()
    {
       result = new TextField("0");
       result.setPrefHeight(50);
       result.setAlignment(Pos.BASELINE_RIGHT);
       
       //Code to filter the text input to block all characters other than numbers
       result.setTextFormatter(new TextFormatter <> (change -> 
          {
             String newText = change.getControlNewText();
                if(newText.matches("[0-9+\\-*/.=]*"))
                {
                  return change;
                }
                return null;
          }));
                  
       
       HBox hbox = new HBox(10,result);
       hbox.setAlignment(Pos.BASELINE_RIGHT);
       
   
       
       return hbox;
    }
    
    //Grid pane to display the available characters to carry out calculations
    private void createNumberGrid()
    {
     keys = new ArrayList<>();
     
     one = new Button("1");
     two= new Button("2");
     three = new Button("3");
     four= new Button("4");
     five= new Button("5");
     six = new Button("6");
     seven= new Button("7");
     eight = new Button("8");
     nine = new Button("9");
     zero = new Button("0");
     plus = new Button("+");
     minus = new Button("-");
     div = new Button("/");
     mul = new Button("*");
     ce = new Button("CE");
     backspace = new Button("<-");
     dot = new Button(".");
     equals = new Button("=");

     keys.add(one);
     keys.add(two);
     keys.add(three);
     keys.add(four);
     keys.add(five);
     keys.add(backspace);
     keys.add(six);
     keys.add(seven);
     keys.add(eight);
     keys.add(nine);
     keys.add(zero);
     keys.add(ce);
     keys.add(div);
     keys.add(mul);
     keys.add(dot);
     keys.add(minus);
     keys.add(plus);
     keys.add(equals);
         
     int count = 0;
     numberPad = new GridPane();
     
     

    
     //Loop to set each key to a point in the grid
     for(int x = 1; x <4; x++)
     {
       for(int y = 1; y<7; y++)
       {
        
         numbers =(keys.get(count));
         numbers.setOnAction(e-> butonAction(e));
         numbers.setPrefHeight(100);
         //numbers.setMinHeight(100);
         //numbers.setMaxHeight(200);
         numbers.setPrefWidth(200);
         
       // numbers.setPadding(new Insets(25));
         numberPad.add(numbers,y,x);
     
         numberPad.setHgap(2); // horizontal space between columns
         numberPad.setVgap(2); // vertical space between rows    

         count++;  
       }
   
       
      }
      
    

     
     
    }
    
 
   
    //Method to deal with actions of buttons once clicked on grid pane
    private void butonAction(ActionEvent btn)
    {
       
       Object bttn = btn.getSource();
       String current;//variable to store current number in results
       
       if(result.getText().equals("0")|| result.getText().equals(""))
       current= "";
       
       else
       current = result.getText();
       
       if (bttn.equals(one))
       {
          result.setText(current + "1");
          previousEquals();
          previouslyOperator = false;
       }
       else if (bttn.equals(two))
       {
         result.setText(current + "2");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(three))
       {
         result.setText(current + "3");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(four))
       {
         result.setText(current + "4");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(five))
       {
         result.setText(current + "5");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(six))
       {
         result.setText(current + "6");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(seven))
       {
         result.setText(current + "7");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(eight))
       {
         result.setText(current + "8");
         previousEquals();
         previouslyOperator = false;
         
       }
        else if (bttn.equals(nine))
       {
         
         result.setText(current + "9");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(zero))
       {
        
         result.setText(current + "0");
         previousEquals();
         previouslyOperator = false;
       }
        else if (bttn.equals(plus))
       {
       if(!previouslyOperator)
        {
        if (current.equals("0") || current.equals(""))
           {
             result.setText("0+"); 
            } 
         else 
            {
                result.setText(current + "+");
           }
           previouslyOperator = true;
        }
          else
           {
              result.setText(changeOperand(current) + "+");
           }
       }
        else if (bttn.equals(minus))
       {
         if(!previouslyOperator)
        {
          if (current.equals("0") || current.equals(""))
           {
             result.setText("0-"); 
            } 
         else 
            {
                result.setText(current + "-");
           }
           }
             else
           {
              result.setText(changeOperand(current) + "-");
           }
         
         
          previouslyOperator = true;
        }   
        else if (bttn.equals(div))
       {
         if(!previouslyOperator)
        {
          if (current.equals("0") || current.equals(""))
           {
             result.setText("0/"); 
            } 
         else 
            {
                result.setText(current + "/");
           }
           }
             else
           {
              result.setText(changeOperand(current) + "/");
           }
           previouslyOperator = true;
        
       }
        else if (bttn.equals(mul))
       {
        if(!previouslyOperator)
        {
          if (current.equals("0") || current.equals(""))
           {
             result.setText("0*"); 
            } 
         else 
            {
                result.setText(current + "*");
           }
         }
            
             else
           {
              result.setText(changeOperand(current) + "*");
           }
           previouslyOperator = true;
          
       }
        else if (bttn.equals(ce))
       {
         result.setText("0");
       }
         else if (bttn.equals(backspace))
       {
         StringBuilder sb = new StringBuilder(current);
         sb.deleteCharAt(sb.length()-1);
         String trimmed = sb.toString();;
         current = trimmed;
         result.setText(current);
       }
         else if (bttn.equals(dot))
       {
        if(!previouslyOperator)
        {
         if (current.equals("0") || current.equals(""))
           {
             result.setText(".0"); 
            } 
            else
            result.setText(current + ".");
             previouslyOperator = true;
           }
         
         }

        else if (bttn.equals(equals))
       {
           previouslyEquals = true;
           calculation(result.getText());
           historyList.getItems().add("" + result.getText());
           
       } 
       
    }
    
   //Helper method to clear results if the equals sign was previously pressed
   private void previousEquals()
   {
      if(previouslyEquals)
      {
         
         result.setText("");
         previouslyEquals = false;
      }
   }
   
   //Helper method to change the operator
   private String changeOperand(String s)
   {
      StringBuilder sb = new StringBuilder(s);
         sb.deleteCharAt(sb.length()-1);
         String trimmed = sb.toString();;
         return trimmed;
   }
    
    //Method to deal with the mathematical calculations
    private void calculation(String s)
    {
       
       double answer ;
       DecimalFormat df = new DecimalFormat("#.###");//Used to format the answer to a 3dp double value
       int signPos;
       String num1 = "";
       String num2 = "";
       Double number1, number2;
       
       if(s.contains("/"))
       {
         try
         {
          signPos = s.indexOf("/");
          num1 = s.substring(0, signPos);
          number1 = Double.parseDouble(num1);
          
                  
           num2 = s.substring(signPos+1);
           number2 = Double.parseDouble(num2);
           
           if (number2 == 0)
           {
              answer = 0;
              result.setText("Can't divide by zero");
              
           }
           else
           {
            answer = number1/ number2;
             result.setText("" + df.format(answer));  
           } 
            }
           catch(ArithmeticException e)
           {
              result.setText("Can't divide by zero");
           } 
           
         
          
          
       }
       else if(s.contains("+"))
       {
          signPos = s.indexOf("+");
          num1 = s.substring(0, signPos);
          num2 = s.substring(signPos+1);
          
          number1 = Double.parseDouble(num1);
          number2 = Double.parseDouble(num2);
          
          answer = number1+number2;
          result.setText("" + answer);
          
       }
       
       else if (s.contains("-"))
       {
          signPos = s.indexOf("-");
          num1 = s.substring(0,signPos);
          num2 = s.substring(signPos+1);
          
          number1 = Double.parseDouble(num1);
          number2 = Double.parseDouble(num2);
          
          answer = number1 - number2;
          result.setText("" + answer);
          
       }
       
       else 
       
       if (s.contains("*"))
       {
          signPos = s.indexOf("*");
          num1 = s.substring(0,signPos);
          num2 = s.substring(signPos+1);
          
          number1 = Double.parseDouble(num1);
          number2 = Double.parseDouble(num2);
          
          answer = number1*number2;
          result.setText("" + answer);
         
       }
         
       
    }
    
  }