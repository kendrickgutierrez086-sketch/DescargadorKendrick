/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kendrickdescargadormanager;

/**
 *
 * @author kendr
 */
public interface Listadescargas {
    void progresar(int numeroArchivo, int porcentaje);
    void completar(int numeroArchivo);
    void cancelar(int numeroArchivo);
    void alFinalizarTodas();
    void cebollar();  
}
