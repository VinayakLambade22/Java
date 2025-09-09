import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JListCopy extends JFrame {
    private JList<String> sourceList;
    private JList<String> destinationList;
    private DefaultListModel<String> sourceModel;
    private DefaultListModel<String> destinationModel;
    private JButton copyButton;

    public JListCopy() {
        setTitle("JList Copy");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        sourceModel = new DefaultListModel<>();
        sourceModel.addElement("Apple");
        sourceModel.addElement("Banana");
        sourceModel.addElement("Orange");
        sourceModel.addElement("Mango");

        sourceList = new JList<>(sourceModel);
        sourceList.setVisibleRowCount(5);
        sourceList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane sourceScroll = new JScrollPane(sourceList);

        destinationModel = new DefaultListModel<>();
        destinationList = new JList<>(destinationModel);
        destinationList.setVisibleRowCount(5);
        JScrollPane destinationScroll = new JScrollPane(destinationList);

        copyButton = new JButton("Copy >>");
        copyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                for (String item : sourceList.getSelectedValuesList()) {
                    if (!destinationModel.contains(item)) {
                        destinationModel.addElement(item);
                    }
                }
            }
        });

        add(new JLabel("Source List"));
        add(sourceScroll);
        add(copyButton);
        add(new JLabel("Destination List"));
        add(destinationScroll);

        setVisible(true);
    }

    public static void main(String[] args) {
        new JListCopy();
    }
}
