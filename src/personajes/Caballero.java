/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author Mike
 */
public class Caballero extends Personaje{
        public Caballero(String nombre){
        super(nombre, 100, 35);
    }
    
    @Override
    
    public void atacar(Personaje enemigo){
        System.out.println(nombre + " acata con su lanza");
        enemigo.recibirDanio(ataque);
    } 
}
