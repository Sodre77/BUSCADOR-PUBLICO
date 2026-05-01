package com.example.buscadorpublico.Controller;

import com.example.buscadorpublico.Service.BuscaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/busca")
@CrossOrigin(origins = "*") // Permite que o Flutter acesse a API
public class BuscaController {

    @Autowired
    private BuscaService buscaService;

    @GetMapping("/{termo}")
    public String iniciarBusca(@PathVariable String termo) {
        // Dispara as threads em paralelo
        buscaService.buscarFonteA(termo);
        buscaService.buscarFonteB(termo);

        return "Busca multithread iniciada para: " + termo + ". Verifique o banco local.";
    }
}