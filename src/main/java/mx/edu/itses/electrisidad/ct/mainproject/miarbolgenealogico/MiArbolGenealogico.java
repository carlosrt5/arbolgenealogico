/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electrisidad.ct.mainproject.miarbolgenealogico;

/**
 *
 * @author cr430
 */
import java.util.List;
import java.util.ArrayList;

public class MiArbolGenealogico {

    public static void main(String[] args) {
        
        
        nodo bisabuelo = new nodo("Bisabuelo: Mariano Rodriguez");
        
        
        nodo abuelos = new nodo("Abuelos: Transito Rodriguez y Carmen Santana"); 
        bisabuelo.agregarHijo(abuelos);
        
        
        nodo padres = new nodo("Padres: Carlos Rodriguez y Guadalupe Tovar");
        nodo tioSaul = new nodo("Tio: Saul Rodriguez");
        
        abuelos.agregarHijo(padres);
        abuelos.agregarHijo(tioSaul);
        
        
        nodo tu = new nodo("Yo: Carlos");
        nodo hermana = new nodo("Hermana: Melanie");
        
        padres.agregarHijo(tu);
        padres.agregarHijo(hermana);
        
        
        System.out.println("Familia Rodriguez:");
        bisabuelo.imprimirHijos("*");
    }
}