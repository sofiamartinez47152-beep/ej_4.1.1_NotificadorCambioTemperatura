//Contrato común: cualquier dispositivo que quiera recibir avisos debe implementar esta interfaz y tener su propio metodo actualizar().
public interface ObservadorTemperatura{
    void actualizar(double temperatura);
}