package com.prob2;

public class Terminal {
    private int idterminal;
    private Socio idSocio;

    public Terminal(int idterminal){
        this.idterminal = idterminal;
    }
    public Terminal(int idterminal,Socio idSocio){
        this.idterminal = idterminal;
        this.idSocio =idSocio;
    }
    public boolean compareTo(int idterminal2){
        if(idterminal==idterminal2){
            return true;
        }
        return false;
    }
    public void setSocio(Socio idSocio){
        this.idSocio = idSocio;
    }
    public Socio getSocio(){
        return idSocio;
    }
}
