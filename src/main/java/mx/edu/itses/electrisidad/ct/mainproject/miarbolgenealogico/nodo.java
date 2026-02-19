/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.mainproject.miarbolgenealogico;

import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author cr430
 */
class nodo { 
    String nombre;
    List<nodo> hijos;

    public nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>();
    }
    
    public void agregarHijo(nodo hijo){
        this.hijos.add(hijo);
    }  
    
    public void imprimirHijos(String separador){
        System.out.println(separador + "---" + this.nombre);
        for(nodo hijo : hijos) { 
            hijo.imprimirHijos(separador + "---");
        }
    }
}