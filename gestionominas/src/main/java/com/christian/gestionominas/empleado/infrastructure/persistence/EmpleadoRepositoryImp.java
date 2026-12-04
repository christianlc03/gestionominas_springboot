package com.christian.gestionominas.empleado.infrastructure.persistence;

import com.christian.gestionominas.empleado.domain.DatosNoCorrectosException;
import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoNoEncontradoException;
import com.christian.gestionominas.empleado.domain.EmpleadoRepository;
import com.christian.gestionominas.empleado.infrastructure.persistence.dao.EmpleadoDataAccess;
import com.christian.gestionominas.empleado.infrastructure.persistence.dao.EmpleadoDataAccessExeption;
import com.christian.gestionominas.nomina.domain.Nomina;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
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

    /**
     * Este metodo devuelve una lista de empleados leyendo un archivo txt con todos los empleados y su informacion
     * separada por comas
     * @param ruta
     * @return
     */
    @Override
    public List<Empleado> obtenerEmpleadosTxt(String ruta) {
        List<Empleado> empleados = new ArrayList<>();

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
                 */
                if(partes.length > 3){
                    int categoria = Integer.parseInt(partes[3]);
                    int anios = Integer.parseInt(partes[4]);
                    empleados.add(new Empleado(id, nombre, dni, sexo, categoria, anios));
                }else{
                    empleados.add(new Empleado(nombre, dni, sexo));
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        } catch (DatosNoCorrectosException e) {
            throw new RuntimeException(e);
        }

        return empleados;
    }

    /**
     * Este metodo tiene dos partes
     * La primera coge la lista de empleados del metodo obtenerEmpleados, y busca al empleado que queramos modificar,
     * una vez que lo encuentra cambia todos sus atributos por los atributos del empleado que le pasamos por parametro
     * este tiene que tener si o si el mismo dni para que se efectuen los cambios, en caso de no encontrar
     * un empleado con el mismo dni levantará una excepcion.
     * La segunda parte es la encargada de coger la lista modificada y guardarla en el txt con el mismo formato
     * en el que estaba, mediante el uso de iteradores y el metodo lineaFormateada de cada empleado se va
     * escribiendo linea por linea los datos de cada empleado.
     * @param emp
     * @param ruta
     */
    @Override
    public void modifyEmployeeByDNITxt(Empleado emp, String ruta){
        List<Empleado> empleadosModificados = obtenerEmpleadosTxt(ruta);
        boolean encontrado = false;
        try {
            for (Empleado elem : empleadosModificados) {
                if (elem.dni.equals(emp.dni)) {
                    elem.nombre = emp.nombre;
                    elem.sexo = emp.sexo;
                    elem.setCategoria(emp.getCategoria());
                    elem.anyos = emp.anyos;
                    encontrado = true;
                }
            }
            if (!encontrado) {
                throw new EmpleadoNoEncontradoException("Empleado no encontrado");
            }
        }catch (EmpleadoNoEncontradoException e){
            System.out.println(e.getMessage());
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))){
            Iterator iter = empleadosModificados.iterator();
            while (iter.hasNext()){
                Empleado elem = (Empleado) iter.next();
                bw.write(elem.lineaFormateada());
                bw.newLine();
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Empleado> obtenerEmpleadoDB() {
        List<EmpleadoEntity> listaEmpleadosEntity = em.createQuery("SELECT e FROM EmpleadoEntity e", EmpleadoEntity.class)
                .getResultList();

        List<Empleado> listaEmpleados = listaEmpleadosEntity.stream().map(empleadoMapper::toDomain).toList();

        return listaEmpleados;
    }

    @Override
    public Empleado modifyEmployeeByDNIDB(Empleado emp) {
        EmpleadoEntity empleadoEntity = empleadoMapper.toEntity(emp);
        if(empleadoEntity.getId_empleado() == null){
            em.persist(empleadoEntity);
            return empleadoMapper.toDomain(empleadoEntity);
        }else{
            return empleadoMapper.toDomain(em.merge(empleadoEntity));
        }
    }

    /*
    @Override
    public boolean insertEmployeeDB(Empleado emp) {
        return dao.insert(emp);
    }
    */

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
                 */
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

    @Override
    public Empleado obtenerEmpleadoByDNI(String empleadoDNI) {
        try{
            Empleado empleado = dao.selectByDNI(empleadoDNI);
            return empleado;
        }catch (EmpleadoDataAccessExeption e){
            System.out.println(e.getMessage());
            return null;
        }
    }

    @Override
    public Empleado obtenerEmpleadoById(Integer id) {
        Empleado empleado = dao.selectById(id);
        return empleado;
    }

    @Override
    public List<Empleado> obtenerEmpleadosBDFiltrados(String nombre, String dni, String sexo, Integer categoria, Integer anyos) {
        List<Empleado> empleadosList = new ArrayList<>();
        try{
            empleadosList = dao.selectAll();
        }catch (EmpleadoDataAccessExeption e){
            System.out.println(e.getMessage());
        }
        Stream<Empleado> stream = empleadosList.stream();
        if (nombre != null && !nombre.isEmpty()){
            stream = stream.filter(empleado -> empleado.nombre.equalsIgnoreCase(nombre));
        }
        if (dni != null && !dni.isEmpty()){
            stream = stream.filter(empleado -> empleado.dni.equalsIgnoreCase(dni));
        }
        if(sexo != null){
            stream = stream.filter(empleado -> {
                String sexoEmpleado = String.valueOf(empleado.sexo);
                return sexoEmpleado.equalsIgnoreCase(sexo);
            });
        }
        if(categoria != null){
            stream = stream.filter(empleado -> {
                boolean mismaCategoria = empleado.getCategoria() == categoria;
                return mismaCategoria;
            });
        }
        if (anyos != null){
            stream = stream.filter(empleado -> {
                boolean mismosAnyos = empleado.getAnyos() == anyos;
                return mismosAnyos;
            });
        }
        return stream.collect(Collectors.toList());
    }
}
