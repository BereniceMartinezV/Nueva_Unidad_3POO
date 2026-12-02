/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unidad3mavel;

/**
 *
 * @author vidri
 */
import java.sql.*;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class CotizacionDb implements dbMetodos{
       private String MYSQLDRIVE;
    private String SQLURLDB;
    private Connection conexion;
    private PreparedStatement sqlConsulta;
    private ResultSet registro;
    private String consulta;

    // constructor
    public CotizacionDb() {
        this.MYSQLDRIVE = "com.mysql.jdbc.Driver";
        this.SQLURLDB = "jdbc:mysql://localhost:3306/sistemas?user=root&password=200614";
    }

    // implementar los metodos de la interface de dbMetodos
    @Override
    public boolean abrir() {
        boolean exito = false;
        try {
            // abrir la base de datos
            this.conexion = DriverManager.getConnection(SQLURLDB);
            exito = true;
        } catch (SQLException e) {
            System.err.println("No se pudo conectar con MySQL: " + e.getMessage());
        }
        return exito;
    }

    @Override
    public boolean cerrar() {
        boolean exito = false;
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                exito = true;
            }
        } catch (SQLException e) {
            exito = false;
        }
        return exito;
    }

    @Override
    public int insertar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id = 0;
        if (!this.abrir()) {
            return -1;
        }
        try {
            this.consulta = "INSERT INTO cotizacion(numCotizacion,descripcion,"
                    + "precio,porcentaje,plazos,fecha,status)"
                    + "value(?,?,?,?,?,?,?);";

            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consultas
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());

            id = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        } finally {
            this.cerrar();
        }
        return id;
    }

    @Override
    public int actualizar(Object obj) {
        Cotizacion cot = (Cotizacion) obj;
        int id = 0;
        if (!this.abrir()) {
            return -1;
        }
        try {
            this.consulta = "update cotizacion set numCotizacion = ?, descripcion = ?, "
                    + "precio = ?, porcentaje = ?, plazos = ?, "
                    + "fecha = ?, status = ? where idCotizacion = ?";

            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consultas
            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());
            this.sqlConsulta.setInt(8, cot.getIdCotizacion());

            id = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Surgio un error " + e.getMessage());
            id = -1;
        } finally {
            this.cerrar();
        }
        System.err.println("I " + id);
        return id;
    }

    @Override
    public int habilitar(int id) {
        int idres = 0;
        if (!this.abrir()) {
            return -1;
        }
        try {
            this.consulta = "update cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 0);
            this.sqlConsulta.setInt(2, id);
            idres = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
            idres = -1;
        } finally {
            this.cerrar();
        }
        return idres;
    }

    @Override
    public int deshabilitar(int id) {
        int idres = 0;
        if (!this.abrir()) {
            return -1;
        }
        try {
            this.consulta = "update cotizacion set status = ? where idCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 1);
            this.sqlConsulta.setInt(2, id);
            idres = this.sqlConsulta.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Surgio un error " + e.getMessage());
            idres = -1;
        } finally {
            this.cerrar();
        }
        return idres;
    }

    @Override
    public Object buscarId(int id) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public ResultSet buscarActivos() {
        return buscarPorEstado(0);
    }

    @Override
    public ResultSet buscarNoActivos() {
        return buscarPorEstado(1);
    }

    private ResultSet buscarPorEstado(int status) {
        String sql = "SELECT * FROM cotizacion WHERE status = ?";
        if (!this.abrir()) {
            return null;
        }

        try (PreparedStatement consultaEstado = this.conexion.prepareStatement(sql)) {
            consultaEstado.setInt(1, status);
            try (ResultSet resultado = consultaEstado.executeQuery()) {
                CachedRowSet filas = RowSetProvider.newFactory().createCachedRowSet();
                filas.populate(resultado);
                return filas;
            }
        } catch (SQLException e) {
            System.err.println("Surgio un error al buscar por estado: " + e.getMessage());
            return null;
        } finally {
            this.cerrar();
        }
    }

    public void mostrarTabla(ResultSet r, JTable tabla) {
        DefaultTableModel modelo = new DefaultTableModel();
        try {
            ResultSetMetaData meta = r.getMetaData();
            int columnas = meta.getColumnCount();
            for (int i = 1; i <= columnas; i++) {
                modelo.addColumn(meta.getColumnName(i));
            }

            while (r.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 0; i < columnas; i++) {
                    fila[i] = r.getObject(i + 1);
                }
                modelo.addRow(fila);
            }
            tabla.setModel(modelo);
        } catch (SQLException e) {
            System.err.println("Surgio error al meter en la tabla " + e.getMessage());
        }
    }

    @Override
    public int borrar(int id) {
        throw new UnsupportedOperationException("Pendiente");
    }

    @Override
    public Object buscar(String num) {
        Cotizacion con = new Cotizacion();
        String sql = "SELECT * FROM cotizacion WHERE numCotizacion = ?";
        if (!this.abrir()) {
            return con;
        }

        try (PreparedStatement consultaBuscar = this.conexion.prepareStatement(sql)) {
            consultaBuscar.setString(1, num);
            try (ResultSet resultado = consultaBuscar.executeQuery()) {
                if (resultado.next()) {
                    con.setIdCotizacion(resultado.getInt("idCotizacion"));
                    con.setNumCotizacion(resultado.getString("numCotizacion"));
                    con.setDescripcion(resultado.getString("descripcion"));
                    con.setPrecio(resultado.getFloat("precio"));
                    con.setPorcentaje(resultado.getFloat("porcentaje"));
                    con.setPlazos(resultado.getInt("plazos"));
                    con.setFecha(resultado.getDate("fecha"));
                    con.setStatus(resultado.getInt("status"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Surgio un error al buscar: " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return con;
    }
}
