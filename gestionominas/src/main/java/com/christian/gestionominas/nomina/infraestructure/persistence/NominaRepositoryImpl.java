package com.christian.gestionominas.nomina.infraestructure.persistence;

import com.christian.gestionominas.empleado.infrastructure.persistence.EmpleadoEntity;
import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Primary
@Repository
public class NominaRepositoryImpl implements NominaRepository {

    @PersistenceContext
    private EntityManager em;

    private final NominaMapper nominaMapper;

    public NominaRepositoryImpl(NominaMapper nominaMapper){
        this.nominaMapper = nominaMapper;
    }

    @Override
    public List<Nomina> obtenerNominasDB() {
        List<NominaEntity> listaNominasEntity = em.createQuery("SELECT e FROM NominaEntity e", NominaEntity.class)
                .getResultList();

        List<Nomina> listaNominas = listaNominasEntity.stream().map(nominaMapper::toDomain).toList();

        return listaNominas;
    }

    @Override
    public Nomina obtenerNominaPorEmpleadoDB(String empleadoDNI) {
        NominaEntity nominaEntity = em.createQuery("SELECT e FROM NominaEntity e WHERE e.empleadoEntity.dni = :empleadoDNI", NominaEntity.class)
                .setParameter("empleadoDNI", empleadoDNI).getSingleResult();
        System.out.println("ESTO ES EL REPO DE NOMINA");
        System.out.println(nominaEntity.toString());
        return nominaMapper.toDomain(nominaEntity);
    }

    @Override
    public Nomina insertNomina(Nomina nomina) {
        NominaEntity nominaEntity = nominaMapper.toEntity(nomina);
        if(nominaEntity.getNomina_id() == null){
            em.persist(nominaEntity);
            return nominaMapper.toDomain(nominaEntity);
        }else{
            return nominaMapper.toDomain(em.merge(nominaEntity));
        }
    }
}
