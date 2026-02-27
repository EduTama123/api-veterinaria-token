package com.itsqmet.controller;

import com.itsqmet.entity.Mascota;
import com.itsqmet.service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;

    // Leer todas las mascotas
    @GetMapping
    public List<Mascota> getMascotas() {
        return mascotaService.mostrarMascota();
    }

    // Guardar nueva mascota
    @PostMapping("/registrarMascota")
    public Mascota postMascota(@RequestBody Mascota mascota) {
        return mascotaService.guardarMascota(mascota);
    }

    // Actualizar mascota existente
    @PutMapping("/{id}")
    public Mascota putMascota(@PathVariable Long id, @RequestBody Mascota mascota) {
        return mascotaService.actualizarMascota(id, mascota);
    }

    // Eliminar mascota
    @DeleteMapping("/{id}")
    public void deleteMascota(@PathVariable Long id) {
        mascotaService.eliminarMascota(id);
    }

    // Buscar mascota por ID
    @GetMapping("/{id}")
    public Mascota getMascotaById(@PathVariable Long id) {
        return mascotaService.buscarMascotaById(id)
                .orElseThrow(() -> new RuntimeException("Mascota no encontrada"));
    }


}
