//Otro suscriptor concreto: reacciona de forma distinta ante el mismo aviso
public class PanelAlertaTermica implements ObservadorTemperatura {
    private double umbralAlerta;

    public PanelAlertaTermica(double umbralAlerta){
        this.umbralAlerta = umbralAlerta;
    }
    //Recibe la misma temperatura, pero decide si mostrar una alerta o un estado normal
    @Override
    public void actualizar(double temperatura){
        if(temperatura >= umbralAlerta){
            System.out.println("-> [ALERTA TÉRMICA] Temperatura elevada detectada: " +temperatura+ " °C (Umbral: " +umbralAlerta+ " °C)");
        }else{
            System.out.println("-> [Panel Alerta] Temperatura dentro del rango normal: " +temperatura+ " °C");
        }
    }
}