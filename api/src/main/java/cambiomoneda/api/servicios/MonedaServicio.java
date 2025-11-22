package cambiomoneda.api.servicios;

import java.util.List;
import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cambiomoneda.api.dominio.*;
import cambiomoneda.api.repositorios.*;

@Service
public class MonedaServicio {

    @Autowired
    private IMonedaRepositorio repositorio;

    
    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    
    public Moneda obtener(Long id) {
        var moneda = repositorio.findById(id);
        return moneda.isEmpty() ? null : moneda.get();
    }

    
    public List<Moneda> buscar(String nombre) {
        return repositorio.buscar(nombre);
    }

    
    public Moneda buscarPorPais(String nombre) {
        return repositorio.buscarPorPais(nombre);
    }

    
    public Moneda agregar(Moneda moneda) {
        moneda.setId(0);
        return repositorio.save(moneda);
    }

    
    public Moneda modificar(Moneda moneda) {
        Optional<Moneda> monedaEncontrado = repositorio.findById(moneda.getId());
        if (!monedaEncontrado.isEmpty()) {
            return repositorio.save(moneda);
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
