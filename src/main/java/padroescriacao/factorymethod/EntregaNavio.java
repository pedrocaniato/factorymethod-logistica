package padroescriacao.factorymethod;

public class EntregaNavio implements IEntrega {

    @Override
    public String executar() {
        return "Entrega Marítima (Navio) despachada.";
    }

    @Override
    public String cancelar() {
        return "Entrega Marítima cancelada por condições climáticas.";
    }
}