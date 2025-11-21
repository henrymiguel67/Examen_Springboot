package com.c3.logitrack.test;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.c3.logitrack.entities.Movimiento;
import com.c3.logitrack.model.MovimientoRequest;
import com.c3.logitrack.service.TestMovimientoServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/movimientos")
@Tag(name = "Movimientos", description = "Gestión de movimientos de inventario")
@SecurityRequirement(name = "bearerAuth")
public class TestMovimientoController {

    @Autowired
    private TestMovimientoServices  testmovimientoservices;

    // LISTAR TODOS
    @GetMapping("movimientos/recientes")
    @Operation(summary = "Listar todos los movimientos")
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente")
    public ResponseEntity<List<MovimientoDTO>> listarRecientes() {
        return ResponseEntity.ok(testmovimientoservices.listarRecientes());
    }
        // FILTRAR POR FECHAS
        @GetMapping("/fechas")
        @Operation(summary = "Movimientos por rango de fechas")
        public ResponseEntity<List<Movimiento>> obtenerMovimientosPorFechas(
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin,
                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicio) {
            return ResponseEntity.ok(testmovimientoservices.obtenerMovimientosPorFechas(fechaFin, fechaInicio));
        }
    
}


