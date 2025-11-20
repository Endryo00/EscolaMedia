package com.example.escolamedia;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoNota1;

    @FXML
    private TextField campoNota2;

    @FXML
    private TextField campoNota3;

    @FXML
    private Label resultado;

    @FXML
    protected void calcularMedia() {

        try {
            String nome = campoNome.getText();
            double n1 = Double.parseDouble(campoNota1.getText());
            double n2 = Double.parseDouble(campoNota2.getText());
            double n3 = Double.parseDouble(campoNota3.getText());

            double media = (n1 + n2 + n3) / 3;

            String situacao;

            if (media >= 7) {
                situacao = "Aprovado";
            } else if (media >= 4) {
                situacao = "Recuperação";
            } else {
                situacao = "Reprovado";
            }

            resultado.setText("Aluno " + nome + " — média: " + String.format("%.1f", media) +
                    " — " + situacao + ".");

        } catch (NumberFormatException e) {
            resultado.setText("Digite apenas números nas notas!");
        }
    }
}