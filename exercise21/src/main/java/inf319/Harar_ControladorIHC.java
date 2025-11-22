package inf319;

/**
 * Esta classe implementa a interface ControladorIHC para
 * o hardware da cafeteira Harar.
 */
public class Harar_ControladorIHC implements ControladorIHC {
    
    private Hardware hardware;

    public Harar_ControladorIHC(Hardware oHardware) {
        hardware = oHardware;
    }

    public void indicaFim() {
        hardware.atuLuzIndicadora(EstadoHardware.indicadoraLigada);
    }

    public void indicaPronto() {
        hardware.atuLuzIndicadora(EstadoHardware.indicadoraDesligada);
    }

    public void indicaCoacao() { hardware.atuLuzIndicadora(EstadoHardware.indicadoraCoacao); }

    public boolean checaInicio() {
        return hardware.leEstadoInterruptor().equals(
                EstadoHardware.interruptorPressionado);
    }
}
