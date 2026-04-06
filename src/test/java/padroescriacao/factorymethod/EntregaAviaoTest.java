package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaAviaoTest {

    @Test
    void deveExecutarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Aviao");
        assertEquals("Entrega Aérea (Avião) em rota internacional.", entrega.executar());
    }

    @Test
    void deveCancelarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Aviao");
        assertEquals("Entrega Aérea cancelada no terminal de carga.", entrega.cancelar());
    }
}