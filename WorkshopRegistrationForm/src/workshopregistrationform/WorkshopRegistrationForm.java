
package workshopregistrationform;

import javax.swing.*;
import java.awt.*;

public class WorkshopRegistrationForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Registration Form");
        frame.setSize(720, 310);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        String[] options = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        String[] workshopNames = {"Robotics", "Design", "Coding"};
        int[] fees = {150, 100, 120};

        
        JLabel nameLabel = new JLabel("Participant name");
        nameLabel.setBounds(20, 20, 180, 20);
        JTextField nameField = new JTextField();
        nameField.setBounds(20, 45, 180, 25);

        JLabel workshopLabel = new JLabel("Workshop");
        workshopLabel.setBounds(20, 85, 180, 20);
        JComboBox<String> workshopCombo = new JComboBox<>(options);
        workshopCombo.setSelectedIndex(-1);
        workshopCombo.setBounds(20, 110, 180, 25);

       
        JLabel sessionLabel = new JLabel("Session");
        sessionLabel.setBounds(230, 20, 180, 20);
        JRadioButton morningRadio = new JRadioButton("Morning");
        morningRadio.setBounds(230, 45, 90, 25);
        JRadioButton afternoonRadio = new JRadioButton("Afternoon");
        afternoonRadio.setBounds(325, 45, 100, 25);

        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);

        JLabel materialsLabel = new JLabel("Optional materials");
        materialsLabel.setBounds(230, 85, 180, 20);
        JCheckBox kitCheck = new JCheckBox("Materials kit (+30 TL)");
        kitCheck.setBounds(230, 110, 180, 25);

        JLabel totalLabel = new JLabel("Total fee: 0 TL");
        totalLabel.setBounds(230, 150, 180, 25);

        JButton confirmBtn = new JButton("Confirm");
        confirmBtn.setBounds(230, 185, 90, 30);
        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(330, 185, 90, 30);

        
        JLabel summaryLabel = new JLabel("Registration summary");
        summaryLabel.setBounds(460, 20, 180, 20);
        JTextArea summaryArea = new JTextArea();
        summaryArea.setBounds(460, 45, 220, 170);
        summaryArea.setEditable(false);
        summaryArea.setBorder(BorderFactory.createEtchedBorder());

        
        JLabel warningLabel = new JLabel("");
        warningLabel.setBounds(20, 230, 660, 25);
        warningLabel.setForeground(Color.RED);

        
        Runnable updateFee = () -> {
            int idx = workshopCombo.getSelectedIndex();
            int total = (idx == -1) ? 0 : fees[idx] + (kitCheck.isSelected() ? 30 : 0);
            totalLabel.setText("Total fee: " + total + " TL");
        };

        workshopCombo.addActionListener(e -> updateFee.run());
        kitCheck.addActionListener(e -> updateFee.run());

        // Confirm butonu
        confirmBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            int idx = workshopCombo.getSelectedIndex();

            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }
            if (idx == -1) {
                warningLabel.setText("Select a workshop.");
                return;
            }
            if (!morningRadio.isSelected() && !afternoonRadio.isSelected()) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText("");
            int total = fees[idx] + (kitCheck.isSelected() ? 30 : 0);
            String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
            String kit = kitCheck.isSelected() ? "Yes" : "No";

            summaryArea.setText(
                    "Name: " + name + "\n" +
                    "Workshop: " + workshopNames[idx] + "\n" +
                    "Session: " + session + "\n" +
                    "Materials kit: " + kit + "\n" +
                    "Total fee: " + total + " TL"
            );
        });

        
        clearBtn.addActionListener(e -> {
            nameField.setText("");
            workshopCombo.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitCheck.setSelected(false);
            warningLabel.setText("");
            summaryArea.setText("");
            totalLabel.setText("Total fee: 0 TL");
        });

      
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(workshopLabel);
        frame.add(workshopCombo);
        frame.add(sessionLabel);
        frame.add(morningRadio);
        frame.add(afternoonRadio);
        frame.add(materialsLabel);
        frame.add(kitCheck);
        frame.add(totalLabel);
        frame.add(confirmBtn);
        frame.add(clearBtn);
        frame.add(summaryLabel);
        frame.add(summaryArea);
        frame.add(warningLabel);

        frame.setVisible(true);
    }
}