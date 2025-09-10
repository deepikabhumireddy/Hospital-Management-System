package hospital.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.sql.*;
import java.awt.Choice;


public class NewPatient extends JFrame implements ActionListener {

    JComboBox comboBox;

    JTextField TextFieldNumber,textName,TextFieldDisease,TextFieldDeposite;
    JRadioButton r1,r2;

    Choice c1;

    JLabel date;

    JButton b1,b2;



    NewPatient(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(54,116,181));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon =new ImageIcon(ClassLoader.getSystemResource("icons/patient.png"));
        Image image=imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon1);
        label.setBounds(550,150,200,200);
        panel.add(label);

        JLabel labelname=new JLabel("New Patient Form");
        labelname.setBounds(118,11,260,53);
        labelname.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(labelname);

        JLabel labelid=new JLabel("ID :");
        labelid.setBounds(35,76,200,14);
        labelid.setFont(new Font("Tahoma",Font.BOLD,16));
        labelid.setForeground(Color.white);
        panel.add(labelid);

        comboBox=new JComboBox(new String[] {"Adhaar Card","Voter Id","Driving License"});
        comboBox.setBounds(271,73,150,20);
        comboBox.setBackground((new Color(3,45,48)));
        comboBox.setForeground(Color.white);
        comboBox.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(comboBox);

        JLabel labelnum=new JLabel("Number :");
        labelnum.setBounds(35,111,200,14);
        labelnum.setFont(new Font("Tahoma",Font.BOLD,16));
        labelnum.setForeground(Color.white);
        panel.add(labelnum);

        textName =new JTextField();
        textName.setBounds(271,151,150,20);
        panel.add(textName);

        JLabel labelname1=new JLabel("Name :");
        labelname1.setBounds(35,151,200,14);
        labelname1.setFont(new Font("Tahoma",Font.BOLD,16));
        labelname1.setForeground(Color.white);
        panel.add(labelname1);

        TextFieldNumber =new JTextField();
        TextFieldNumber.setBounds(271,111,150,20);
        panel.add(TextFieldNumber);

        JLabel labelgender=new JLabel("Gender :");
        labelgender.setBounds(35,191,200,14);
        labelgender.setFont(new Font("Tahoma",Font.BOLD,16));
        labelgender.setForeground(Color.white);
        panel.add(labelgender);

        r1=new JRadioButton(("Male"));
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(Color.white);
        r1.setBackground(new Color(54,116,181));
        r1.setBounds(271,191,80,15);
        panel.add(r1);

        r2=new JRadioButton(("Female"));
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setForeground(Color.white);
        r2.setBackground(new Color(54,116,181));
        r2.setBounds(350,191,80,15);
        panel.add(r2);

        JLabel labelDisease=new JLabel("Disease :");
        labelDisease.setBounds(35,231,200,14);
        labelDisease.setFont(new Font("Tahoma",Font.BOLD,16));
        labelDisease.setForeground(Color.white);
        panel.add(labelDisease);
        TextFieldDisease =new JTextField();
        TextFieldDisease.setBounds(271,231,150,20);
        panel.add(TextFieldDisease);

        JLabel labelRoom=new JLabel("Room :");
        labelRoom.setBounds(35,274,200,14);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,16));
        labelRoom.setForeground(Color.white);
        panel.add(labelRoom);

        c1=new Choice();
        try{
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("Select *from Room");
            while(resultSet.next()){
               c1.add(resultSet.getString("Room_Num"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        c1.setBounds(271,274,150,20);
        c1.setFont(new Font("Tahoma", Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground((new Color(3,45,48)));
        panel.add(c1);

        JLabel labelDate=new JLabel("Time :");
        labelDate.setBounds(35,316,200,14);
        labelDate.setFont(new Font("Tahoma",Font.BOLD,16));
        labelDate.setForeground(Color.white);
        panel.add(labelDate);

        Date date1=new Date();

        date=new JLabel(""+date1);
        date.setBounds(271,316,250,14);
        date.setForeground(Color.white);
        date.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(date);

        JLabel labelDeposite=new JLabel("Deposite :");
        labelDeposite.setBounds(35,359,200,17);
        labelDeposite.setFont(new Font("Tahoma",Font.BOLD,16));
        labelDeposite.setForeground(Color.white);
        panel.add(labelDeposite);
        TextFieldDeposite =new JTextField();
        TextFieldDeposite.setBounds(271,359,150,20);
        panel.add(TextFieldDeposite);

        b1 =new JButton("ADD");
        b1.setBounds(100,430,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);

        b2 =new JButton("Back");
        b2.setBounds(260,430,120,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        panel.add(b2);


        setUndecorated(true);
        setSize(850,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);

    }
    public static void main(String[] args) {
          new NewPatient();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() ==b1){
            conn c=new conn();
            String radioBTN=null;
            if(r1.isSelected()){
                radioBTN="Male";
            }else if(r2.isSelected()){
                radioBTN="Female";
            }
            String s1=(String) comboBox.getSelectedItem();
            String s2=TextFieldNumber.getText();
            String s3=textName.getText();
            String s4=radioBTN;
            String s5=TextFieldDisease.getText();
            String s6=c1.getSelectedItem();
            String s7=date.getText();
            String s8=TextFieldDeposite.getText();

            try{
                String q="insert into patient_info values ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"') ";
                String q1="update Room set Availablility='Occupied' where Room_Num='"+s6+ "'";
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null,"Added Succesfully");
                setVisible(false);

            }catch(Exception E){
                E.printStackTrace();
            }

        }
        else{
            setVisible(false);
        }

    }
}
