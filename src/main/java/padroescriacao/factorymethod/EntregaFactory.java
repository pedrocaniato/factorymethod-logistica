package padroescriacao.factorymethod; // Ajustado aqui

public class EntregaFactory {

    public static IEntrega obterEntrega(String tipo) {
        Object objeto = null;
        try {
            // Aqui você também precisa colocar o caminho completo do pacote
            Class<?> classe = Class.forName("padroescriacao.factorymethod.Entrega" + tipo);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            return null;
        }
        if (!(objeto instanceof IEntrega)) {
            return null;
        }
        return (IEntrega) objeto;
    }
}