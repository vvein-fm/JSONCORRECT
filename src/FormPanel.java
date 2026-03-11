import javax.swing.*;
import java.awt.*;

public class FormPanel extends JPanel {

    JTextField firstNameField = new JTextField(15);
    JTextField lastNameField = new JTextField(15);
    JTextField emailField = new JTextField(15);

    public FormPanel(MainFrame frame) {

        setLayout(new GridLayout(4,2));

        add(new JLabel("Imię:"));
        add(firstNameField);

        add(new JLabel("Nazwisko:"));
        add(lastNameField);

        add(new JLabel("Email:"));
        add(emailField);

        JButton saveButton = new JButton("Zapisz i Dalej");
        add(saveButton);

        saveButton.addActionListener(e -> {

            UserProfile profile = new UserProfile(
                    firstNameField.getText(),
                    lastNameField.getText(),
                    emailField.getText()
            );

            StorageManager.save(profile);

            frame.showPreview();
        });
    }
}