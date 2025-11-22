package cambiomoneda.api.presentacion;

import cambiomoneda.api.dominio.CambioMoneda;
import cambiomoneda.api.servicios.CambioMonedaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cambio")
public class CambioMonedaControlador {

    @Autowired
    private CambioMonedaServicio cambioServicio;

    @GetMapping
    public List<CambioMoneda> listar() {
        return cambioServicio.listar();
    }

    @GetMapping("/{id}")
    public Optional<CambioMoneda> buscarPorId(@PathVariable int id) {
        return cambioServicio.buscarPorId(id);
    }

    @PostMapping
    public CambioMoneda guardar(@RequestBody CambioMoneda cambio) {
        return cambioServicio.guardar(cambio);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        cambioServicio.eliminar(id);
    }
}
