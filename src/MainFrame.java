import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel container = new JPanel(cardLayout);

    FormPanel formPanel;
    PreviewPanel previewPanel;

    public MainFrame() {

        setTitle("System Profilu Użytkownika");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        formPanel = new FormPanel(this);
        previewPanel = new PreviewPanel(this);

        container.add(formPanel, "form");
        container.add(previewPanel, "preview");

        add(container);

        setVisible(true);
    }

    public void showPreview() {
        previewPanel.loadData();
        cardLayout.show(container, "preview");
    }

    public void showForm() {
        cardLayout.show(container, "form");
    }
}