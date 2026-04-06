package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaFactoryTest {

    @Test
    void deveRetornarExcecaoParaEntregaInexistente() {
        IEntrega entrega = EntregaFactory.obterEntrega("Foguete");
        assertNull(entrega);
    }

    @Test
    void deveRetornarExcecaoParaClasseInvalida() {
        IEntrega entrega = EntregaFactory.obterEntrega("Inexistente");
        assertNull(entrega);
    }
}