public class Main {
    public static void main(String[] args) {
        //Creamos el notificador
        EstacionMeteorologica estacion = new EstacionMeteorologica();
        //Creamos los observadores por separado
        ObservadorTemperatura pantallaRecepcion = new PantallaInformativa("Recepción");
        ObservadorTemperatura pantallaPasillo = new PantallaInformativa("Pasillo Piso 2");
        ObservadorTemperatura panelAlerta = new PanelAlertaTermica(30.0);
        //Los conectamos: suscribimos los dispositivos a la estación
        estacion.suscribir(pantallaRecepcion);
        estacion.suscribir(pantallaPasillo);
        estacion.suscribir(panelAlerta);
        //Cambiamos la temperatura: se avisa automáticamente a los 3
        estacion.setTemperatura(24.5);
        //Cambiamos la temperatura superando los 30°C: se dispara la alerta térmica
        estacion.setTemperatura(32.0);
        //Desuscribimos una pantalla en tiempo de ejecución
        System.out.println("\nDesuscribiendo Pantalla [Pasillo Piso 2]...");
        estacion.desuscribir(pantallaPasillo);
        //Ahora solo reciben el aviso los 2 dispositivos restantes
        estacion.setTemperatura(21.0);
    }
}