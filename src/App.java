import com.edu.uce.negocio.Pedido;
import com.edu.uce.negocio.PedidoService;

public class App {
    public static void main(String[] args) throws Exception {

        Pedido p1 = new Pedido("Josue Bailon", "PS5", 100, "jb@gmail.com", "09897955");

        PedidoService service = new PedidoService();

        service.registrar(p1);
    }
}
