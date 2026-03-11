import javax.swing.*;
import java.awt.*;

public class PreviewPanel extends JPanel {

    JLabel nameLabel = new JLabel();
    JLabel lastNameLabel = new JLabel();
    JLabel emailLabel = new JLabel();

    public PreviewPanel(MainFrame frame) {

        setLayout(new GridLayout(4,1));

        add(nameLabel);
        add(lastNameLabel);
        add(emailLabel);

        JButton backButton = new JButton("Powrót do edycji");
        add(backButton);

        backButton.addActionListener(e -> frame.showForm());
    }

    public void loadData() {

        UserProfile profile = StorageManager.load();

        if(profile != null) {
            nameLabel.setText("Imię: " + profile.getFirstName());
            lastNameLabel.setText("Nazwisko: " + profile.getLastName());
            emailLabel.setText("Email: " + profile.getEmail());
        }
    }
}