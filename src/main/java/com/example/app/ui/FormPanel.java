package com.example.app.ui;

import com.example.app.service.ValidationService;
import javax.swing.*;
import java.awt.*;

public class FormPanel extends JPanel {
    private final ValidationService validationService;
    private JTextField txtName;
    private JTextField txtEmail;
    private JTextArea txtMessage;
    private JButton btnEnviar;

    public FormPanel(ValidationService validationService) {
        this.validationService = validationService;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Criando o painel para os campos de texto
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(3, 2, 10, 10));

        // Nome
        formPanel.add(new JLabel("Nome:"));
        txtName = new JTextField(20);
        formPanel.add(txtName);

        // E-mail
        formPanel.add(new JLabel("E-mail:"));
        txtEmail = new JTextField(20);
        formPanel.add(txtEmail);

        // Mensagem
        formPanel.add(new JLabel("Mensagem:"));
        txtMessage = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(txtMessage);
        formPanel.add(scrollPane);

        // Adiciona o painel de formulário à parte central
        add(formPanel, BorderLayout.CENTER);

        // Botão Enviar
        btnEnviar = new JButton("Enviar");
        btnEnviar.setAction(new SubmitAction(this));
        add(btnEnviar, BorderLayout.SOUTH);
    }

    /** Recupera os dados do formulário */
    public String getName() {
        return txtName.getText();
    }

    public String getEmail() {
        return txtEmail.getText();
    }

    public String getMessage() {
        return txtMessage.getText();
    }

    /** Limpa os campos do formulário */
    public void clearForm() {
        txtName.setText("");
        txtEmail.setText("");
        txtMessage.setText("");
    }

    /** Exibe uma mensagem de erro */
    public void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    /** Exibe uma mensagem de sucesso */
    public void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    public void setOnSubmit(Object handleSubmit) {
    }

    public void prefillName(String s) {
    }
}
