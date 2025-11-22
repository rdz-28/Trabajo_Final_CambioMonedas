package cambiomoneda.api.servicios;

import cambiomoneda.api.dominio.CambioMoneda;
import cambiomoneda.api.repositorios.ICambioMonedaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CambioMonedaServicio {

    @Autowired
    private ICambioMonedaRepositorio cambioMonedaRepositorio;

    public List<CambioMoneda> listar() {
        return cambioMonedaRepositorio.findAll();
    }

    public Optional<CambioMoneda> buscarPorId(long id) {
        return cambioMonedaRepositorio.findById(id);
    }

    public CambioMoneda guardar(CambioMoneda cambioMoneda) {
        return cambioMonedaRepositorio.save(cambioMoneda);
    }

    public void eliminar(long id) {
        cambioMonedaRepositorio.deleteById(id);
    }
}
