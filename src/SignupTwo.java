import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class SignupTwo extends JFrame implements ActionListener {

    JTextField nameTextField, fnameTextField, dobTextField, emailTextField, panTextField, aadharTextField;
    JButton next;
    JRadioButton male, female, other, married, unmarried, syes, sno, eayes, eano;
    JComboBox<String> religionn, category, occupation, education, income;
    String formno;
 
   SignupTwo(String formno) {
    this.formno = formno;
    setLayout(null);
    
    setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");


    JLabel additionalDetails = new JLabel("Page 2: Additional Details" );
    setFont(new Font("Raleway", Font.BOLD, 38));
    additionalDetails.setBounds(290, 80, 400, 30);
    add(additionalDetails);

    JLabel religion = new JLabel("Religion:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    religion.setBounds(100, 140, 100, 30);
    add(religion);
    
    String valReligion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Ohters"};
    religionn = new JComboBox<>(valReligion);
    religionn.setBounds(300, 140, 300, 30);
    religion.setBackground(Color.WHITE);
    add(religionn);


    JLabel fname = new JLabel("Category:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    fname.setBounds(100, 180, 100, 30);
    add(fname);

    String valCategory[] = {"General", "OBC", "SC", "ST", "Other"};
    category = new JComboBox<>(valCategory); 
    category.setBounds(300, 180, 300, 30);
    category.setBackground(Color.WHITE);
    add(category);


    JLabel dob = new JLabel("Income:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    dob.setBounds(100, 220, 100, 30);
    add(dob);

    String incomecategory[] = {"Null", "< 1,50,000", "< 2,50,000", "< 5,00,000", "Upto 10,00,000"};
    income = new JComboBox<>(incomecategory); 
    income.setBounds(300, 220, 300, 30);
    income.setBackground(Color.WHITE);
    add(income);    


    JLabel gender = new JLabel("Educational" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    gender.setBounds(100, 260, 100, 30);
    add(gender);

    JLabel email = new JLabel("Qualification:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    email.setBounds(100, 280, 100, 30); 
    add(email);

    String educationalValues[] = {"Non Graduation", "Graduate", "Post Graduation", "Doctrate", "Others"};
    education = new JComboBox<>(educationalValues); 
    education.setBounds(300, 280, 300, 30);
    education.setBackground(Color.WHITE);
    add(education);    


    JLabel marital = new JLabel("Occupation:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    marital.setBounds(100, 340, 100, 30);
    add(marital);

    String varOccupation[] = {"Salaried", "Self Employed", "Bussiness", "Student", "Retired", "Others"};
   occupation = new JComboBox<>(varOccupation); 
    occupation.setBounds(300, 340, 300, 30);
    occupation.setBackground(Color.WHITE);
    add(occupation); 


    JLabel pan = new JLabel("Pan Number:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    pan.setBounds(100, 380, 100, 30);
    add(pan);

    panTextField = new JTextField();
    panTextField.setFont(new Font("Raleway", Font.BOLD, 14));
    panTextField.setBounds(300, 380, 300, 30);
    add(panTextField);

    JLabel aadhar = new JLabel("Aadhar Number:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    aadhar.setBounds(100, 420, 100, 30);
    add(aadhar);

    aadharTextField = new JTextField();
    aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
    aadharTextField.setBounds(300, 420, 300, 30);
    add(aadharTextField);

    JLabel seniorcitizen = new JLabel("Senior Citizen:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    seniorcitizen.setBounds(100, 460, 100, 30);
    add(seniorcitizen);

    syes = new JRadioButton("Yes");
    syes.setBounds(300, 460, 100, 30);
    syes.setBackground(Color.WHITE);
    add(syes);

    sno = new JRadioButton("No");
    sno.setBounds(400, 460, 100, 30);
    sno.setBackground(Color.WHITE);
    add(sno);

    ButtonGroup scitizen = new ButtonGroup();
    scitizen.add(syes);
    scitizen.add(sno);
 

    JLabel existingaccount = new JLabel("Existing Account:" );
    setFont(new Font("Raleway", Font.BOLD, 20));
    existingaccount.setBounds(100, 500, 100, 30);
    add(existingaccount);

    eayes = new JRadioButton("Yes");
    eayes.setBounds(300, 500, 100, 30);
    eayes.setBackground(Color.WHITE);
    add(eayes);

    eano = new JRadioButton("No");
    eano.setBounds(400, 500, 100, 30);
    eano.setBackground(Color.WHITE);
    add(eano);

    ButtonGroup account = new ButtonGroup();
    account.add(eayes);
    account.add(eano);


    next = new JButton("Next");
    next.setBackground(Color.BLACK);
    next.setForeground(Color.WHITE);
    next.setFont(new Font("Raleway", Font.BOLD, 14));
    next.setBounds(520, 550, 80, 30);
    next.addActionListener(this);
    add(next);


   getContentPane().setBackground(Color.WHITE);
   setSize(850, 800);
   setLocation(350, 10);
   setVisible(true);
   }

   public void actionPerformed(ActionEvent ae){
    String religion = (String) religionn.getSelectedItem();
    String scategory = (String) category.getSelectedItem();
    String sincome =  (String) income.getSelectedItem();
    String seducation = (String) education.getSelectedItem();
    String soccupation = (String) occupation.getSelectedItem();

    String seniorcitizen = null;
    if (syes.isSelected()) {
        seniorcitizen = "Yes";
    }
    else if (sno.isSelected()) {
        seniorcitizen = "No";
    }

    String existingaccount = null;
    if (eayes.isSelected()) {
        existingaccount = "Yes";
    }
    else if (eano.isSelected()) {
        existingaccount = "No";
    }

    String span = panTextField.getText();
    String saadhar = aadharTextField.getText();
    

    try{
        Conn c = new Conn();
       String q = "insert into signuptwo values(?,?,?,?,?,?,?,?,?,?)";
       PreparedStatement ps = c.c.prepareStatement(q);

ps.setString(1, formno);
ps.setString(2, religion);
ps.setString(3, scategory);
ps.setString(4, sincome);
ps.setString(5, seducation);
ps.setString(6, soccupation);
ps.setString(7, span);
ps.setString(8, saadhar);
ps.setString(9, seniorcitizen);
ps.setString(10, existingaccount);

ps.executeUpdate();


          // Signup3 Object  
          setVisible(false);
          new SignupThree(formno).setVisible(true);   
    } catch (Exception e) {
        System.out.println(e);
    }
   }
    public static void main(String[] args) {
        new SignupTwo("");
    }
}


