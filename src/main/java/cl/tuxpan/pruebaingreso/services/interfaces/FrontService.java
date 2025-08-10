package cl.tuxpan.pruebaingreso.services.interfaces;

import cl.tuxpan.pruebaingreso.dtos.*;

public interface FrontService {
  ResItemDto addItem(ReqAddItemDto reqAddItemDto);

  ResGetItemsDto getItems();

  ResItemDto getItem(Integer id);

  ResApuestaDto addApuesta(ReqAddApuestaDto reqAddApuestaDto);

  ResWinnerDto getWinner(Integer id);
}
