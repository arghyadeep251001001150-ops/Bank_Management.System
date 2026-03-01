import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JButton deposit, withdrawl, ministatement, pinchange, fastcase, balanceenquiry, exit;
    String pinnumber;

    Transactions(String pinnumber) {

        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("icons/atm.jpg")
        );

        Image i2 = i1.getImage().getScaledInstance(
                900, 900, Image.SCALE_DEFAULT
        );

        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(215, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        deposit = new JButton("Deposit");
        deposit.setBounds(170, 415, 150, 30);
        deposit.setBackground(Color.ORANGE);
        deposit.setForeground(Color.BLACK);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawl = new JButton("Cash Withdrawl");
        withdrawl.setBounds(355, 415, 150, 30);
        withdrawl.setBackground(Color.ORANGE);
        withdrawl.setForeground(Color.BLACK);
        withdrawl.addActionListener(this);
        image.add(withdrawl);

        fastcase = new JButton("Fastcase");
        fastcase.setBounds(170, 450, 150, 30);
        fastcase.setBackground(Color.ORANGE);
        fastcase.setForeground(Color.BLACK);
        fastcase.addActionListener(this);
        image.add(fastcase);

        ministatement = new JButton("Mini Statement");
        ministatement.setBounds(355, 450, 150, 30);
        ministatement.setBackground(Color.ORANGE);
        ministatement.setForeground(Color.BLACK);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange = new JButton("Pin Change");
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.setBackground(Color.ORANGE);
        pinchange.setForeground(Color.BLACK);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setBounds(355, 485, 150, 30);
        balanceenquiry.setBackground(Color.ORANGE);
        balanceenquiry.setForeground(Color.BLACK);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);

        exit = new JButton("Exit");
        exit.setBounds(355, 520, 150, 30);
        exit.setBackground(Color.GRAY);
        exit.setForeground(Color.BLACK);
        exit.addActionListener(this);
        image.add(exit);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
       
    }

    public void actionPerformed(ActionEvent ae) {
      if (ae.getSource() == exit) {
        System.exit(0);
      }
      else if (ae.getSource() == deposit) {
        setVisible(false);
        new Deposit(pinnumber).setVisible(true);
      }
      else if (ae.getSource() == withdrawl) {
        setVisible(false);
        new Withdrawl(pinnumber).setVisible(true);
      }
      else if (ae.getSource() == fastcase) {
        setVisible(false);
        new FastCash(pinnumber).setVisible(true);
      }
      else if (ae.getSource() == pinchange) {
        setVisible(false);
        new PinChange(pinnumber).setVisible(true);
      }
      else if (ae.getSource() == balanceenquiry) {
        setVisible(false);
        new BalanceEnquiry(pinnumber).setVisible(true);
      }
      else if (ae.getSource() == ministatement) {
        new MiniStatement(pinnumber).setVisible(true);
      }
    }

    public static void main(String[] args) {
        new Transactions("");
    }
}

