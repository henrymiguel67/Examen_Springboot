package com.c3.logitrack.test;

import com.c3.logitrack.entities.Movimiento;
import com.c3.logitrack.entities.enums.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface TestMovimientoRepository extends JpaRepository <Movimiento {

    List<Movimiento> findByTipoMovimiento(TipoMovimiento tipoMovimiento);

    @Query("SELECT m FROM Movimiento m WHERE m.fecha BETWEEN :fechaFin AND :fechaInicio")
    List<Movimiento> findByFechaBetween(@Param("fechaFin") LocalDateTime fechaFin, 
                                        @Param("fechaInicio") LocalDateTime fechaInicio);
    
    @Query("SELECT m FROM Movimiento m WHERE m.fecha BETWEEN :fechaFin AND :fechaFin AND m.tipoMovimiento = :tipo")
    List<Movimiento> findByFechaBetweenAndTipoMovimiento(@Param("fechaFin") LocalDateTime fechaFin,
                                                          @Param("fechaInicio") LocalDateTime fechaInicio,
                                                          @Param("tipo") TipoMovimiento tipo);
}
