package principal;
import controlador.ControladorGit;
import vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {

        ControladorGit controlador = new ControladorGit();

        VentanaPrincipal ventana = new VentanaPrincipal(controlador);

        ventana.setVisible(true);

    }

}