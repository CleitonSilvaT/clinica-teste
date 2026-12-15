package br.com.engsoft.clinica;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TelaDeConsulta extends JFrame {

    private final CalculadoraDeConsulta calculadora = new CalculadoraDeConsulta();
    private final JComboBox<TipoConsulta> tipo = new JComboBox<>(TipoConsulta.values());
    private final JLabel valor = new JLabel("Valor: -");
    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public TelaDeConsulta() {
        super("EngSoft Clínica - Valor da consulta");
        JButton calcular = new JButton("Calcular");
        calcular.addActionListener(e -> calcular());

        JPanel campos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        campos.add(new JLabel("Tipo de consulta:"));
        campos.add(tipo);
        campos.add(calcular);

        valor.setFont(valor.getFont().deriveFont(Font.BOLD, 18f));
        valor.setBorder(BorderFactory.createEmptyBorder(0, 14, 14, 14));

        add(campos, BorderLayout.NORTH);
        add(valor, BorderLayout.CENTER);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    void calcular() {
        TipoConsulta selecionado = (TipoConsulta) tipo.getSelectedItem();
        valor.setText("Valor: " + moeda.format(calculadora.calcularValor(selecionado)));
    }

    void selecionar(TipoConsulta t) {
        tipo.setSelectedItem(t);
    }
}
