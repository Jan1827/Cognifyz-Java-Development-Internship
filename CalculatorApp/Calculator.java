import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    private final JTextField display = new JTextField();
    private final JButton[] nums = new JButton[10];
    private final String[] ops = {"+","-","*","/","(",")",".","C","="};

    public Calculator() {
        setTitle("Calculator");
        setSize(360,520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        display.setEditable(false);
        display.setFont(new Font("Arial",Font.BOLD,28));
        add(display,BorderLayout.NORTH);

        JPanel p=new JPanel(new GridLayout(5,4,5,5));

        String[] labels={
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+",
            "(" ,")","C",""
        };

        for(String s:labels){
            if(s.equals("")){
                p.add(new JLabel());
                continue;
            }
            JButton b=new JButton(s);
            b.setFont(new Font("Arial",Font.BOLD,20));
            b.addActionListener(this);
            p.add(b);
        }

        add(p,BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        String cmd=((JButton)e.getSource()).getText();
        switch(cmd){
            case "=":
                try{
                    display.setText(removeTrailingZero(eval(display.getText())));
                }catch(Exception ex){
                    display.setText("Error");
                }
                break;
            case "C":
                display.setText("");
                break;
            default:
                display.setText(display.getText()+cmd);
        }
    }

    static String removeTrailingZero(double d){
        if(d==(long)d) return String.valueOf((long)d);
        return String.valueOf(d);
    }

    static int prec(char c){
        if(c=='+'||c=='-') return 1;
        if(c=='*'||c=='/') return 2;
        return 0;
    }

    static double apply(double a,double b,char op){
        return switch(op){
            case '+'->a+b;
            case '-'->a-b;
            case '*'->a*b;
            case '/'->a/b;
            default->0;
        };
    }

    static double eval(String exp){
        Stack<Double> values=new Stack<>();
        Stack<Character> ops=new Stack<>();
        int i=0;
        while(i<exp.length()){
            char c=exp.charAt(i);
            if(Character.isWhitespace(c)){i++;continue;}
            if(Character.isDigit(c)||c=='.'){
                StringBuilder sb=new StringBuilder();
                while(i<exp.length()&&(Character.isDigit(exp.charAt(i))||exp.charAt(i)=='.')){
                    sb.append(exp.charAt(i++));
                }
                values.push(Double.parseDouble(sb.toString()));
                continue;
            }
            if(c=='('){ops.push(c);}
            else if(c==')'){
                while(ops.peek()!='('){
                    double b=values.pop(),a=values.pop();
                    values.push(apply(a,b,ops.pop()));
                }
                ops.pop();
            }else{
                while(!ops.isEmpty()&&prec(ops.peek())>=prec(c)){
                    double b=values.pop(),a=values.pop();
                    values.push(apply(a,b,ops.pop()));
                }
                ops.push(c);
            }
            i++;
        }
        while(!ops.isEmpty()){
            double b=values.pop(),a=values.pop();
            values.push(apply(a,b,ops.pop()));
        }
        return values.pop();
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(Calculator::new);
    }
}
