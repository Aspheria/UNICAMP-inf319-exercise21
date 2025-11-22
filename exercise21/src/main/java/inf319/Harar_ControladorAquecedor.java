package inf319;

/**
 * Esta classe implementa a interface ControladorAquecedor
 * para o hardware específico da cafeteira Harar.
 */ 
public class Harar_ControladorAquecedor implements ControladorAquecedor {
    
    private Hardware hardware;

    public Harar_ControladorAquecedor(Hardware oHardware) {
        hardware = oHardware;
    }

    public void ligaAquecedor() {
        hardware.atuElementoAquecedor(EstadoHardware.aquecedorLigado);
    }

    public void desligaAquecedor() {
        hardware.atuElementoAquecedor(EstadoHardware.aquecedorDesligado);
    }

    public EstadoHardware estadoAquecedor() {
        return hardware.leEstadoAquecedor();
    }
}
