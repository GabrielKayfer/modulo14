package cadastrocliente.dao;

import cadastrocliente.domain.Cliente;

import java.util.*;

public class ClienteMapDAO implements IClienteDAO {

    private final Map<String, Cliente> clientes;

    public ClienteMapDAO() {
        this.clientes = new HashMap<>();
    }

    @Override
    public boolean cadastrar(Cliente cliente) {
        if (clientes.containsKey(cliente.getCpf())) {
            return false;
        }
        clientes.put(cliente.getCpf(), cliente);
        return true;
    }

    @Override
    public void excluir(String cpf) {
        clientes.remove(cpf);
    }

    @Override
    public void alterar(Cliente cliente) {
        if (clientes.containsKey(cliente.getCpf())) {
            clientes.put(cliente.getCpf(), cliente);
        }
    }

    @Override
    public Cliente consultar(String cpf) {
        return clientes.get(cpf);
    }

    @Override
    public Collection<Cliente> buscarTodos() {
        return clientes.values();
    }
}