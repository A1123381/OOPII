package Exercise2;
import javax.swing.*;
import java.awt.*;

public class converter extends JFrame {
    private static String[] types={"溫度","長度","重量"};
    private static String[] temp_units={"攝氏","華氏","克氏"};
    private static String[] leng_units={"公尺","公分","英吋","英尺"};
    private static String[] weight_units={"公斤","克","磅","盎司"};
    private static String[][] units={temp_units,leng_units,weight_units};
    private static double[] tempMin={-273.15,-459.67,0};
    private static double[][] factors={
        {},
        {1,100,39.3701,3.28084},
        {1,1000,2.20462,35.274}
    };
    private JComboBox<String> typeBox=new JComboBox<>(types);
    private JTextField fromfield=new JTextField(12);
    private JTextField tofield=new JTextField(12);
    private JComboBox<String> fromunit=new JComboBox<>();
    private JComboBox<String> tounit=new JComboBox<>();
    public converter(){
        super("Converter");
        setSize(480,280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel north=new JPanel();
        north.add(new JLabel("Type:"));
        north.add(typeBox);
        add(north,BorderLayout.NORTH);

        JPanel center=new JPanel(new GridLayout(2,1,5,5));
        JPanel row1=new JPanel();
        row1.add(new JLabel("From:"));
        row1.add(fromfield);
        row1.add(fromunit);
        JPanel row2=new JPanel();
        row2.add(new JLabel("To:"));
        row2.add(tofield);
        row2.add(tounit);
        center.add(row1);
        center.add(row2);
        add(center,BorderLayout.CENTER);
        
        JPanel south=new JPanel();
        JButton convertBtn=new JButton("Convert");
        south.add(convertBtn);
        add(south,BorderLayout.SOUTH);
        typeBox.addActionListener(e -> updateUnits());
        convertBtn.addActionListener(e -> convert());
        updateUnits();

    }
    private void updateUnits(){
        int t=typeBox.getSelectedIndex();
        fromunit.setModel(new DefaultComboBoxModel<>(units[t]));
        tounit.setModel(new DefaultComboBoxModel<>(units[t]));
        tounit.setSelectedIndex(1);
        tofield.setText("");
    }

    static String checkValue(int t,int from,double value){
        if(Double.isNaN(value)||Double.isInfinite(value)){
            return "Please enter a finite number!";
        }
        if(t==0){
            if(value<tempMin[from]){
                return "Temperature cannot be below absolute zero ("
                        +tempMin[from]+" "+temp_units[from]+")!";
            }
        }
        else if(value<0){
            return (t==1?"Length":"Weight")+" cannot be negative!";
        }
        return null;
    }

    private void showError(String msg){
        tofield.setText("");
        JOptionPane.showMessageDialog(this,msg,"Invalid input",JOptionPane.ERROR_MESSAGE);
    }



    private void convert(){
        double value;
        try{
            value=Double.parseDouble(fromfield.getText().trim());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Please enter a number!");
            return;
        }
        int t=typeBox.getSelectedIndex();
        int from=fromunit.getSelectedIndex();
        int to=tounit.getSelectedIndex();
        String err=checkValue(t,from,value);
        if(err!=null){
            showError(err);
            return;
        }
        double result;
        if(t==0){
            double c;
            if(from==0){
                c=value;
            }
            else if(from==1){
                c=(value-32)*5/9;
            }
            else{
                c=value-273.15;
            }
            if(to==0){
                result=c;
            }
            else if(to==1){
                result=c*9/5+32;
            }
            else{
                result=c+273.15;
            }

        }
        else{
            result=value/factors[t][from]*factors[t][to];
        }
        tofield.setText(String.format("%.4f",result));
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new converter().setVisible(true));
    }
}