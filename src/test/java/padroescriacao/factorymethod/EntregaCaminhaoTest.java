package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaCaminhaoTest {

    @Test
    void deveExecutarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Caminhao");
        assertEquals("Entrega via Caminhão realizada com sucesso.", entrega.executar());
    }

    @Test
    void deveCancelarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Caminhao");
        assertEquals("Entrega via Caminhão cancelada.", entrega.cancelar());
    }
}