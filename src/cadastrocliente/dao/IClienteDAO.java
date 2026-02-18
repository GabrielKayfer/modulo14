package cadastrocliente.dao;

import cadastrocliente.domain.Cliente;
import java.util.Collection;

public interface IClienteDAO {

    boolean cadastrar(Cliente cliente);

    void excluir(String cpf);

    void alterar(Cliente cliente);

    Cliente consultar(String cpf);

    Collection<Cliente> buscarTodos();
}
