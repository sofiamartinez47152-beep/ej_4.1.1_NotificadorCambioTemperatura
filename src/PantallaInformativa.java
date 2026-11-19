//Suscriptor concreto: implementa la interfaz para poder recibir notificaciones
public class PantallaInformativa implements ObservadorTemperatura{
    private String ubicacion;
    public PantallaInformativa(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    //Este metodo se ejecuta automáticamente cuando la estación llama a notificarSuscriptores()
    @Override
    public void actualizar(double temperatura) {
        System.out.println("-> Pantalla [" +ubicacion+ "] actualizada: " +temperatura+ " °C");
    }
}