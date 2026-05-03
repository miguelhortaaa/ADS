package gui;

import java.util.logging.Logger;
import domain.api.INotificacaoReceiver;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainMenuController extends LoggedController {
    private static Logger LOGGER = Logger.getLogger(MainMenuController.class.getName());

    @FXML private Button criarGrelhaButton;
    @FXML private Button associarGrelhaButton;
    @FXML private Button desassociarGrelhaButton;
    
    @FXML protected void criarGrelha(ActionEvent event) {
        LoggedController.openWindow(servicos, "Criar Grelha", "criar_grelha.fxml");
        Utils.closeWindow(criarGrelhaButton.getScene());
    }
    
    @FXML protected void reservarLugares(ActionEvent event) {
        LoggedController.openWindow(servicos, "Reservar Lugares", "reservar_lugares.fxml");
        Utils.closeWindow(criarGrelhaButton.getScene());
    }
    
    @FXML protected void concluirReserva(ActionEvent event) {
        LoggedController.openWindow(servicos, "Concluir Pagamento", "concluir_pagamento.fxml");
        Utils.closeWindow(criarGrelhaButton.getScene());
    }
    
    @FXML protected void associarGrelha(ActionEvent event) {
        LoggedController.openWindow(servicos, "Associar Grelha", "associar_grelha.fxml");
        Utils.closeWindow(criarGrelhaButton.getScene());
    }
    
    @FXML protected void desassociarGrelha(ActionEvent event) {
        LoggedController.openWindow(servicos, "Desassociar Grelha", "desassociar_grelha.fxml");
        Utils.closeWindow(criarGrelhaButton.getScene());
    }

    public void ready() {
        if (servicos.isClienteFinal()) {
            criarGrelhaButton.setDisable(true);
            associarGrelhaButton.setDisable(true);
            desassociarGrelhaButton.setDisable(true);
        }
        
        if (servicos.isAdministrador()) {
            associarGrelhaButton.setDisable(true);
            desassociarGrelhaButton.setDisable(true);
        }
        
        if (servicos.isFuncionario()) {
            criarGrelhaButton.setDisable(true);
            INotificacaoReceiver c = new INotificacaoReceiver() {
                @Override
                public void notificar(String infoLugar) {
                    Utils.showInfo("Notificação de reserva", infoLugar);
                }
            };
            try {
                servicos.getAssociarGrelhaHandler().associarGrelha("Sala 1", c);
                servicos.getAssociarGrelhaHandler().associarGrelha("Sala VIP", c);
            } catch (Exception e) {
                LOGGER.warning("Erro ao associar grelhas padrão: " + e.getMessage());
            }
        }
        
        LOGGER.info("Main menu ready");
    }
}