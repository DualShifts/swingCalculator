
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class calculator{

    public static class calculatorCon implements ActionListener{

        //Creates frame variable
        JFrame frame;

        //Creates textfield variable
        JTextField textfield;

        //Creates 2 arrays for the different types of buttons we will be using. The arrays will help us assign modifications effeiciently to these buttons in for loops. 
        JButton[] numberButtons = new JButton[10];
        JButton[] functionButtons = new JButton[9];

        //creates the button variables that we will use
        JButton add, sub, mult, div;
        JButton decimal, equal, del, clear, negative;

        //creates the panel variables that we will use
        JPanel numberPanel;
        JPanel numberPanelPadding;
        JPanel operatorPanelPadding;
        JPanel operatorPanel; 
        JPanel displayPanel;
        JPanel textfieldPadding;

        //creates the font that we can later reference
        Font font = new Font("Arial", Font.PLAIN, 13);

        //creates number and opertor variables that we will later use
        double num1 = 0,num2 =0, result =0;
        char operator;

        //this is the main constructor for the calculator. All modifications of its behavior and looks will be done here
        calculatorCon(){

            //Initializes the frame variable and edits the frame characteristics
            frame = new JFrame();
            frame.setSize(400,400);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setTitle("Calculator");
            frame.setLayout(new BorderLayout());

            //Intializes the textfield variable and sets its characteristics. This will display the input integers and results
            textfield = new JTextField();
            textfield.setPreferredSize(new Dimension(300,90));
            textfield.setText("0");
            textfield.setFont(font);
            textfield.setEditable(false);
            textfield.setFocusable(false);
            textfield.setHorizontalAlignment(JTextField.RIGHT);

            //intializes the different function buttons we will use
            add = new JButton("+");
            sub = new JButton("-");
            mult = new JButton ("*");
            div = new JButton ("/");
            decimal = new JButton (".");
            equal = new JButton ("=");
            del = new JButton ("del");
            clear = new JButton ("C");
            negative = new JButton("(-)");
            
            //sets the functionButtons array with values for each element
            functionButtons[0]= add;
            functionButtons[1] = sub;
            functionButtons[2] = mult;
            functionButtons[3] = div;
            functionButtons[4] = decimal;
            functionButtons[5] = equal;
            functionButtons[6] = del;
            functionButtons[7] = clear;
            functionButtons[8] = negative;
            
            //for loops that applies properties to the functionButtons. We use a for loop since it's much more efficient than manually applying it to each button
            for (int i = 0; i<9; i++){
                functionButtons[i].addActionListener(this);
                functionButtons[i].setFont(font);
                functionButtons[i].setFocusable(false);
            }

            //for loops that applies properties to the numberButtons. We use a for loop since it's much more efficient than manually applying it to each button
            for (int i =0;i<10;i++){
                numberButtons[i] = new JButton(String.valueOf(i));//converts integer into a String value
                numberButtons[i].addActionListener(this);
                numberButtons[i].setFont(font);
                numberButtons[i].setFocusable(false);
            }

            //The following create panels for buttons and textfield to be placed in. 
            numberPanel = new JPanel();
            numberPanel.setPreferredSize(new Dimension(200,245));
            numberPanel.setLayout(new GridLayout(5,3,5,5));
            numberPanel.setVisible(true);
            numberPanel.setBorder(BorderFactory.createEmptyBorder(2,10,10,10));

            //The purpose of the padding panels is to manipulate the positioning of buttons and textfield relative to the frame
            numberPanelPadding = new JPanel();
            numberPanelPadding.setPreferredSize(new Dimension(250,240));
            numberPanelPadding.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
    
            operatorPanel = new JPanel();
            operatorPanel.setPreferredSize(new Dimension(75,270));
            operatorPanel.setLayout(new GridLayout(7,1,5,8));
            operatorPanel.setVisible(true);
            operatorPanel.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));

            operatorPanelPadding = new JPanel();
            operatorPanelPadding.setPreferredSize(new Dimension(155,270));
            operatorPanelPadding.setBorder(BorderFactory.createEmptyBorder(0,0,0,5));
           
            textfieldPadding = new JPanel();
            textfieldPadding.setPreferredSize(new Dimension(300,100));
        

            //adds numberButtons to the numberPanel
            numberPanel.add(numberButtons[0]);
            numberPanel.add(numberButtons[1]);
            numberPanel.add(numberButtons[2]);
            numberPanel.add(numberButtons[3]);
            numberPanel.add(numberButtons[4]);
            numberPanel.add(numberButtons[5]);
            numberPanel.add(numberButtons[6]);
            numberPanel.add(numberButtons[7]);
            numberPanel.add(numberButtons[8]);
            numberPanel.add(numberButtons[9]);
            numberPanel.add(functionButtons[8]);
            numberPanel.add(functionButtons[6]);
            numberPanel.add(functionButtons[7]);
            
            //adds function buttons to the operatorPanel
            operatorPanel.add(functionButtons[0]);
            operatorPanel.add(functionButtons[1]);
            operatorPanel.add(functionButtons[2]);
            operatorPanel.add(functionButtons[3]);
            operatorPanel.add(functionButtons[4]);
            operatorPanel.add(functionButtons[5]);
           
            //adds paddingpanels to the frame and panels to the paddingpanels
            textfieldPadding.add(textfield, BorderLayout.EAST);
            numberPanelPadding.add(numberPanel);
            frame.add(numberPanelPadding, BorderLayout.WEST);
            operatorPanelPadding.add(operatorPanel);
            frame.add(operatorPanelPadding, BorderLayout.EAST);
            frame.add(textfieldPadding, BorderLayout.NORTH);

            frame.setVisible(true);
            frame.pack();
            
        }

        //this is responisble for the calculators operations
        @Override
        public void actionPerformed(ActionEvent e){
            //checks if button pressed is 0-9
            for (int i = 0;i<10;i++){
                if(e.getSource()==numberButtons[i] && textfield.getText().equals("0")){ // if numButton is pressed an it is not 0 
                    textfield.setText(String.valueOf(i)); // if numButton is pressed, display it. 
                }
                else if (e.getSource()==numberButtons[i] && !textfield.getText().equals("0")){
                    textfield.setText(textfield.getText().concat(String.valueOf(i))); 
                    //if another button is pressed before an operator, concatanate it
                }
            }
            if (e.getSource() == decimal){
                textfield.setText(textfield.getText().concat("."));
                // if decimal is pressed concantanate a decimal to the string
            }
            if (e.getSource() == add){
                num1 = Double.parseDouble(textfield.getText());
                operator = '+';
                textfield.setText("");
                //if addition is pressed set num1 as the string store operator as '+', clear textfield for next num input
            }
            if(e.getSource() == sub){
                num1 = Double.parseDouble(textfield.getText());
                operator = '-';
                textfield.setText("");
                //if sub is pressed set num1 as the string store operator as '-', clear textfield for next num input
            }
            if(e.getSource() == div){
                num1 = Double.parseDouble(textfield.getText());
                operator='/';
                textfield.setText("");
                //if div is pressed set num1 as the string store operator as '/', clear textfield for next num input
            }
            if(e.getSource() == mult){
                num1 = Double.parseDouble(textfield.getText());
                operator = '*';
                textfield.setText("");
                //if mult is pressed set num1 as the string, store operator as '*', clear textfield for next num input
            }
            if(e.getSource() == clear){
                textfield.setText("");
                //if clear is pressed, set textfield to an empty string
            }
            if(e.getSource() == negative){
                double temp = Double.parseDouble(textfield.getText());
                temp = temp*-1;
                textfield.setText(String.valueOf(temp));
                //if negative is pressed, convert the string into a souble and multiply it by 1. Negative button needs to be used AFTER and number is inputted
            }
            if (e.getSource() == del){
                String string = textfield.getText();
                string = string.substring(0,string.length()-1);
                textfield.setText(string); 
                //if del is pressed, remove the last char from the string.
            }
            if (e.getSource() == equal){
                num2 = Double.parseDouble(textfield.getText());
                //when is equal is pressed set the new string as num2

                if (operator == '+'){
                    result = num1+num2;
                }
                else if (operator == '-'){
                    result = num1-num2;
                }
                else if(operator == '*'){
                    result = num1*num2;
                }
                else if (operator == '/'){
                    //ensures that num1 isnt divided by 0
                    if (num2 ==0){
                        textfield.setText("error"); 
                        return;//breaks out of the actionPerformed method, preventing any further calculation
                    }
                    else{
                        result = num1/num2;
                    }
                }
                textfield.setText(String.valueOf(result));
                num1 = result; //set num1 as result if we continue with calculations after pressing '='
            }
        }
    }
    
    public static void main (String [] args){
        //creates and instance of the calculator constructor and is executed 
        calculatorCon calc = new calculatorCon(); 
    }
}