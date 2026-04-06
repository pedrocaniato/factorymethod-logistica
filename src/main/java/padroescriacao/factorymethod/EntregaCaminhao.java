package padroescriacao.factorymethod;

public class EntregaCaminhao implements IEntrega {

    @Override
    public String executar() {
        return "Entrega via Caminhão realizada com sucesso.";
    }

    @Override
    public String cancelar() {
        return "Entrega via Caminhão cancelada.";
    }
}