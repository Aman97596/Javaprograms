package practice;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;



public class ClassFrame2 extends JFrame
{
    private JPanel contentPane;
    private JTextField tfName;
    private JLabel lbWelcome;
    public static void main(String[] args)
    {
        EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                try
                {
                    ClassFrame2 frame = new ClassFrame2();
                    frame.setVisible(true);
                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
            }
        });
    }
    public ClassFrame2()
    {
        setTitle("Welcome");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 637, 203);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel lblNewLabel = new JLabel("Type ur name, i have something to Greet u.");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setBounds(10, 11, 603, 25);
        contentPane.add(lblNewLabel);
        
        JButton btnOK = new JButton("OK");
        btnOK.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                String text = tfName.getText();
                lbWelcome.setText("Hlo " + text + ", wish u a very Happy DUSSHERA.");
            }
        });
        btnOK.setFont(new Font("Tahoma", Font.PLAIN, 18));
        btnOK.setBounds(287, 122, 61, 40);
        contentPane.add(btnOK);
        
        tfName = new JTextField();
        tfName.setHorizontalAlignment(SwingConstants.CENTER);
        tfName.setBounds(252, 47, 122, 20);
        contentPane.add(tfName);
        tfName.setColumns(10);
        
        lbWelcome = new JLabel("");
        lbWelcome.setForeground(Color.RED);
        lbWelcome.setHorizontalAlignment(SwingConstants.CENTER);
        lbWelcome.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lbWelcome.setBounds(10, 82, 603, 25);
        contentPane.add(lbWelcome);
    }
}