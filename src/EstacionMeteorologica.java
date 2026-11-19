import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica{
    //Lista genérica de suscriptores
    private List<ObservadorTemperatura> suscriptores;
    private double temperaturaActual;

    public EstacionMeteorologica(){
        //Inicializamos la lista vacía al crear la estación
        this.suscriptores = new ArrayList<>();
    }
    //Agrega un nuevo dispositivo a la lista de avisos (evitando duplicados)
    public void suscribir(ObservadorTemperatura suscriptor){
        if(!suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    //Saca un dispositivo de la lista para que deje de recibir avisos
    public void desuscribir(ObservadorTemperatura suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Recorre todos los dispositivos suscriptos y les envía la nueva temperatura
    public void notificarSuscriptores(){
        for(ObservadorTemperatura suscriptor : suscriptores){
            suscriptor.actualizar(temperaturaActual);
        }
    }
    //Lógica de negocio: cada vez que cambia el dato, avisa automáticamente
    public void setTemperatura(double nuevaTemperatura){
        this.temperaturaActual = nuevaTemperatura;
        System.out.println("\n[Estación Meteorológica] Nueva temperatura registrada: " +nuevaTemperatura+ " °C");
        notificarSuscriptores(); //Manda el aviso a toda la lista
    }
}