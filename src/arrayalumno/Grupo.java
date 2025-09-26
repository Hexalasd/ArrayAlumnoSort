
package arrayalumno;

import java.util.ArrayList;
import java.util.Collections;


public class Grupo {
    private String nombreGrupo;
    private ArrayList<Alumno> listaAlumno;

    public Grupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
        this.listaAlumno = new ArrayList<>();
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    public ArrayList<Alumno> getListaAlumno() {
        return listaAlumno;
    }

    public void setListaAlumno(ArrayList<Alumno> listaAlumno) {
        this.listaAlumno = listaAlumno;
    }

    public void ordenar(){
        Collections.sort(listaAlumno);
    }
    
     
    public void agregar(Alumno a){
        listaAlumno.add(a);
    }
    
    
    @Override
    public String toString() {
        return "Grupo{" + "nombreGrupo=" + nombreGrupo + ", listaAlumno=" + listaAlumno + '}';
    }
              
}
