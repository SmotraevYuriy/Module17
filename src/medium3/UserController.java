package medium3;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class UserController {

    private UserModel model;
    private UserView view;

    public UserController(UserModel model, UserView view) {
        this.model = model;
        this.view = view;
        view.getSubmitButton()
                .addActionListener(submitListener);
    }

    ActionListener submitListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String viewNumber = view.getNumber();
            int number = Integer.parseInt(viewNumber);
            model.setNumberPlayer(number);

            if (model.getNumberComp() == model.getNumberPlayer()) {
                JOptionPane.showMessageDialog(view, "Поздравляем, вы угадали число");
                view.dispose();
            }
            if (viewNumber != null && !viewNumber.trim().isEmpty()) {
                if (view.getLabel() != null) {
                    view.remove(view.getLabel());
                }
                compare(model.getNumberComp(),model.getNumberPlayer());
                if (compare(model.getNumberComp(),model.getNumberPlayer())) {
                    JLabel label = new JLabel("<html>Ваше число больше,<br>введите меньшее число</html>");
                    label.setBounds(10, 110, 250, 40);

                    view.setLabel(label);
                    view.add(label);

                    view.revalidate();
                    view.repaint();
                } else {
                    JLabel label = new JLabel("<html>Ваше число меньше, <br>введите большее число</html>");
                    label.setBounds(10, 110, 250, 40);

                    view.setLabel(label);
                    view.add(label);

                    view.revalidate();
                    view.repaint();
                }

            }
        }
    };

    public void computerNumber() {
        int a = new Random().nextInt(100) + 1;
        model.setNumberComp(a);
    }

    private boolean compare(int a, int b) {
        boolean compare = false;
        if (b > a) {
            compare = true;
        }
        return compare;

    }
}
