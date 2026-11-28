package service;

public class ClienteService {

    // Valida o número de telefone do cliente
    public boolean validarContato(String numero) {

        if (numero == null) {
            return false;
        }

        numero = numero.replaceAll("[^0-9]", "");

        return numero.length() == 10 || numero.length() == 11;
    }

    // Valida os dados obrigatórios do endereço
    public boolean validarEndereco(String cep, String estado,
            String cidade, String rua) {

        if (cep == null || estado == null
                || cidade == null || rua == null) {
            return false;
        }

        if (cep.trim().isEmpty()
                || estado.trim().isEmpty()
                || cidade.trim().isEmpty()
                || rua.trim().isEmpty()) {
            return false;
        }

        cep = cep.replaceAll("\\D", "");

        if (cep.length() != 8) {
            return false;
        }

        if (estado.trim().length() != 2) {
            return false;
        }

        return true;
    }
}
