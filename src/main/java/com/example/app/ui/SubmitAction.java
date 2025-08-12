package com.example.app.ui;

import com.example.app.service.ValidationService;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class SubmitAction extends AbstractAction {
    private final FormPanel formPanel;

    public SubmitAction(FormPanel formPanel) {
        super("Enviar");
        this.formPanel = formPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Obtendo os dados do formulário
        String name = formPanel.getName();
        String email = formPanel.getEmail();
        String message = formPanel.getMessage();

        // Validando os campos
        if (!ValidationService.isValidName(name)) {
            formPanel.showErrorMessage("Nome inválido");
        } else if (!ValidationService.isValidEmail(email)) {
            formPanel.showErrorMessage("E-mail inválido");
        } else if (!ValidationService.isValidMessage(message)) {
            formPanel.showErrorMessage("Mensagem inválida");
        } else {
            // Processar o envio
            formPanel.showSuccessMessage("Mensagem enviada com sucesso!");
            formPanel.clearForm();  // Limpa o formulário após o envio
        }
    }
}
