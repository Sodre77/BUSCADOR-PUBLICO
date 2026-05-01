package com.example.buscadorpublico.Service;



import com.example.buscadorpublico.Model.Registro;
import com.example.buscadorpublico.Repository.RegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class BuscaService {

    @Autowired
    private RegistroRepository repository;

    @Async
    public CompletableFuture<Void> buscarFonteA(String termo) {
        // Simulação de Scraping com Jsoup
        System.out.println("Thread A buscando: " + termo);

        Registro r = new Registro();
        r.setNome(termo);
        r.setFonte("Portal da Transparência");
        r.setInformacaoAdicional("Dados públicos encontrados via Crawler A");

        repository.save(r); // Salva no SQLite local
        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> buscarFonteB(String termo) {
        System.out.println("Thread B buscando: " + termo);

        Registro r = new Registro();
        r.setNome(termo);
        r.setFonte("Diário Oficial");
        r.setInformacaoAdicional("Menção encontrada em edital público");

        repository.save(r);
        return CompletableFuture.completedFuture(null);
    }
}