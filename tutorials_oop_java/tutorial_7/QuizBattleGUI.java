
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizBattleGUI extends JFrame implements ActionListener {

    // GUI components
    JLabel lblQuestion;
    JLabel lblResult;

    JButton btn1;
    JButton btn2;

    Questions question;

    public QuizBattleGUI() {

        // Create question object
        question = new Questions();

        // Window title
        setTitle("Programming Quiz Battle");

        // Window size
        setSize(400, 300);

        // Close application
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set layout
        setLayout(null);

        // Question label
        lblQuestion = new JLabel(question.getQuestion());
        lblQuestion.setBounds(30, 40, 350, 30);

        // First button
        btn1 = new JButton(question.getOption1());
        btn1.setBounds(50, 100, 120, 40);

        // Second button
        btn2 = new JButton(question.getOption2());
        btn2.setBounds(200, 100, 120, 40);

        // Result label
        lblResult = new JLabel("Answer the question!");
        lblResult.setBounds(30, 180, 350, 30);

        // Add action listeners
        btn1.addActionListener(this);
        btn2.addActionListener(this);

        // Add components to window
        add(lblQuestion);
        add(btn1);
        add(btn2);
        add(lblResult);

        // Center window
        setLocationRelativeTo(null);

        // Show window
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton button = (JButton) e.getSource();

        if (question.isCorrect(button.getText())) {

            lblResult.setText(
                "Correct! You defeated the Code Boss!"
            );

        } else {

            lblResult.setText("Wrong! Try Again!");
        }
    }

    // Main entry point
    public static void main(String[] args) {

        new QuizBattleGUI();
    }
}
