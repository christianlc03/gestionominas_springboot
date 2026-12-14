package com.christian.gestionominas.empleado.infrastructure.persistence;

import com.christian.gestionominas.empleado.domain.DatosNoCorrectosException;
import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoNoEncontradoException;
import com.christian.gestionominas.empleado.domain.EmpleadoRepository;
import com.christian.gestionominas.empleado.infrastructure.persistence.dao.EmpleadoDataAccessExeption;
import com.christian.gestionominas.nomina.domain.Nomina;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Repository
public class EmpleadoRepositoryImp implements EmpleadoRepository {

    @PersistenceContext
    private EntityManager em;

    private final EmpleadoMapper empleadoMapper;

    public EmpleadoRepositoryImp(EmpleadoMapper empleadoMapper) {
        this.empleadoMapper = empleadoMapper;
    }

    @Override
    public List<Empleado> obtenerEmpleadosDB() {
        List<EmpleadoEntity> listaEmpleadosEntity = em.createQuery("SELECT e FROM EmpleadoEntity e", EmpleadoEntity.class)
                .getResultList();

        List<Empleado> listaEmpleados = listaEmpleadosEntity.stream().map(empleadoMapper::toDomain).toList();

        return listaEmpleados;
    }

    @Transactional
    @Override
    public Empleado saveEmployeeDB(Empleado emp) {
        EmpleadoEntity empleadoEntity = empleadoMapper.toEntity(emp);
        if(empleadoEntity.getId_empleado() == null){
            em.persist(empleadoEntity);
            return empleadoMapper.toDomain(empleadoEntity);
        }else{
            System.out.println(empleadoEntity);
            EmpleadoEntity empleadoModificado = em.merge(empleadoEntity);
            return empleadoMapper.toDomain(empleadoModificado);
        }
    }

    /*
    @Override
    public boolean insertEmployeeDB(Empleado emp) {
        return dao.insert(emp);
    }
    */

    /*
    @Override
    public boolean insertEmployeeFromTxtToDB(String ruta) {

        Nomina nomina = new Nomina();
        boolean done = false;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while ((linea = br.readLine()) != null){
                //Separa los datos de cada empleado usando una coma como separador
                String[] partes = linea.split(",");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                String dni = partes[2];
                char sexo = partes[3].charAt(0);
                /**
                 * Si el empleado tiene mas de tres partes es porque tiene categoria y anios que corresponden
                 * a los dos ultimos atributos que deben estar en la linea de cada empleado, de lo contrario
                 * se procedera a crear el empleado con el constructor sin categoria y anios.
                 *//*
                if(partes.length > 3){
                    int categoria = Integer.parseInt(partes[3]);
                    int anios = Integer.parseInt(partes[4]);
                    Empleado emp = new Empleado(id,nombre, dni, sexo, categoria, anios);
                    dao.insert(emp);
                    nominaDao.insert(nomina.sueldo(emp), dni);
                }else{
                    Empleado emp = new Empleado(nombre, dni, sexo);
                    dao.insert(emp);
                    nominaDao.insert(nomina.sueldo(emp), dni);
                }
            }
            done = true;
        }catch (IOException e){
            System.out.println(e.getMessage());
        } catch (DatosNoCorrectosException e) {
            throw new RuntimeException(e);
        }

        return done;
    }
    */

    @Override
    public Empleado obtenerEmpleadoByDNI(String empleadoDNI) {
        EmpleadoEntity empleadoEntity = em.createQuery("SELECT e FROM EmpleadoEntity e WHERE e.dni = : empleadoDNI", EmpleadoEntity.class)
                .setParameter("empleadoDNI", empleadoDNI).getSingleResult();
        return empleadoMapper.toDomain(empleadoEntity);
    }

    @Override
    public Empleado obtenerEmpleadoById(Integer id) {
        EmpleadoEntity empleadoEntity = em.createQuery("SELECT e FROM EmpleadoEntity e WHERE e.dni = : id", EmpleadoEntity.class)
                .setParameter("id", id).getSingleResult();
        return empleadoMapper.toDomain(empleadoEntity);
    }
}
