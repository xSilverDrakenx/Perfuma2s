package com.Perfuma2s.Perfuma2s.view;

import com.Perfuma2s.Perfuma2s.model.Usuarios;
import com.Perfuma2s.Perfuma2s.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuariosView
{
    @Autowired
    private UsuariosRepository usuariosRepository;

    @GetMapping("/view/usuarios")
    public String lista(Model model) {
        model.addAttribute("usuarios", usuariosRepository.findAll());
        return "usuarios/list";
    }

    @GetMapping("/view/usuarios/form")
    public String form(Model model) {
        model.addAttribute("usuario", new Usuarios());
        return "usuarios/form";
    }

    //creacion de datos

    @PostMapping("/view/usuarios/save")
    public String save(@ModelAttribute Usuarios usuarios, RedirectAttributes ra) {

        System.out.println("Correo: " + usuarios.getCorreo());
        System.out.println("Nombre: " + usuarios.getNombre());

        usuariosRepository.save(usuarios);

        ra.addFlashAttribute("message", "Usuario creado con éxito!");
        return "redirect:/view/usuarios";
    }


    @GetMapping("/view/usuarios/update/{id}")
    public String update(@PathVariable Long id, Model model) {

        Usuarios usuarios = usuariosRepository.findById(id).orElse(null);

        model.addAttribute("usuario", usuarios);

        return "usuarios/form";
    }

    @PostMapping("/view/usuarios/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra)
    {
        usuariosRepository.deleteById(id);
        ra.addFlashAttribute("message", "Usuario eliminado con exito!");
        return "redirect:/view/usuarios";
    }
}