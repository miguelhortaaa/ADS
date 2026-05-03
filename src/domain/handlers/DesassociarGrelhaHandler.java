package domain.handlers;

import domain.api.IDesassociarGrelhaHandler;
import domain.api.INotificacaoReceiver;
import domain.core.lugares.CatalogoGrelhas;
import domain.core.lugares.Grelha;
import domain.core.utilizadores.Funcionario;
import domain.api.exceptions.DoesNotExistException;
import domain.api.exceptions.FuncionarioNaoAssociadoException;
import java.util.Optional;

public class DesassociarGrelhaHandler implements IDesassociarGrelhaHandler {
    private Funcionario funcionario;
    private CatalogoGrelhas catGrelhas;

    public DesassociarGrelhaHandler(Funcionario funcionario, CatalogoGrelhas catGrelhas) {
        this.funcionario = funcionario;
        this.catGrelhas = catGrelhas;
    }

    @Override
    public void desassociarGrelha(String desig, INotificacaoReceiver c) throws DoesNotExistException, FuncionarioNaoAssociadoException {
        Optional<Grelha> grelhaOpt = catGrelhas.getGrelha(desig);
        if (!grelhaOpt.isPresent()) {
            throw new DoesNotExistException("Grelha com designação " + desig + " não existe");
        }
        funcionario.desassociarGrelha(grelhaOpt.get(), c);
    }
}