package padroescriacao.factorymethod;

public class EntregaDrone implements IEntrega {

    @Override
    public String executar() {
        return "Entrega via Drone finalizada no endereço local.";
    }

    @Override
    public String cancelar() {
        return "Entrega via Drone abortada por bateria baixa.";
    }
}