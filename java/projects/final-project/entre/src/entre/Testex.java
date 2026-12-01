/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entre;

/**
 *
 * @author User
 */
public abstract class Testex extends Exception{
        public Testex(String message){
        super(message);
        
    }
    public Testex(String message , Throwable cause){
        super(message, cause);
        
    }
    public Testex(){
        super();
    }
    public Testex(Throwable cause){
        super(cause);
    }
    public abstract void test();
}
