package dao;

import modelo.Conexion;
import modelo.Empresa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpresaDao {
    public List<Empresa> listar() {
        List<Empresa> lista = new ArrayList<>();
        String sql = "SELECT id_empresa, nombre FROM Empresa";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Empresa(rs.getInt("id_empresa"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar empresas: " + e.getMessage());
        }
        return lista;
    }
}