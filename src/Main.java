import java.lang.management.MonitorInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        List<Sensor> listaSensor = new ArrayList<>();
        List<List<Double>> dados = new ArrayList<>();

        //gera os sensores e os dados
        for (int i = 1; i <= 3; i++) {
            listaSensor.add(new Sensor(String.valueOf(i)));
            dados.add(gerar(i));
        }
        //faz o monitoramento dos dados
        SistemaMonitoramento sistema = new SistemaMonitoramento();
        sistema.processarSensores(listaSensor, dados);
        sistema.exibirRelatorio();
    }

    private static List<Double> gerar(int i) {
        Random rd = new Random();
        List<Double> lista = new ArrayList<>();
        int limite = 60;
        int total = 100;
        if (i == 2) {
            total = total / 2;
        } else if (i == 3) {
            limite = 70;
        }
        for (int j = 0; j < total; j++) {
            lista.add(rd.nextDouble(-limite, limite));
        }
        return lista;
    }
}
