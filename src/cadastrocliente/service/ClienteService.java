package cadastrocliente.service;
import java.util.List;
import java.util.ArrayList;
import cadastrocliente.dao.IClienteDAO;
import cadastrocliente.domain.Cliente;

public class ClienteService {

    private final IClienteDAO dao;

    public ClienteService(IClienteDAO dao) {
        this.dao = dao;
    }

    
    public String cadastrar(String nome,
                            String cpf,
                            String tel,
                            String end,
                            String numero,
                            String cidade,
                            String estado) {

        if (nome == null || nome.trim().isEmpty()) {
            return "Nome obrigatório.";
        }

        if (cpf == null || cpf.trim().isEmpty()) {
            return "CPF obrigatório.";
        }

        if (tel == null || tel.trim().isEmpty()) {
            return "Telefone obrigatório.";
        }

        if (end == null || end.trim().isEmpty()) {
            return "Endereço obrigatório.";
        }

        if (numero == null || numero.trim().isEmpty()) {
            return "Número obrigatório.";
        }

        if (cidade == null || cidade.trim().isEmpty()) {
            return "Cidade obrigatória.";
        }

        if (estado == null || estado.trim().isEmpty()) {
            return "Estado obrigatório.";
        }

        Cliente cliente = new Cliente(
                nome.trim(),
                cpf.trim(),
                tel.trim(),
                end.trim(),
                numero.trim(),
                cidade.trim(),
                estado.trim()
        );

        boolean sucesso = dao.cadastrar(cliente);

        return sucesso
                ? "Cliente cadastrado com sucesso!"
                : "CPF já cadastrado!";
    }

    public String consultar(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            return "CPF inválido.";
        }

        Cliente cliente = dao.consultar(cpf.trim());

        if (cliente == null) {
            return "Cliente não encontrado.";
    }   
        
    return """
           Cliente encontrado:
           
           Nome: """ + cliente.getNome() + "\n"
                + "CPF: " + cliente.getCpf();
    }

    public List<Cliente> buscarTodos() {
        return new ArrayList<>(dao.buscarTodos());
    }
    
    public Cliente consultarCliente(String cpf) {
    if (cpf == null || cpf.trim().isEmpty()) {
        return null;
    }
    return dao.consultar(cpf.trim());
    }
    
    public boolean remover(String cpf) {
    if (cpf == null || cpf.trim().isEmpty()) {
        return false;
    }

    Cliente cliente = dao.consultar(cpf.trim());

    if (cliente == null) {
        return false;
    }

    dao.excluir(cpf.trim());
    return true;
}
    
    public String atualizar(String nome,
                        String cpf,
                        String tel,
                        String end,
                        String numero,
                        String cidade,
                        String estado) {

    if (nome == null || nome.trim().isEmpty()) return "Nome obrigatório.";
    if (cpf == null || cpf.trim().isEmpty()) return "CPF obrigatório.";
    if (tel == null || tel.trim().isEmpty()) return "Telefone obrigatório.";
    if (end == null || end.trim().isEmpty()) return "Endereço obrigatório.";
    if (numero == null || numero.trim().isEmpty()) return "Número obrigatório.";
    if (cidade == null || cidade.trim().isEmpty()) return "Cidade obrigatória.";
    if (estado == null || estado.trim().isEmpty()) return "Estado obrigatório.";

    Cliente existente = dao.consultar(cpf.trim());
    if (existente == null) {
        return "Cliente não encontrado para atualização.";
    }

    Cliente atualizado = new Cliente(
            nome.trim(),
            cpf.trim(),
            tel.trim(),
            end.trim(),
            numero.trim(),
            cidade.trim(),
            estado.trim()
    );

    dao.alterar(atualizado);

    return "Cliente atualizado com sucesso!";
}

}
