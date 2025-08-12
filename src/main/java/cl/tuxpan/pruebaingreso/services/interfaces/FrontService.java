package cl.tuxpan.pruebaingreso.services.interfaces;

import cl.tuxpan.pruebaingreso.dtos.*;

import java.util.List;

public interface FrontService {
  ResItemDto addItem(ReqAddItemDto reqAddItemDto);

  ResGetItemsDto getItems();

  ResItemDto getItem(Integer id);

  ResApuestaDto addApuesta(ReqAddApuestaDto reqAddApuestaDto);

  ResWinnerDto getWinner(Integer id);

  ResTotalMontoDto getTotalMontoByUsuario(Integer usuarioId);

  // Parte 3: Optimizar getWinner
  // Nuevo método optimizado
  ResWinnerDto getWinnerOptimized(Integer itemId);

  // Parte 5: Web
  List<ResApuestaDto> getAllApuestas();

}
