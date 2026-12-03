/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kendrickdescargadormanager;

/**
 *
 * @author kendr
 */
public class FDM {
    

    private static final int TOTAL_ARCHIVOS = 3;

    private final Listadescargas yo;
    private final Descargador[] descargadores=new Descargador[TOTAL_ARCHIVOS];

    
    
    
    
    
    private int contadorCompletadas=0;
    private int contadorTerminadas=0;
    private boolean enEjecucion=false;

    public FDM(Listadescargas yo) {
        this.yo=yo;
    }

    public synchronized boolean estaEnEjecucion() {
        return enEjecucion;
    }

    public synchronized void iniciarDescargas() {
        if (enEjecucion) {
            return;
        }
        enEjecucion=true;
        contadorCompletadas=0;
        contadorTerminadas=0;

        
        
        Thread[]hilos=new Thread[TOTAL_ARCHIVOS];
        
        for (int i=0;i<TOTAL_ARCHIVOS;i++) {
            descargadores[i]=new Descargador(i+1, this, yo);
            hilos[i]=new Thread(descargadores[i],"Descarga-"+(i+1));
        }
        for (int i=0;i<TOTAL_ARCHIVOS;i++) {
            hilos[i].start();
        }
    }

    public synchronized void cancelarTodas() {
        if (!enEjecucion) {
            return;
        }
        for (Descargador d:descargadores) {
            if (d!=null) {
                d.cancelar();
            }
        }
    }

    public synchronized void descargaTerminada(boolean completada) {
        contadorTerminadas++;
        if (completada) {
            contadorCompletadas++;
        }

        if (contadorTerminadas==TOTAL_ARCHIVOS) {
            enEjecucion=false;
            if (contadorCompletadas==TOTAL_ARCHIVOS) {
                yo.alFinalizarTodas();
            } else {
                yo.cebollar();
            }
        }
    }
    
}
