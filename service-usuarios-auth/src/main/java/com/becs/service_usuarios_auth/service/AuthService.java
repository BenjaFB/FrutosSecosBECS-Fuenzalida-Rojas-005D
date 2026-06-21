package com.becs.service_usuarios_auth.service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.becs.service_usuarios_auth.model.Rol;
import com.becs.service_usuarios_auth.model.Usuario;
import com.becs.service_usuarios_auth.repository.UsuarioRepository;


@Service
public class AuthService 
{
    //Variables final para asegurar que se inicialicen en el constructor
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    //Constructor: Forma recomendada por Spring
    public AuthService(UsuarioRepository usuarioRepository,
                    JwtService jwtService,
                    PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }
    public String registrar(Usuario usuario)
    {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepository.save(usuario);
        return "Usuario registrado exitosamente";
    }
    public String login(String username, String password)
    {
        System.out.println("Intentando Login para "+ username);

        Usuario user = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        System.out.println("Usuario encontrado en BD: " + user.getUsername());

        if(passwordEncoder.matches(password, user.getPassword()))
        {
            List<String> roles = user.getRoles().stream()
                                    .map(Rol::getNombreRol)
                                    .collect(Collectors.toList());
            return jwtService.generarToken(username, roles);
        }
        throw new RuntimeException("Credenciales Invalidas");
        
    }

    public List<Usuario> listarUsuarios()
    {
        return usuarioRepository.findAll();
    }

    //Metodo para obtener autorizacion
    private Collection<? extends GrantedAuthority> obtenerAutorizacion(Usuario usuario)
    {
        return usuario.getRoles()
                .stream()
                .map(rol -> new SimpleGrantedAuthority("ROLE_"+rol.getNombreRol()))
                .toList();
    }
}
