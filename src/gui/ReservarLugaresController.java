package gui;

import java.time.LocalTime;
import java.util.logging.Level;
import java.util.logging.Logger;

import domain.api.IReservarLugarHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.LugarJaSelecionadoException;
import domain.api.wrappers.Combinacao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;

public class ReservarLugaresController extends LoggedController {
	private static Logger LOGGER = Logger.getLogger(ReservarLugaresController.class.getName());

	private IReservarLugarHandler handler;

	@FXML private TitledPane p1;
	@FXML private TitledPane p2;
	@FXML private TitledPane p3;
	@FXML private TitledPane p4;
	@FXML private TitledPane p5;

	@FXML private TextField cliente;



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
		handler = servicos.getReservarLugarHandler();
		if (servicos.isClienteFinal()) {
			closePane(p1);
			openPane(p2);
		}
	}

	@FXML protected void indicaCliente(ActionEvent event) {

		try {
			handler.indicarCliente(cliente.getText());
			closePane(p1);
			openPane(p2);
		} catch (DoesNotExistException e) {
			Utils.showError("Username inválido.", "Esse cliente não existe");
			LOGGER.log(Level.SEVERE, "Cliente não existe", e);
		}

	}

	@FXML private DatePicker data;
	@FXML private TextField hora;

	private Iterable<Combinacao> combs;

	@FXML protected void indicaDataHora (ActionEvent event) {
		try {
			LocalTime horaMin = LocalTime.parse(hora.getText());
			combs = handler.indicarDataHora(data.getValue(), horaMin);

			lugaresEscolhidosList.clear();
			lugaresEscolhidos.refresh();

			hora.setText(""); 
			closePane(p2);
			openPane(p3);
			ObservableList<Combinacao> l = FXCollections.observableArrayList();
			if (combs != null) {
				for (Combinacao c : combs) {
					l.add(c);
				}
			}
			this.combinacoes.setItems(l);
			if (l.isEmpty()) {
				Utils.showInfo("Sem Lugares", "Não há combinações de grelha/tipo de lugar disponíveis para esta data e hora.");
			}

		} catch (java.time.format.DateTimeParseException e) {
			Utils.showError("Formato de Hora Inválido", "Por favor, insira a hora no formato HH:mm (ex: 17:00).");
			LOGGER.log(Level.WARNING, "Formato de hora inválido: " + hora.getText(), e);
		} catch (Exception e) {
			Utils.showError("Erro ao indicar Data/Hora", "Ocorreu um erro: " + e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro em indicaDataHora", e);
		}
	}

	@FXML private ChoiceBox<Combinacao> combinacoes;
	@FXML private ListView<String> lugaresEscolhidos;
	ObservableList<String> lugaresEscolhidosList = FXCollections.observableArrayList();

	@FXML protected void escolheLugar(ActionEvent event) {
		lugaresEscolhidos.setItems(lugaresEscolhidosList);
		Combinacao escolhida = combinacoes.getValue();
		if (escolhida == null) {
			Utils.showError("Seleção Inválida", "Por favor, selecione uma combinação de grelha e tipo de lugar.");
			return;
		}

		try {
			String lugar = handler.indicarCombinacao(escolhida.getGrelha(), escolhida.getTipoDeLugar());
			lugaresEscolhidosList.add(lugar);
			lugaresEscolhidos.refresh();
		} catch (DoesNotExistException e) {
			Utils.showError("Lugar Indisponível", e.getMessage());
			LOGGER.log(Level.WARNING, "Tentativa de adicionar lugar: " + e.getMessage(), e);
		} catch (LugarJaSelecionadoException e) {
			Utils.showError("Lugar Repetido", e.getMessage());
			LOGGER.log(Level.INFO, "Tentativa de adicionar lugar já selecionado: " + e.getMessage());
		} catch (Exception e) {
			Utils.showError("Erro ao Adicionar Lugar", "Ocorreu um erro inesperado: " + e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro inesperado em escolheLugar: " + e.getMessage(), e);
		}
	}

	@FXML protected void terminaLugares(ActionEvent event) {
		if (lugaresEscolhidosList.isEmpty()) {
			Utils.showError("Nenhum Lugar Selecionado", "Por favor, adicione pelo menos um lugar antes de prosseguir.");
			return;
		}
		handler.terminarLugares();
		closePane(p3);
		openPane(p4);
	}

	@FXML protected void repeteLugares(ActionEvent event) {
		lugaresEscolhidosList.clear();
		lugaresEscolhidos.refresh();
		closePane(p3);
		openPane(p2);
	}


	@FXML private TextField cc;
	@FXML private TextField ccv2;
	@FXML private TextField mm;
	@FXML private TextField aa;

	@FXML protected void validar(ActionEvent event) {
		try {
			String numCC = cc.getText();
			String strCcv2 = ccv2.getText();
			String strMm = mm.getText();
			String strAa = aa.getText();

			if (numCC.isEmpty() || strCcv2.isEmpty() || strMm.isEmpty() || strAa.isEmpty()) {
				Utils.showError("Campos Vazios", "Todos os campos do cartão de crédito devem ser preenchidos.");
				return;
			}

			int iccv2 = Integer.parseInt(strCcv2);
			int imm = Integer.parseInt(strMm);
			int iaa = Integer.parseInt(strAa);

			double valor = handler.indicarCC(numCC, iccv2, imm, 2000 + iaa);

			closePane(p4);
			openPane(p5);

			valorAPagar.setText(String.format("%.2f€", valor));

		} catch (NumberFormatException e) {
			Utils.showError("Formato Inválido", "Os campos CCV2, Mês e Ano devem ser números.");
			LOGGER.log(Level.WARNING, "Erro de formato nos dados do cartão de crédito.", e);
		} catch (Exception e) {
			Utils.showError("Erro na Validação do Cartão", "Validação do cartão de crédito falhou: " + e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro ao validar CC: " + e.getMessage(), e);
		}

	}

	@FXML private Label valorAPagar;


	@FXML protected void confirmar(ActionEvent event) {
		try {
			String codigo = handler.confirmarReserva();
			Utils.showInfo("Reserva Efetuada", "Reserva confirmada com sucesso.\nCódigo: " + codigo);
			LOGGER.log(Level.INFO, "Reserva concluída: " + codigo);
			LoggedController.openWindow(servicos, "Main Menu", "mainmenu.fxml");
			Utils.closeWindow(valorAPagar.getScene());
		} catch (Exception e) {
			Utils.showError("Erro ao Confirmar Reserva", "Ocorreu um erro ao confirmar a reserva: " + e.getMessage());
			LOGGER.log(Level.SEVERE, "Erro ao confirmar reserva: " + e.getMessage(), e);
		}
	}

}
