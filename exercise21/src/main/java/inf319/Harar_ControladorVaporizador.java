package inf319;

/**
 * Esta classe implementa a interface para o hardware do vaporizador da
 * cafeteira Harar.
 */
public class Harar_ControladorVaporizador implements ControladorVaporizador {
    
    private Hardware hardware;

    public Harar_ControladorVaporizador(Hardware oHardware) {
        hardware = oHardware;
        hardware.atuValvulaPressao(EstadoHardware.valvulaFechada);
    }
    
    public void inicia() {
    	    hardware.atuEstadoElementoEbulidor(EstadoHardware.ebulidorDesligado);
    		hardware.atuValvulaPressao(EstadoHardware.valvulaFechada);
    }

    public void jogaAgua() {
        hardware.atuEstadoElementoEbulidor(EstadoHardware.ebulidorLigado);
        hardware.atuValvulaPressao(EstadoHardware.valvulaFechada);
    }

    public void naoJogaAgua() {
        hardware.atuEstadoElementoEbulidor(
                EstadoHardware.ebulidorDesligado);
        hardware.atuValvulaPressao(EstadoHardware.valvulaAberta);
    }

    public boolean temAgua() {
        return hardware.leEstadoEbulidor().equals(
                EstadoHardware.ebulidorNaoVazio);
    }
}
