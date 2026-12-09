import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class NotesManager extends JFrame {

    private JTextArea notesArea;
    private JMenuItem themeItem;
    private Random random = new Random();

    public NotesManager() {

        // Frame settings
        setTitle("Notes Manager");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Text area
        notesArea = new JTextArea();
        notesArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        notesArea.setText("Type your notes here...");

        JScrollPane scrollPane = new JScrollPane(notesArea);
        add(scrollPane, BorderLayout.CENTER);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu optionsMenu = new JMenu("Options");

        JMenuItem dateTimeItem = new JMenuItem("Current Date & Time");
        JMenuItem saveItem = new JMenuItem("Save Notes");
        themeItem = new JMenuItem("Change Theme Color");
        JMenuItem exitItem = new JMenuItem("Exit");

        // Option 1 - Display Date and Time
        dateTimeItem.addActionListener(e -> {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

            String currentDateTime =
                    LocalDateTime.now().format(formatter);

            notesArea.append("\n\nDate/Time: " + currentDateTime);
        });

        // Option 2 - Save Notes to log.txt
        saveItem.addActionListener(e -> {

            try (FileWriter writer = new FileWriter("log.txt")) {

                writer.write(notesArea.getText());

                JOptionPane.showMessageDialog(
                        this,
                        "Notes saved to log.txt",
                        "Save Successful",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error saving file.",
                        "File Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Option 3 - Change to Random Green Shade
        themeItem.addActionListener(e -> {

            int red = random.nextInt(100);
            int green = 150 + random.nextInt(106);
            int blue = random.nextInt(100);

            Color greenShade = new Color(red, green, blue);

            // Change text area background color
            notesArea.setBackground(greenShade);

            // Display RGB values in menu item
            themeItem.setText(
                    "Change Theme Color (" +
                    red + ", " +
                    green + ", " +
                    blue + ")"
            );
        });

        // Option 4 - Exit Program
        exitItem.addActionListener(e -> System.exit(0));

        // Add menu items to menu
        optionsMenu.add(dateTimeItem);
        optionsMenu.add(saveItem);
        optionsMenu.add(themeItem);
        optionsMenu.add(exitItem);

        // Add menu to menu bar
        menuBar.add(optionsMenu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new NotesManager().setVisible(true);
        });
    }
}