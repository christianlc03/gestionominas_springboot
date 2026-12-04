package com.christian.gestionominas.empleado.infrastructure.persistence.dao;

import com.christian.gestionominas.empleado.domain.DatosNoCorrectosException;
import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.shared.infraestructure.persistence.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDataAccess {

    public List<Empleado> selectAll() throws EmpleadoDataAccessExeption {

        final String SQL = "SELECT * FROM EMPLEADOS";
        List<Empleado> lista = new ArrayList<>();

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement st = conn.prepareStatement(SQL);) {

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Integer empleadoId = rs.getInt(1);
                String empleadoName = rs.getString(2);
                String empleadoDni = rs.getString(3);
                String empleadoSexo = rs.getString(4);
                Integer empleadoCategoria = rs.getInt(5);
                Integer empleadoAnyos = rs.getInt(6);
                lista.add(new Empleado(empleadoId,empleadoName, empleadoDni, empleadoSexo.charAt(0), empleadoCategoria, empleadoAnyos));
            }

//            return lista;

        } catch (DatosNoCorrectosException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new EmpleadoDataAccessExeption("Se produjo un error al acceder a los datos del producto");
        }

        return lista;

    }

    public Empleado selectByDNI(String dniEmpleado) throws EmpleadoDataAccessExeption {

        final String SQL = "SELECT * FROM EMPLEADOS WHERE DNI_EMPLEADO = ?";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement st = conn.prepareStatement(SQL);) {

            st.setString(1, dniEmpleado);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                int empleadoId = rs.getInt(1);
                String nombre = rs.getString(2);
                String dni = rs.getString(3);
                Character sexo = rs.getString(4).charAt(0);
                int categoria = rs.getInt(5);
                int anyos = rs.getInt(6);
                return new Empleado(empleadoId,nombre, dni, sexo, categoria, anyos);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
            throw new EmpleadoDataAccessExeption("Empleado no encontrado");
        } catch (DatosNoCorrectosException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return null;
    }

    public Empleado selectById(Integer id){
        final String SQL = "SELECT * FROM EMPLEADOS WHERE ID_EMPLEADO = ?";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement st = conn.prepareStatement(SQL);) {

            st.setInt(1, id);
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                int empleadoId = id;
                String nombre = rs.getString(2);
                String dni = rs.getString(3);
                Character sexo = rs.getString(4).charAt(0);
                int categoria = rs.getInt(5);
                int anyos = rs.getInt(6);
                return new Empleado(empleadoId,nombre, dni, sexo, categoria, anyos);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        } catch (DatosNoCorrectosException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return null;
    }


    public boolean update(Empleado e){

        final String SQL = "UPDATE EMPLEADOS SET NOMBRE_EMPLEADO = ?, SEXO_EMPLEADO = ?, CATEGORIA_EMPLEADO = ?, ANYOS_EMPLEADO = ? WHERE DNI_EMPLEADO = ?";

        boolean actualizado = false;

        try(Connection conn = DBUtils.getConnection();
            PreparedStatement st = conn.prepareStatement(SQL);){

            st.setString(1, e.nombre);
            st.setString(2, Character.toString(e.sexo));
            st.setInt(3, e.getCategoria());
            st.setInt(4, e.anyos);
            st.setString(5, e.dni);

            int num_filas = st.executeUpdate();

            if(num_filas != 0){
                actualizado = true;
            }

        }catch (SQLException ex){
            System.out.println(ex.getMessage());
        }

        return actualizado;

    }

    public boolean insert(Empleado emp){

        final String SQL = "INSERT INTO empleados(nombre_empleado, dni_empleado, sexo_empleado, categoria_empleado, anyos_empleado) VALUES (?, ?, ?, ?, ?)";

        boolean done = false;

        try(Connection conn = DBUtils.getConnection();
        PreparedStatement st = conn.prepareStatement(SQL);){

            st.setString(1, emp.nombre);
            st.setString(2, emp.dni);
            st.setString(3, Character.toString(emp.sexo));
            st.setInt(4, emp.getCategoria());
            st.setInt(5, emp.anyos);

            int num_filas = st.executeUpdate();

            if(num_filas != 0){
                done = true;
            }

        }catch (SQLException ex){
            System.out.println(ex.getMessage());
        }

        return done;

    }

}
