package br.com.engsoft.clinica;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaDeConsulta().setVisible(true));
    }
}
