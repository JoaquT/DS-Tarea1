package com.prob2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
public class InputGenerator {
    public Random rm = new Random();
    public Map<Integer, Socio> sociosMap = new HashMap<>();
    public ArrayList<Terminal>terminales = new ArrayList<>();
    public int N,M,S;
    ArrayList<Integer>totalterminales = new ArrayList<>();
    public void generator(){
        N = 1 + rm.nextInt(50);
        M = 1 + rm.nextInt(50);
        S = 1 + rm.nextInt(100);
        System.out.println("Variables de entrada");
        System.out.println(N+" "+M+" "+S);
        for(int i = 0;i < 2000; i++) totalterminales.add(i+1);
    }
    public int elegirterminal() {
    int i = rm.nextInt(totalterminales.size());
    int ultimoIndice = totalterminales.size() - 1;
    
    int terminalSeleccionada = totalterminales.get(i);
    
    totalterminales.set(i, totalterminales.get(ultimoIndice));
    
    totalterminales.remove(ultimoIndice);
    
    return terminalSeleccionada;
}
    public void generarsocio_terminal() {
    System.out.println("Generando socio y terminal respectiva:");
    for (int i = 0; i < M; i++) {
        int numeroterminal = elegirterminal();
        int idSocio = 1 + rm.nextInt(N);

        Socio socio = sociosMap.computeIfAbsent(idSocio, id -> new Socio(id));
        
        Terminal nuevoterminal = new Terminal(numeroterminal);
        socio.addterminal(numeroterminal);
        nuevoterminal.setSocio(socio);
        
        terminales.add(nuevoterminal);
        System.out.println(idSocio+ " "+numeroterminal);
    }

    }
    public void generar_transaccion() {
    System.out.println("Generando transacciones:");
    for (int i = 0; i < S; i++) {
        int c = 1 + rm.nextInt(200); 
                Terminal t = terminales.get(rm.nextInt(terminales.size()));
        Socio s = t.getSocio();
        
        s.clientesMap.merge(c, 1, Integer::sum);
        
        System.out.println("Cliente " + c + " compró en Socio " + s.getId());
    }
}
    public void mostrarsocio_cliente() {
    System.out.println("----------SALIDA-------");
    for (int i = 1; i <= N; i++) {
        Socio s = sociosMap.get(i);
        if (s == null) {
            System.out.println(i + " -1");
        } else {
            System.out.println(s.getId() + " " + s.mostrarmejorcliente());
        }
    }
}

}
