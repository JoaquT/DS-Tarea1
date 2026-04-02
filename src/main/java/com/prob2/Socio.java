package com.prob2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Socio {
    private int id;
    public Map<Integer, Integer> clientesMap = new HashMap<>(); //<numerocliente,totalcompras>
    private ArrayList<Terminal> terminales = new ArrayList<Terminal>();

    public Socio(){}

    public Socio(int id){
        this.id = id;
    }
    public void addterminal(int idterminal){
        terminales.add(new Terminal(idterminal));
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        
        if (o == null || getClass() != o.getClass()) return false;
        
        Socio socio2 = (Socio) o;
        return id == socio2.id; 

    }
    public int mostrarmejorcliente() {
    if (clientesMap.isEmpty()) return -1; 

    int mejorcliente = -1;
    int maxCompras = -1;

    for (Map.Entry<Integer, Integer> entry : clientesMap.entrySet()) {
        int idClienteActual = entry.getKey();
        int comprasActuales = entry.getValue();

        if (comprasActuales > maxCompras || (comprasActuales == maxCompras && idClienteActual < mejorcliente)) {
            maxCompras = comprasActuales;
            mejorcliente = idClienteActual;
        }
    }
    return mejorcliente;
}
    public int getId(){
        return id;
    }
}
