package com.ucacue.udipsai.modules.Recursos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecursoRepositorio extends JpaRepository<Recurso, Long>{
    // JpaRepository ya trae toda la magia por defecto:
    // - save() (para guardar y actualizar)
    // - findById() (para buscar por ID)
    // - findAll() (para listar todos)
    // - deleteById() (para eliminar)
    
    // Si más adelante necesitas buscar por tipo (ej: solo juegos), podrías agregar:
    // List<Recurso> findByTipo(String tipo);
}
