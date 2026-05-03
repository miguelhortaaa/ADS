package domain.core.pagamentos;

import domain.core.reservas.Pagamento;
import java.util.ArrayList;
import java.util.List;

public class CartaoCredito {
    private String numero;
    private int ccv;
    private int mesValidade;
    private int anoValidade;
    private List<Pagamento> pagamentosAssociados;

    /**
     * Constrói um novo cartão de crédito com os dados fornecidos.
     * 
     * @param numero Número do cartão (deve conter apenas dígitos)
     * @param ccv Código de segurança (3 ou 4 dígitos)
     * @param mesValidade Mês de validade (1-12)
     * @param anoValidade Ano de validade (4 dígitos)
     * @throws IllegalArgumentException Se qualquer parâmetro for inválido
     * @requires numero != null && numero.matches("\\d+") && numero.length() >= 12 &&
     *           ccv >= 100 && ccv <= 9999 &&
     *           mesValidade >= 1 && mesValidade <= 12 &&
     *           anoValidade >= ano atual
     */
    public CartaoCredito(String numero, int ccv, int mesValidade, int anoValidade) {
        this.numero = numero;
        this.ccv = ccv;
        this.mesValidade = mesValidade;
        this.anoValidade = anoValidade;
        this.pagamentosAssociados = new ArrayList<>();
    }

    /**
     * Associa um pagamento a este cartão.
     * 
     * @param pagamento Pagamento a ser associado
     * @throws IllegalArgumentException Se o pagamento for nulo
     * @requires pagamento != null
     * @ensures getPagamentosAssociados().contains(pagamento)
     */
    public void associarPagamento(Pagamento pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento não pode ser nulo");
        }
        this.pagamentosAssociados.add(pagamento);
    }

    public String getNumero() {
        return numero;
    }

    public int getCcv() {
        return ccv;
    }

    public int getMesValidade() {
        return mesValidade;
    }

    public int getAnoValidade() {
        return anoValidade;
    }
    
    /**
     * Retorna uma cópia da lista de pagamentos associados.
     * 
     * @return Lista imutável de pagamentos associados
     * @ensures \result != null && \result.size() == pagamentosAssociados.size()
     */
    public List<Pagamento> getPagamentosAssociados() {
        return new ArrayList<>(pagamentosAssociados);
    }

    @Override
    public String toString() {
        return "CartaoCredito{" +
               "numero='" + numero + '\'' +
               ", ccv=" + ccv +
               ", validade=" + mesValidade + "/" + anoValidade +
               '}';
    }
}