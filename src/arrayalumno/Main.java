
package arrayalumno;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    
    public static void main(String[] args) {
      ArrayList<Alumno> listaAlumno = new ArrayList<>();
      
      Grupo MH2=new Grupo("2MH");
      
      Alumno a1 = new Alumno("juan", "JOAN", "660546", 17);
      Alumno a2 = new Alumno("eduado", "eduado", "672384", 307);
      Alumno a3 = new Alumno("Arturo", "Sifredo", "66047656", 307);
      Alumno a4 = new Alumno("Valenina", "Correa", "672384", 307);
    
      MH2.agregar(a1);
      MH2.agregar(a2);
      MH2.agregar(a3);
      MH2.agregar(a4);
    
      
        System.out.println(MH2);
        MH2.ordenar();
        System.out.println(MH2);
    }
}
