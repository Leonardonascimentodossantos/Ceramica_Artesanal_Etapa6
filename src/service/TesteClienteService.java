package service;

public class TesteClienteService {

    public static void main(String[] args) {

        ClienteService service = new ClienteService();

        verificar("Contato válido",
                service.validarContato("(48) 99999-9999"));

        verificar("Contato inválido",
                !service.validarContato("123"));

        verificar("Endereço válido",
                service.validarEndereco(
                        "88780-000", "SC", "Imbituba", "Rua A"));

        verificar("Endereço inválido",
                !service.validarEndereco(
                        "123", "SC", "Imbituba", "Rua A"));
    }

    private static void verificar(String descricao, boolean resultado) {
        if (resultado) {
            System.out.println("[OK] " + descricao);
        } else {
            throw new AssertionError("[FALHOU] " + descricao);
        }
    }
}
