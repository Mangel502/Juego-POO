/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author Mike
 */
public class Hechicero extends Personaje{
    public Hechicero(String nombre){
        super(nombre, 75, 40); 
    }
    
    @Override
    
    public void atacar(Personaje enemigo){
        System.out.println(nombre + " ataca con posion mistica");
        enemigo.recibirDanio(ataque);
    }
}
