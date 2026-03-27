package br.com.senai.pokemon.Controller;

import br.com.senai.pokemon.Model.LoginDTO;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @PostMapping("/api/pokedex/login")
    public boolean login(@RequestBody LoginDTO loginDTO) {
        return "admin".equals(loginDTO.getUsuario()) && "123".equals(loginDTO.getSenha());
    }
}
