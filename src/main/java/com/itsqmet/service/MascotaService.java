package com.itsqmet.service;

import com.itsqmet.entity.Mascota;
import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.MascotaRepository;
import com.itsqmet.role.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    // Leer todas las mascotas - SELECT * FROM mascota
    public List<Mascota> mostrarMascota() {
        return mascotaRepository.findAll();
    }

    // Buscar por ID - SELECT * FROM mascota WHERE id = ?
    public Optional<Mascota> buscarMascotaById(Long id) {
        return mascotaRepository.findById(id);
    }

    // Guardar - INSERT INTO mascota VALUES (...)
    public Mascota guardarMascota(Mascota mascota) {
        // guardamos la entidad sin valores
        return mascotaRepository.save(mascota);
    }

    // Actualizar - UPDATE mascota SET ... WHERE id = ?
    public Mascota actualizarMascota(Long id, Mascota mascota) {
        Mascota mascotaExistente = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        mascotaExistente.setNombre(mascota.getNombre());
        mascotaExistente.setEspecie(mascota.getEspecie());
        mascotaExistente.setEdad(mascota.getEdad());
        return mascotaRepository.save(mascotaExistente);
    }

    // Eliminar - DELETE FROM mascota WHERE id = ?
    public void eliminarMascota(Long id) {
        Mascota mascotaEliminar = mascotaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
        mascotaRepository.delete(mascotaEliminar);
    }


}

