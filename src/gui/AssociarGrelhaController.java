package gui;

import java.util.logging.Level;
import java.util.logging.Logger;
import domain.api.IAssociarGrelhaHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.FuncionarioJaAssociadoException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AssociarGrelhaController extends LoggedController {
    private static Logger LOGGER = Logger.getLogger(AssociarGrelhaController.class.getName());
    private IAssociarGrelhaHandler handler;

    @FXML private TextField designacaoGrelha;

    @Override
    public void ready() {
        handler = servicos.getAssociarGrelhaHandler();
    }

    @FXML protected void associarGrelha(ActionEvent event) {
        try {
            handler.associarGrelha(designacaoGrelha.getText(), info -> {
                Utils.showInfo("Notificação", "Você foi associado à grelha: " + info + ". As notificações de reserva para esta grelha serão apresentadas.");
            });
            Utils.showInfo("Sucesso", "Grelha associada com sucesso");
            LoggedController.openWindow(servicos, "Main Menu", "mainmenu.fxml");
            Utils.closeWindow(designacaoGrelha.getScene());
        } catch (FuncionarioJaAssociadoException e) {
            Utils.showError("Erro de Associação", e.getMessage());
            LOGGER.log(Level.WARNING, "Tentativa de associar grelha já associada: " + designacaoGrelha.getText(), e);
        } catch (DoesNotExistException e) {
            Utils.showError("Erro de Associação", "Grelha não encontrada: " + designacaoGrelha.getText());
            LOGGER.log(Level.SEVERE, "Grelha não encontrada: " + designacaoGrelha.getText(), e);
        } catch (Exception e) {
            Utils.showError("Erro Inesperado", "Ocorreu um erro inesperado ao tentar associar a grelha.");
            LOGGER.log(Level.SEVERE, "Erro inesperado ao associar grelha: " + designacaoGrelha.getText(), e);
        }
    }
}
