package dao;

import modelo.Alumno;
import modelo.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDao {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;


    public List<Alumno> listar() {
        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT a.*, e.nombre AS nombre_empresa " +
                     "FROM Alumno a " +
                     "INNER JOIN Empresa e ON a.id_empresa = e.id_empresa";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Alumno al = new Alumno();
                al.setMatricula(rs.getString("matricula"));
                al.setNombre(rs.getString("nombre"));
                al.setEdad(rs.getInt("edad"));
                al.setEspecialidad(rs.getString("especialidad"));
                al.setIdEmpresa(rs.getInt("id_empresa"));
                al.setNombreEmpresa(rs.getString("nombre_empresa"));
                lista.add(al);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }


    public int agregar(Alumno al) {
        String sql = "INSERT INTO Alumno (matricula, nombre, edad, especialidad, id_empresa) VALUES (?,?,?,?,?)";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, al.getMatricula());
            ps.setString(2, al.getNombre());
            ps.setInt(3, al.getEdad());
            ps.setString(4, al.getEspecialidad());
            ps.setInt(5, al.getIdEmpresa());
            return ps.executeUpdate(); 
        } catch (SQLException e) {
            System.err.println("Error al agregar: " + e.getMessage());
            return 0;
        }
    }


    public int actualizar(Alumno al) {
        String sql = "UPDATE Alumno SET nombre=?, edad=?, especialidad=?, id_empresa=? WHERE matricula=?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, al.getNombre());
            ps.setInt(2, al.getEdad());
            ps.setString(3, al.getEspecialidad());
            ps.setInt(4, al.getIdEmpresa());
            ps.setString(5, al.getMatricula());
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return 0;
        }
    }


    public void eliminar(String matricula) {
        String sql = "DELETE FROM Alumno WHERE matricula=?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, matricula);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}