package com.c3.logitrack.test;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.c3.logitrack.entities.Bodega;
import com.c3.logitrack.entities.Movimiento;
import com.c3.logitrack.entities.Producto;
import com.c3.logitrack.entities.enums.TipoMovimiento;
import com.c3.logitrack.exception.BadRequestException;
import com.c3.logitrack.exception.ResourceNotFoundException;
import com.c3.logitrack.model.MovimientoRequest;
import com.c3.logitrack.repository.BodegaRepository;
import com.c3.logitrack.repository.MovimientoRepository;
import com.c3.logitrack.repository.ProductoRepository;
import com.c3.logitrack.repository.UsuarioRepository;

@Service
public class TestMovimientoServices {

    @Autowired
    private TestMovimientoRepository testmovimientorepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private BodegaRepository bodegaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;
}
