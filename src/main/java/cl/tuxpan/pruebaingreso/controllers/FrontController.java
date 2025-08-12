package cl.tuxpan.pruebaingreso.controllers;

import cl.tuxpan.pruebaingreso.dtos.*;
import cl.tuxpan.pruebaingreso.services.CleanupService;
import cl.tuxpan.pruebaingreso.services.interfaces.FrontService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class FrontController {

  FrontService frontService;
  CleanupService cleanupService;

  FrontController(FrontService frontService) {
    this.frontService = frontService;
  }

  // 1: Crear un Item
  @PostMapping("/item")
  public ResItemDto addItem(@RequestBody ReqAddItemDto reqAddItemDto) {
    return frontService.addItem(reqAddItemDto);
  }

  @GetMapping("/item/{id}")
  public ResItemDto getItem(@PathVariable Integer id) {
    return frontService.getItem(id);
  }

  @GetMapping("/item")
  public ResGetItemsDto getItems() {
    return frontService.getItems();
  }

  /*@PostMapping("/apuesta")
  public ResApuestaDto addApuesta(@RequestBody ReqAddApuestaDto reqAddApuestaDto) {
    return frontService.addApuesta(reqAddApuestaDto);
  }*/

  @PostMapping("/apuesta")
  public ResApuestaDto addApuesta(@Valid @RequestBody ReqAddApuestaDto reqAddApuestaDto) {
    return frontService.addApuesta(reqAddApuestaDto);
  }

  @GetMapping("/winner/{itemId}")
  public ResWinnerDto getWinner(@PathVariable Integer itemId) {
    return frontService.getWinner(itemId);
  }

  // Parte 3: Optimizar getWinner
  // Se crea metodo optimizado
  @GetMapping("/winner-optimized/{itemId}")
  public ResWinnerDto getWinnerOptimized(@PathVariable Integer itemId) {
    return frontService.getWinnerOptimized(itemId);
  }

  // Parte 1
  @GetMapping("/usuario/{usuarioId}/monto-total")
  public ResTotalMontoDto getTotalMontoByUsuario(@PathVariable Integer usuarioId) {
    return frontService.getTotalMontoByUsuario(usuarioId);
  }

  // Parte 4
  // Para realizar prueba manual de eliminar registros con caracteres especiales
  @PostMapping("/admin/cleanup")
  public ResponseEntity<String> manualCleanup() {
    cleanupService.cleanupCorruptedBets();
    return ResponseEntity.ok("Limpieza ejecutada manualmente");
  }
}
