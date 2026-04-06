package padroescriacao.factorymethod;

public class EntregaAviao implements IEntrega {

    @Override
    public String executar() {
        return "Entrega Aérea (Avião) em rota internacional.";
    }

    @Override
    public String cancelar() {
        return "Entrega Aérea cancelada no terminal de carga.";
    }
}