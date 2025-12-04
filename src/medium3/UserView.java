package medium3;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class UserView extends JFrame {

    private JTextField numberField;
    private JButton submitButton;
    private JLabel label;
    private JLabel label1;

    public UserView() {
        label1 = new JLabel("Введите ваше число от 1 до 100");
        label1.setBounds(10, 10, 200, 20);

        numberField = new JTextField();
        numberField.setBounds(10, 40, 80, 20);

        submitButton = new JButton("Ввод");
        submitButton.setBorder(new LineBorder(Color.BLACK));
        submitButton.setBounds(10, 70, 50, 20);

        add(label1);
        add(numberField);
        add(submitButton);
        setTitle("Игра Угадай число");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
    }

    public JButton getSubmitButton() {
        return submitButton;
    }

    public String getNumber() {
        return numberField.getText();
    }

    public JLabel getLabel() {
        return label;
    }

    public void setLabel(JLabel label) {
        this.label = label;
    }
}

