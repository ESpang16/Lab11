import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class RecursiveLister extends JFrame
{
    private JTextArea textArea;

    public RecursiveLister()
    {
        super("Recursive File Lister");

        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton startBtn = new JButton("Start");
        JButton quitBtn = new JButton("Quit");

        startBtn.addActionListener(this::doStart);
        quitBtn.addActionListener(e -> System.exit(0));

        buttonPanel.add(startBtn);
        buttonPanel.add(quitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void doStart(ActionEvent event)
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a directory");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int choice = chooser.showOpenDialog(this);

        if(choice == JFileChooser.APPROVE_OPTION)
        {
            File selected = chooser.getSelectedFile();
            textArea.setText("");
            listRecursive(selected.toPath());
        }
    }

    private void listRecursive(Path path)
    {
        try(var list = Files.list(path))
        {
            list.forEach(p -> {
                textArea.append(p.toString() + "\n");

                if(Files.isDirectory(p))
                {
                    listRecursive(p);
                }
            });
        }
        catch(Exception ex)
        {
            textArea.append("ERROR: " + ex.getMessage() + "\n");
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(RecursiveLister::new);
    }
}
