package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import javax.swing.*;

public class Fortochka extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JPanel painAria;
    private DrawPanel dp;

    public Fortochka() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);
        dp = new DrawPanel();
        painAria.add(dp);
    }

    public static void main(String[] args) {
        Fortochka dialog = new Fortochka();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}
