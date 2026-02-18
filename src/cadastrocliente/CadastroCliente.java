package cadastrocliente;

import cadastrocliente.dao.ClienteMapDAO;
import cadastrocliente.dao.IClienteDAO;
import cadastrocliente.service.ClienteService;

public class CadastroCliente {
    public static void main(String[] args) {
        IClienteDAO dao = new ClienteMapDAO();
        ClienteService service = new ClienteService(dao);

        new TelaPrincipal(service).setVisible(true);
    }
}