//obs: void não tem retorno

import java.util.ArrayList;
import java.util.List;

public class SistemaMonitoramento {
    private List<Sensor> sensoresValidos;
    private List<ErroSensor> sensoresComErro;

    public SistemaMonitoramento() {
        this.sensoresValidos = new ArrayList<>();
        this.sensoresComErro = new ArrayList<>();
    }


    public void processarSensores(List<Sensor> sensor, List<List<Double>> dados) {
        for (int i = 0; i < sensor.size(); i++) {
            Sensor auxSensor = sensor.get(i);
            List<Double> leitura = dados.get(i);

            try {
                auxSensor.registrarLeituras(leitura);
                sensoresValidos.add(auxSensor);
            }
            //multi catch - faz a união
            catch (LeituraInvalidaException | IllegalArgumentException e) {
               sensoresComErro.add(new ErroSensor(auxSensor.getId(), e.getMessage()));
            }


        }
    }

    public void exibirRelatorio (){
        System.out.println("===== Sensores Válidos =====");
        for(Sensor aux : sensoresValidos) {
            System.out.println("Sensor: " + aux.getId());
        }
        System.out.println();
        System.out.println("===== Sensores com Erro =====");
        for(ErroSensor aux : sensoresComErro) {
            System.out.println("Sensor: " + aux.getIdSensor() + "--->" + aux.getMensagemErro());
        }
    }

}
