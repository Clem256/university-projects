/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuregeo;

/**
 *
 * @author User
 */

public abstract class Figure2D extends Figure implements Surface , Perimetre {
    
}
interface Permimetre{
    public double calculPerimetre();
}

interface Surface{
    public double calculSurface();
}


