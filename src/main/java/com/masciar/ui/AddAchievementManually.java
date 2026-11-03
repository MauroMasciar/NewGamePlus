package com.masciar.ui;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionListener;

public class AddAchievementManually extends JDialog {
    private JLabel lblGameName = new JLabel("Juego");
    private JComboBox<String> cbGame = new JComboBox<>();
    private JLabel lblAchiev = new JLabel("Descripción");
    private JTextField txtAchiev = new JTextField();
    private JButton btnAdd = new JButton("Añadir");

    public AddAchievementManually(MainWindow window, boolean modal) {
        super(window, true);
        setTitle("Añadir nueva hazaña");
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setBounds(100, 80, 400, 170);

        initComponents();

        pack();
    }

    public void cbGameAddItem(String value) {
        cbGame.addItem(value);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.ipadx = 1;
        gbc.ipady = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(lblGameName, gbc);
        gbc.gridx ++;
        panel.add(cbGame, gbc);
        gbc.gridx = 0;
        gbc.gridy ++;
        panel.add(lblAchiev, gbc);
        gbc.gridx ++;
        panel.add(txtAchiev, gbc);
        gbc.gridx = 0;
        gbc.gridy ++;
        gbc.gridwidth = 2;
        panel.add(btnAdd, gbc);
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(panel, gbc);
    }

    public void setBtnAddSetListener(ActionListener listener) {
        btnAdd.addActionListener(listener);
    }

    public String getGameName() {
        return cbGame.getSelectedItem().toString();
    }

    public String getDescription() {
        return txtAchiev.getText();
    }
}
