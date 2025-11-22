package  cambiomoneda.api.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import cambiomoneda.api.dominio.*;
import cambiomoneda.api.repositorios.*;


@Service
public class PaisServicio {

    @Autowired
    private IPaisRepositorio repositorio;

    
    public List<Pais> listar() {
        return repositorio.findAll();
    }

    
    public Pais obtener(Long id) {
        var pais = repositorio.findById(id);
        return pais.isEmpty() ? null : pais.get();
    }

    
    public List<Pais> buscar(String nombre) {
        return repositorio.buscar(nombre);
    }

    
    public Pais agregar(Pais pais) {
        pais.setId(0);
        return repositorio.save(pais);
    }

    
    public Pais modificar(Pais pais) {
        Optional<Pais> paisEncontrado = repositorio.findById(pais.getId());
        if (!paisEncontrado.isEmpty()) {
            return repositorio.save(pais);
        } else {
            return null;
        }
    }

    
    public boolean eliminar(Long id) {
        try {
            repositorio.deleteById(id);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }


}
