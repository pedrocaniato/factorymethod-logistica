package padroescriacao.factorymethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaDroneTest {

    @Test
    void deveExecutarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Drone");
        assertEquals("Entrega via Drone finalizada no endereço local.", entrega.executar());
    }

    @Test
    void deveCancelarEntrega() {
        IEntrega entrega = EntregaFactory.obterEntrega("Drone");
        assertEquals("Entrega via Drone abortada por bateria baixa.", entrega.cancelar());
    }
}