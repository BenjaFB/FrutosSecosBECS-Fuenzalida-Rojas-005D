package com.becs.service_usuarios_auth.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.becs.service_usuarios_auth.model.Rol;
import com.becs.service_usuarios_auth.model.Usuario;
import com.becs.service_usuarios_auth.repository.RolRepository;
import com.becs.service_usuarios_auth.repository.UsuarioRepository;


@Service
public class AuthService 
{
    //Variables final para asegurar que se inicialicen en el constructor
    // Rol que recibe todo usuario que se registra desde la página web
    private static final String ROL_POR_DEFECTO = "CLIENTE";

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    //Constructor: Forma recomendada por Spring
    public AuthService(UsuarioRepository usuarioRepository,
                    RolRepository rolRepository,
                    JwtService jwtService,
                    PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }
    public String registrar(Usuario usuario)
    {
        String username = usuario.getUsername() == null ? "" : usuario.getUsername().trim();
        String correo = usuario.getCorreo() == null ? "" : usuario.getCorreo().trim().toLowerCase();
        String password = usuario.getPassword() == null ? "" : usuario.getPassword();

        if (username.isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio");
        }
        if (correo.isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres");
        }
        if (usuarioRepository.existsByUsername(username)) {
            throw new IllegalStateException("El nombre de usuario ya está en uso");
        }
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new IllegalStateException("El correo ya está registrado");
        }

        // Seguridad: se ignoran los roles que vengan en la petición.
        // Desde la web solo se pueden crear clientes; los roles STAFF/ADMIN
        // se asignan directamente en la base de datos por un administrador.
        Rol rolCliente = rolRepository.findByNombreRol(ROL_POR_DEFECTO)
                .orElseThrow(() -> new IllegalStateException(
                        "No existe el rol " + ROL_POR_DEFECTO + " en db_seguridad"));

        usuario.setId(null);
        usuario.setUsername(username);
        usuario.setCorreo(correo);
        usuario.setRoles(new HashSet<>(Set.of(rolCliente)));
        usuario.setPassword(passwordEncoder.encode(password));
        usuarioRepository.save(usuario);
        return "Usuario registrado exitosamente";
    }
    public String login(String username, String password)
    {
        System.out.println("Intentando Login para "+ username);

        // Mismo mensaje si no existe el usuario o si la contraseña es incorrecta,
        // para no revelar qué nombres de usuario existen
        Usuario user = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario o contraseña incorrectos"));

        System.out.println("Usuario encontrado en BD: " + user.getUsername());

        if(passwordEncoder.matches(password, user.getPassword()))
        {
            List<String> roles = user.getRoles().stream()
                                    .map(Rol::getNombreRol)
                                    .collect(Collectors.toList());
            return jwtService.generarToken(user.getUsername(), user.getCorreo(), roles);
        }
        throw new RuntimeException("Usuario o contraseña incorrectos");
        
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
