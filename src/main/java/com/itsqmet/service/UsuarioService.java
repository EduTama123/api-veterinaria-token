package com.itsqmet.service;

import com.itsqmet.component.JwtUtil;
import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.UsuarioRepository;
import com.itsqmet.role.Rol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {

    //inyeccion
    @Autowired
    private UsuarioRepository usuarioRepository;
    //encriptacion de la contraseña
    @Autowired
    private PasswordEncoder passwordEncoder;

    //inyeccion de jwutil
    @Autowired
    private JwtUtil jwtUtil;

    //leer - select * from usuario
    public List<Usuario> mostrarUsuario(){
        return usuarioRepository.findAll();
    }

    //buscar por ID - select * from usuarios where id = 10;
    public Optional<Usuario> buscarUsuarioById(Long id){
        return usuarioRepository.findById(id);
    }

    //guardar - insert int usuarios values (.., ... )
    public Usuario guardarUsuario(Usuario usuario){
        String passwordEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptada);
        usuario.setRol(Rol.ROLE_VETERINARIO);
        return usuarioRepository.save(usuario);
    }


    //actualizar - update uusarios se nombre='cristian' where id=10

    public Usuario actualizarUsuario(Long id, Usuario usuario){
        Usuario usuarioExistente = buscarUsuarioById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        usuarioExistente.setNombre(usuario.getNombre());
        usuarioExistente.setEmail(usuario.getEmail());
        usuarioExistente.setRol(usuario.getRol());
        if (usuario.getPassword() != null && !usuario.getPassword().equals(usuario.getPassword())){
            usuarioExistente.setPassword(passwordEncoder.encode(usuario.getPassword()) );
        }
        return usuarioRepository.save(usuarioExistente);
    }

    //eliminar delete from usuarios where id = 10
    public void eleiminarUsuario(Long id){
        Usuario usuarioEliminar = buscarUsuarioById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no existe"));
        usuarioRepository.delete(usuarioEliminar);
    }

    //metodo para la autenticacion
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado"));
        //metodo builderpara construir el objeto que representa el usuario autenticado
        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getPassword())
                .authorities(usuario.getRol().name())
                .build();
    }

    //LOGIN - TOKEN
    public Map<String, String> autenticar(Usuario loginUsuario) {
        Optional<Usuario> usuarioEncontrado = usuarioRepository.findByEmail(loginUsuario.getEmail());
        if (usuarioEncontrado.isPresent()) {
            Usuario usuario = usuarioEncontrado.get();
            // Verificamos la contraseña
            if (passwordEncoder.matches(loginUsuario.getPassword(), usuario.getPassword())) {
                String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol().name());
                Map<String, String> response = new HashMap<>();
                response.put("token", token);
                response.put("email", usuario.getEmail());
                response.put("rol", usuario.getRol().name());
                return response;
            }
        }
        // Si usuario no existe o contraseña inválida
        return null;
    }

}
