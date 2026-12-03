/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kendrickdescargadormanager;

/**
 *
 * @author kendr
 */
import java.util.Random;

public class Descargador implements Runnable {
    
    private final int numeroArchivo;
    private final FDM ge;
    private final Listadescargas yo;
    private final Random locura=new Random();

    private volatile boolean cancelado=false;

    public Descargador(int numeroArchivo, FDM ge, Listadescargas yo) {
        this.numeroArchivo = numeroArchivo;
        this.ge=ge;
        this.yo=yo;
    }

    public void cancelar() {
        cancelado=true;
    }

    @Override
    public void run() {
        int pausa;
        if (numeroArchivo==3) {
            pausa=150+locura.nextInt(151);
        }
        else{
            pausa=30+locura.nextInt(121);
        }
    int porcentaje=0;

    while(porcentaje<100&&!cancelado) {
        try {
            Thread.sleep(pausa);
        } catch(InterruptedException e) {
            cancelado=true;
            break;
        }
        porcentaje++;
        yo.progresar(numeroArchivo, porcentaje);
    }

    if(cancelado){
        yo.cancelar(numeroArchivo);
        ge.descargaTerminada(false);
    } else {
        yo.completar(numeroArchivo);
        ge.descargaTerminada(true);
    }
    }
}
