package com.Perfuma2s.Perfuma2s.controller;

import com.Perfuma2s.Perfuma2s.model.Usuarios;
import com.Perfuma2s.Perfuma2s.repository.UsuariosRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UsuariosRepository usuariosRepository;

    // Mostrar página de login
    @GetMapping("/login")
    public String login() {
        return "usuarios/login";
    }

    @GetMapping("/perfil")
    public String perfil() {
        return "usuarios/perfil";
    }

    // Procesar inicio de sesión
    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String correo,
            @RequestParam String contrasena,
            HttpSession session,
            Model model) {

        Usuarios usuario = usuariosRepository.findByCorreo(correo).orElse(null);

        // Verificar si existe el usuario y si la contraseña coincide
        if (usuario != null && usuario.getContrasena().equals(contrasena)) {

            // Guardar usuario en la sesión
            session.setAttribute("usuario", usuario);

            return "redirect:/view/perfil";
        }

        // Si las credenciales son incorrectas
        model.addAttribute("error", "Correo o contraseña incorrectos");

        return "usuarios/login";
    }

    // Mostrar perfil del usuario
    @GetMapping("/view/perfil")
    public String mostrarPerfil(HttpSession session, Model model) {

        Usuarios usuario = (Usuarios) session.getAttribute("usuario");

        // Si no ha iniciado sesión, volver al login
        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("usuario", usuario);

        return "usuarios/perfil";
    }

    // Cerrar sesión
    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}