package gui;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import domain.api.ICriarGrelhaHandler;
import domain.api.exceptions.DoesNotExistException;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;

public class CriarGrelhaController extends LoggedController {
	private static Logger LOGGER = Logger.getLogger(CriarGrelhaController.class.getName());
	
	@FXML private TitledPane p1;
	@FXML private TitledPane p2;
	@FXML private TitledPane p3;
	@FXML private TitledPane p4;
	
	@FXML private TextField nome;
	@FXML private TextField indice;
	private ICriarGrelhaHandler handler;
	
	private void openPane(TitledPane p) {
		p.setCollapsible(true);
		p.setExpanded(true);
		p.setCollapsible(false);
	}
	
	private void closePane(TitledPane p) {
		p.setCollapsible(true);
		p.setExpanded(false);
		p.setCollapsible(false);
	}
	
	@Override
	public void ready() {
		handler = servicos.getCriarGrelhaHandler();
	}
	
	@FXML protected void iniciaGrelha(ActionEvent event) {
		double ind = Double.parseDouble(indice.getText());


		try {
			handler.iniciarGrelha(nome.getText(), ind);
			LOGGER.log(Level.INFO, "Grelha " + nome.getText() + " criada");
			
			closePane(p1);
			openPane(p2);
			
		} catch (Exception e) {
			Utils.showError("Erro ao criar grelha", "Nome da Grelha já existe.");
			LOGGER.log(Level.SEVERE, "Grelha " + nome.getText() + " já existe", e);
		}
		
	}
	
	@FXML private TextField altura;
	@FXML private TextField largura;
	
	@FXML protected void defineDimensoes(ActionEvent event) {
		int alt = Integer.parseInt(altura.getText());
		int lar = Integer.parseInt(largura.getText());
		
		Optional<String> tipoPadrao = handler.indicarDimensao(alt, lar);
		
		if (tipoPadrao.isPresent()) {
			closePane(p2);
			openPane(p4);
			setUpP4();
		} else {
			closePane(p2);
			openPane(p3);
			setUpP3();
			
		}
	}
	
	private void setUpP3() {
		this.tipoPadrao.setItems(FXCollections.observableArrayList("Lugar Normal", "Lugar VIP", "Lugar Love Seat", "Lugar Acessível"));
	}

	private void setUpP4() {
		this.tipoLugar.setItems(FXCollections.observableArrayList("Lugar Normal", "Lugar VIP", "Lugar Love Seat", "Lugar Acessível"));
	}

	@FXML private ChoiceBox<String> tipoPadrao;
	
	@FXML protected void defineLugarPadrao(ActionEvent event) {
		try {
			handler.indicarTipoPadrao(tipoPadrao.getValue());
			closePane(p3);
			openPane(p4);
			setUpP4();
		} catch (DoesNotExistException e) {
			Utils.showError("Erro ao definir tipo de lugar padrão", "Nome do tipo de lugar não existe.");
			LOGGER.log(Level.SEVERE, "Nome do tipo de lugar não existe.", e);
		}
	}
	
	
	@FXML private TextField linha;
	@FXML private TextField coluna;
	@FXML private ChoiceBox<String> tipoLugar;

	@FXML protected void define(ActionEvent event) {
		try {
			String linhaText = linha.getText();
			String colunaText = coluna.getText();

			if (linhaText == null || linhaText.trim().isEmpty()) {
				Utils.showError("Entrada Inválida", "O campo 'Linha' não pode estar vazio.");
				LOGGER.log(Level.WARNING, "Tentativa de definir lugar com linha vazia.");
				return;
			}

			if (colunaText == null || colunaText.trim().isEmpty()) {
				Utils.showError("Entrada Inválida", "O campo 'Coluna' não pode estar vazio.");
				LOGGER.log(Level.WARNING, "Tentativa de definir lugar com coluna vazia.");
				return;
			}

			int i = Integer.parseInt(linhaText);
			int j = Integer.parseInt(colunaText);

			String tipo = tipoLugar.getValue();
			if (tipo == null) {
				Utils.showError("Seleção Inválida", "Por favor, selecione um tipo de lugar.");
				LOGGER.log(Level.WARNING, "Tentativa de definir lugar sem tipo selecionado.");
				return;
			}
			handler.indicarTipoLugar(i, j, tipo);
			Utils.showInfo("Sucesso", "Lugar (" + i + "," + j + ") definido como '" + tipo + "'. Pode definir outro lugar ou terminar.");
			LOGGER.log(Level.INFO, "Lugar (" + i + "," + j + ") definido para o tipo: " + tipo);

			linha.clear();
			coluna.clear();
			tipoLugar.getSelectionModel().clearSelection();
			linha.requestFocus(); 

		} catch (NumberFormatException e) {
			Utils.showError("Erro de Formato", "Os valores para 'Linha' e 'Coluna' devem ser números inteiros válidos.");
			LOGGER.log(Level.SEVERE, "Erro de formato nos campos linha ou coluna.", e);
		} catch (DoesNotExistException e) {
			Utils.showError("Erro ao Definir Lugar", e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro ao definir tipo de lugar: " + e.getMessage(), e);
		} catch (Exception e) {
			Utils.showError("Erro Inesperado", "Ocorreu um erro inesperado ao tentar definir o lugar: " + e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro inesperado no método define.", e);
		}
	}


	@FXML protected void termina(ActionEvent event) {
		handler.terminar();
		LoggedController.openWindow(servicos, "Main Menu", "mainmenu.fxml");
		Utils.closeWindow(tipoLugar.getScene());
	}
}