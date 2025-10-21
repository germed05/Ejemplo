
import java.sql.PreparedStatement;
import javax.swing.JTable;

public class Peliculas {

    String clave, titulo, genero, clasificacion, estreno;

    public Peliculas() {
    }
    
    
    
    public Peliculas(String clave, String titulo, String genero, String clasificacion, String estreno) {
        this.clave = clave;
        this.titulo = titulo;
        this.genero = genero;
        this.clasificacion = clasificacion;
        this.estreno = estreno;
    }

    public int insertar(Conexion cnx) {
        try {
            String sql = "INSERT INTO peliculas VALUES (?,?,?,?,?)";
            PreparedStatement ps = cnx.con.prepareStatement(sql);
            ps.setString(1, clave);
            ps.setString(2, titulo);
            ps.setString(3, genero);
            ps.setString(4, clasificacion);
            ps.setString(5, estreno);
            return ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("ERROR al insertar" + e.getMessage());
            return 0;
        }
    }

    public int modificar(Conexion cnx) {
        try {
            String sql = "UPDATE peliculas SET titulo=?, genero=?, clasificacion=?, estreno=? "
                    + "WHERE clave=?";
            PreparedStatement ps = cnx.con.prepareStatement(sql);
            ps.setString(1, titulo);
            ps.setString(2, genero);
            ps.setString(3, clasificacion);
            ps.setString(4, estreno);
            ps.setString(5, clave);

            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("ERROR al modificar" + e.getMessage());
            return 0;
        }
    }

    public int borrar(Conexion cnx) {
        try {
            String sql = "DELETE FROM peliculas WHERE clave=?";
            PreparedStatement ps = cnx.con.prepareStatement(sql);
            ps.setString(1, clave);
            return ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("ERROR al borrar" + e.getMessage());
            return 0;
        }
    }
    
    public void mostrarTodas(Conexion cnx, JTable tabla){
        String sql = "SELECT * FROM peliculas";
        cnx.entablar(sql, tabla);  
    }
    public boolean verificarValores(){
    return clave!= null && !clave.equals("") && 
            titulo!= null && !titulo.equals("") &&
            genero!= null && !genero.equals("") &&
            clasificacion!= null && !clasificacion.equals("") &&
            estreno!= null && !estreno.equals("");
}
}
