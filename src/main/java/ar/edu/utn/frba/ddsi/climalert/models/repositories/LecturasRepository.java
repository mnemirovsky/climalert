package ar.edu.utn.frba.ddsi.climalert.models.repositories;

import ar.edu.utn.frba.ddsi.climalert.models.entities.LecturaClima;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Repository
public class LecturasRepository {
    private final List<LecturaClima> repo_lecturas = new ArrayList<>();

    public List<LecturaClima> getLecturas() { return repo_lecturas; }

    public Optional<LecturaClima> getLastLectura() { return repo_lecturas.stream().max(Comparator.comparing(LecturaClima::last_updated)); }


    public void save(LecturaClima lectura) { repo_lecturas.add(lectura); }


}
