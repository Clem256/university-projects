/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entrainement.ds;

import java.util.HashMap;

/**
 *
 * @author User
 */
public class Hash {
    HashMap<String , String> cap = new HashMap<String , String>();
    private String h;
    public Hash(){
        cap.put("gggg", "pppp");
        h = cap.get("gggg");
        System.out.println(h);
for (String i : cap.values()) {
  System.out.println(i);
}
    }
}
