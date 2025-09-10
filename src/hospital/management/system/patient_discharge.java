package hospital.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.sql.ResultSet;

public class patient_discharge extends JFrame{
    patient_discharge(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(119,190,240));
        panel.setLayout(null);
        add(panel);

        JLabel label1=new JLabel("CHECK OUT");
        label1.setBounds(100,20,150,20);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        label1.setForeground(Color.BLACK);
        panel.add(label1);

        JLabel label2=new JLabel("Customer Id");
        label2.setBounds(30,80,150,20);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        label2.setForeground(Color.BLACK);
        panel.add(label2);

        Choice choice=new Choice();
        choice.setBounds(200,80,150,25);
        panel.add(choice);

        try{
            conn c=new conn();
            ResultSet resultSet= c.statement.executeQuery("select * from Patient_Info");
            while (resultSet.next()) {

                choice.add(resultSet.getString("number"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel label3=new JLabel("Room Number");
        label3.setBounds(30,130,150,20);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel RN=new JLabel();
        RN.setBounds(200,130,150,20);
        RN.setFont(new Font("Tahoma",Font.BOLD,14));
        RN.setForeground(Color.BLACK);
        panel.add(RN);

        JLabel label4=new JLabel("In Time");
        label4.setBounds(30,180,150,20);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JLabel label5=new JLabel();
        label5.setBounds(200,180,250,20);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        label5.setForeground(Color.BLACK);
        panel.add(label5);

        JLabel label6=new JLabel("Out Time");
        label6.setBounds(30,230,150,20);
        label6.setFont(new Font("Tahoma",Font.BOLD,14));
        label6.setForeground(Color.BLACK);
        panel.add(label6);

        Date date=new Date();


        JLabel ot=new JLabel(""+date);
        ot.setBounds(200,230,250,20);
        ot.setFont(new Font("Tahoma",Font.BOLD,14));
        ot.setForeground(Color.BLACK);
        panel.add(ot);

        JButton discharge=new JButton("Discharge");
        discharge.setBounds(30,300,120,30);
        discharge.setBackground(Color.BLACK);
        discharge.setForeground(Color.WHITE);
        panel.add(discharge);

        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c=new conn();
               try{
                   c.statement.executeUpdate("delete from Patient_Info where number='"+choice.getSelectedItem()+"'");
                   c.statement.executeUpdate("update Room set Availablility ='Available' where Room_Num='"+RN.getText()+"'");
                   JOptionPane.showMessageDialog(null,"Done");
                   setVisible(false);

               }catch(Exception E){
                   E.printStackTrace();
               }
            }
        });

        JButton Check=new JButton("Check");
        Check.setBounds(170,300,120,30);
        Check.setBackground(Color.BLACK);
        Check.setForeground(Color.WHITE);
        panel.add(Check);

        Check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c=new conn();
                try{
                    ResultSet resultSet=c.statement.executeQuery("select * from patient_info where number='"+choice.getSelectedItem()+"'");
                    while(resultSet.next()){
                        RN.setText(resultSet.getString("Room_Number"));
                        label5.setText(resultSet.getString("Time"));
                    }

                }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton Back=new JButton("Back");
        Back.setBounds(300,300,120,30);
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.WHITE);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setSize(800,400);
        setLayout(null);
        setLocation(400,250);
        setVisible(true);

    }
    public static void main(String[] args) {
        new patient_discharge();

    }
}
