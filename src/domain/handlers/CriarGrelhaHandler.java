package domain.handlers;

import domain.api.ICriarGrelhaHandler;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.NonUniqueException;
import domain.core.lugares.CatalogoGrelhas;
import domain.core.lugares.CatalogoTiposDeLugar;
import domain.core.lugares.Grelha;
import domain.core.lugares.TipoDeLugar;
import java.util.Optional;

public class CriarGrelhaHandler implements ICriarGrelhaHandler {
    private CatalogoGrelhas catGrelhas;
    private CatalogoTiposDeLugar catTipos;
    private Grelha grelhaAtual;
    
    public CriarGrelhaHandler(CatalogoGrelhas catGrelhas, CatalogoTiposDeLugar catTipos) {
        this.catGrelhas = catGrelhas;
        this.catTipos = catTipos;
    }

    @Override
    public void iniciarGrelha(String desig, double ind) throws NonUniqueException {
        if (catGrelhas.getGrelha(desig).isPresent()) {
            throw new NonUniqueException("Já existe uma grelha com a designação " + desig);
        }
        this.grelhaAtual = new Grelha(desig, ind);
    }

    @Override
    public Optional<String> indicarDimensao(int alt, int larg) {
        Optional<TipoDeLugar> tipoPadrao = catTipos.getPadrao();
        grelhaAtual.criarLugares(alt, larg, tipoPadrao);
        return tipoPadrao.map(TipoDeLugar::getDesig);
    }

    @Override
    public void indicarTipoPadrao(String tip) throws DoesNotExistException {
        TipoDeLugar tipo = catTipos.getTipo(tip)
            .orElseThrow(() -> new DoesNotExistException("Tipo de lugar não existe"));
        grelhaAtual.definirTipoPadrao(tipo);
    }

    @Override
    public void indicarTipoLugar(int i, int j, String tip) throws DoesNotExistException {
        TipoDeLugar tipo = catTipos.getTipo(tip)
            .orElseThrow(() -> new DoesNotExistException("Tipo de lugar não existe"));
        grelhaAtual.definirTipoLugar(i, j, tipo);
    }

    @Override
    public void terminar() {
        catGrelhas.adicionarGrelha(grelhaAtual);
        this.grelhaAtual = null;
    }
}