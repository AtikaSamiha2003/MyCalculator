package com.mycompany.mycalculator;

import java.io.IOException;
import javafx.fxml.FXML;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class PrimaryController {

    @FXML
    private TextField textDisplay;
    private int DecimalClick=0;
    private String GeneralOperationObject;
    private double secondDouble;
    private double firstDouble;
    @FXML
    void handlerDecimalAction(ActionEvent event) {
 if(DecimalClick==0){
           String decimalObject=((Button)event.getSource()).getText();
       String oldText = textDisplay.getText();
       String newText=oldText+decimalObject;
       textDisplay.setText(newText);
       DecimalClick=1;
      }
    }

    @FXML
    void handlerDigitAction(ActionEvent event) {
       String digitObject=((Button)event.getSource()).getText();
       String oldText = textDisplay.getText();
       String newText=oldText+digitObject;
       textDisplay.setText(newText);
       
    }

    @FXML
    void handlerEqualAction(ActionEvent event) {
     double result = 0;
     String secondText=textDisplay.getText();
     secondDouble=Double.parseDouble(secondText);
        
     switch(GeneralOperationObject){
         case "+":
             result=firstDouble+secondDouble;
             break;
           case "-":
             result=firstDouble-secondDouble;
             break;
              case "*":
             result=firstDouble*secondDouble;
             break;
              case "/":
             result=firstDouble/secondDouble;
             break;
             case "%":
             result=firstDouble%secondDouble;
             break;
              default:
     }
   
     String format=String.format("%.1f",result);
     textDisplay.setText(format);
    }

    @FXML
    void handlerGeneralAction(ActionEvent event) {
GeneralOperationObject=((Button)event.getSource()).getText();
switch(GeneralOperationObject){
    case "AC":
        textDisplay.setText("");
        DecimalClick=0;
        break;
    case "+/-":
        double plusminus=Double.parseDouble(String.valueOf(textDisplay.getText()));
        plusminus=plusminus*(-1);
        textDisplay.setText(String.valueOf(plusminus));
        break;
    case "+":
    case "-":
    case "*":
    case "/":
    case "%":
        String currentText=textDisplay.getText();
        firstDouble=Double.parseDouble(currentText);
        textDisplay.setText("");
         DecimalClick=0;
         break;
    default:
        break;
        
}
    }
}