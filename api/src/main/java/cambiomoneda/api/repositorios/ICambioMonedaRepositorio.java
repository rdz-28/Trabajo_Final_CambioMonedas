package cambiomoneda.api.repositorios;

import java.util.List;
import java.util.Date;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import cambiomoneda.api.dominio.*;

@Repository
public interface ICambioMonedaRepositorio extends JpaRepository<CambioMoneda, Long> {

    @Query("SELECT cm FROM CambioMoneda cm  WHERE cm.moneda.id=?1 AND cm.fecha >= ?2 AND cm.fecha <= ?3")
    public List<CambioMoneda> listarPorPeriodo(long idMoneda, Date fecha1, Date fecha2);

}
