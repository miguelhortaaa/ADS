package domain.handlers;

import domain.api.IAssociarGrelhaHandler;
import domain.api.INotificacaoReceiver;
import domain.core.lugares.CatalogoGrelhas;
import domain.core.lugares.Grelha;
import domain.core.utilizadores.Funcionario;
import domain.api.exceptions.DoesNotExistException;
import java.util.Optional;
import domain.api.exceptions.FuncionarioNaoAssociadoException;
import domain.api.exceptions.FuncionarioJaAssociadoException;

public class AssociarGrelhaHandler implements IAssociarGrelhaHandler {
    private Funcionario funcionario;
    private CatalogoGrelhas catGrelhas;
    
    public AssociarGrelhaHandler(Funcionario funcionario, CatalogoGrelhas catGrelhas) {
        this.funcionario = funcionario;
        this.catGrelhas = catGrelhas;
    }

    @Override
    public void associarGrelha(String desig, INotificacaoReceiver c)
            throws DoesNotExistException, FuncionarioJaAssociadoException {
        Optional<Grelha> grelhaOpt = catGrelhas.getGrelha(desig);
        if (!grelhaOpt.isPresent()) {
            throw new DoesNotExistException("Grelha com designação " + desig + " não existe");
        }
        funcionario.associarGrelha(grelhaOpt.get(), c);
    }


}