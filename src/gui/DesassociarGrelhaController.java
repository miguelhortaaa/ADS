package gui;

import java.util.logging.Level;
import java.util.logging.Logger;
import domain.api.IDesassociarGrelhaHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.FuncionarioNaoAssociadoException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class DesassociarGrelhaController extends LoggedController {
    private static Logger LOGGER = Logger.getLogger(DesassociarGrelhaController.class.getName());
    private IDesassociarGrelhaHandler handler;

    @FXML private TextField designacaoGrelha;

    @Override
    public void ready() {
        handler = servicos.getDesassociarGrelhaHandler();
    }

    @FXML protected void desassociarGrelha(ActionEvent event) {
        try {
            handler.desassociarGrelha(designacaoGrelha.getText(), info -> {
                Utils.showInfo("Notificação de Desassociação", "Processo de desassociação para grelha: " + info);
            });
            Utils.showInfo("Sucesso", "Grelha desassociada com sucesso");
            LoggedController.openWindow(servicos, "Main Menu", "mainmenu.fxml");
            Utils.closeWindow(designacaoGrelha.getScene());
        } catch (FuncionarioNaoAssociadoException e) {
            Utils.showError("Erro de Desassociação", e.getMessage());
            LOGGER.log(Level.WARNING, "Tentativa de desassociar grelha à qual o funcionário não está associado: " + designacaoGrelha.getText(), e);
        } catch (DoesNotExistException e) {
            Utils.showError("Erro de Desassociação", "Grelha não encontrada: " + designacaoGrelha.getText());
            LOGGER.log(Level.SEVERE, "Grelha não encontrada: " + designacaoGrelha.getText(), e);
        } catch (Exception e) {
            Utils.showError("Erro Inesperado", "Ocorreu um erro inesperado ao tentar desassociar a grelha.");
            LOGGER.log(Level.SEVERE, "Erro inesperado ao desassociar grelha: " + designacaoGrelha.getText(), e);
        }
    }
}
