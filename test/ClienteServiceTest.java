
import org.junit.Test;
import static org.junit.Assert.*;
import service.ClienteService;

public class ClienteServiceTest {

    ClienteService service = new ClienteService();

    @Test
    public void testarContatoValido() {
        assertTrue(service.validarContato("(48) 99999-9999"));
    }

    @Test
    public void testarContatoInvalido() {
        assertFalse(service.validarContato("123"));
    }

    @Test
    public void testarEnderecoValido() {
        assertTrue(service.validarEndereco(
                "88780-000", "SC", "Imbituba", "Rua A"));
    }

    @Test
    public void testarEnderecoInvalido() {
        assertFalse(service.validarEndereco(
                "123", "SC", "Imbituba", "Rua A"));
    }
}
