package MarvellousPackerUnpacker;

import javax.swing.*;
import java.io.*;

public class GUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Marvellous Packer Unpacker");
        frame.setSize(550, 450);
        frame.setLayout(null);

        // Labels
        JLabel label1 = new JLabel("Directory:");
        label1.setBounds(20, 30, 100, 30);
        frame.add(label1);

        JLabel label2 = new JLabel("Pack File:");
        label2.setBounds(20, 80, 100, 30);
        frame.add(label2);

        JLabel label3 = new JLabel("Password (16 char):");
        label3.setBounds(20, 130, 150, 30);
        frame.add(label3);

        // TextFields
        JTextField dirField = new JTextField();
        dirField.setBounds(170, 30, 250, 30);
        frame.add(dirField);

        JTextField packField = new JTextField();
        packField.setBounds(170, 80, 250, 30);
        frame.add(packField);

        JTextField passField = new JTextField();
        passField.setBounds(170, 130, 250, 30);
        frame.add(passField);

        // Buttons
        JButton browseBtn = new JButton("Browse");
        browseBtn.setBounds(430, 30, 90, 30);
        frame.add(browseBtn);

        JButton saveBtn = new JButton("Save As");
        saveBtn.setBounds(430, 80, 90, 30);
        frame.add(saveBtn);

        JButton packBtn = new JButton("Pack");
        packBtn.setBounds(120, 180, 100, 40);
        frame.add(packBtn);

        JButton unpackBtn = new JButton("Unpack");
        unpackBtn.setBounds(260, 180, 100, 40);
        frame.add(unpackBtn);

        // 📂 File List
        JList<String> fileList = new JList<>();
        fileList.setBounds(20, 250, 200, 150);
        frame.add(fileList);

        // 📄 File Content Area
        JTextArea contentArea = new JTextArea();
        contentArea.setBounds(240, 250, 280, 150);
        contentArea.setEditable(false);
        frame.add(contentArea);

        // 📁 Browse Directory
        browseBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                dirField.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        // 💾 Save Pack File
        saveBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                packField.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        // 📦 Pack
        packBtn.addActionListener(e -> {
            MarvellousPacker m = new MarvellousPacker(packField.getText(), dirField.getText());
            m.PackingActivity(passField.getText());

            JOptionPane.showMessageDialog(frame, "Packing Done!");
        });

        // 📂 Unpack + Show File List
        unpackBtn.addActionListener(e -> {
            MarvellousUnpacker u = new MarvellousUnpacker(packField.getText());
            u.UnpackingActivity(passField.getText());

            File folder = new File("output");
            File[] files = folder.listFiles();

            DefaultListModel<String> model = new DefaultListModel<>();

            if (files != null) {
                for (File f : files) {
                    model.addElement(f.getName());
                }
            }

            fileList.setModel(model);
        });

        // 🔍 Show File Content on Click
        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = fileList.getSelectedValue();

                try {
                    File file = new File("output/" + selected);
                    BufferedReader br = new BufferedReader(new FileReader(file));

                    contentArea.setText("");

                    String line;
                    while ((line = br.readLine()) != null) {
                        contentArea.append(line + "\n");
                    }

                    br.close();
                } catch (Exception ex) {
                    contentArea.setText("Cannot read file");
                }
            }
        });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}