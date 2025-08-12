package cl.tuxpan.pruebaingreso.services;

import cl.tuxpan.pruebaingreso.dtos.*;
import cl.tuxpan.pruebaingreso.models.ItemModel;
import cl.tuxpan.pruebaingreso.models.ApuestaModel;
import cl.tuxpan.pruebaingreso.models.UsuarioModel;
import cl.tuxpan.pruebaingreso.repositories.ItemRepository;
import cl.tuxpan.pruebaingreso.repositories.ApuestaRepository;
import cl.tuxpan.pruebaingreso.repositories.UsuarioRepository;
import cl.tuxpan.pruebaingreso.services.interfaces.FrontService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class FrontServiceImpl implements FrontService {

  ItemRepository itemRepository;
  ApuestaRepository apuestaRepository;
  UsuarioRepository usuarioRepository;

  FrontServiceImpl(
      ItemRepository itemRepository,
      ApuestaRepository apuestaRepository,
      UsuarioRepository usuarioRepository) {
    this.itemRepository = itemRepository;
    this.apuestaRepository = apuestaRepository;
    this.usuarioRepository = usuarioRepository;
  }

  @Override
  public ResItemDto addItem(ReqAddItemDto reqAddItemDto) {
    log.warn("addItem: {}", reqAddItemDto);
    ItemModel item =
        itemRepository.save(new ItemModel(null, reqAddItemDto.name(), Collections.emptyList()));
    return new ResItemDto(item.getId(), item.getName(), Collections.emptyList());
  }

  @Override
  public ResGetItemsDto getItems() {
    return new ResGetItemsDto(
        itemRepository.findAll().stream()
            .map(
                itemModel ->
                    new ResItemDto(
                        itemModel.getId(),
                        itemModel.getName(),
                        itemModel.getApuestas().stream().map(ApuestaModel::getId).toList()))
            .toList());
  }

  @Override
  public ResItemDto getItem(Integer id) {
    return itemRepository
        .findById(id)
        .map(
            itemModel ->
                new ResItemDto(
                    itemModel.getId(),
                    itemModel.getName(),
                    itemModel.getApuestas().stream().map(ApuestaModel::getId).toList()))
        .orElse(null);
  }

  /*@Override
  public ResApuestaDto addApuesta(ReqAddApuestaDto reqAddApuestaDto) {
    Optional<ItemModel> itemModel = itemRepository.findById(reqAddApuestaDto.itemId());
    ItemModel item = itemModel.orElseThrow();

    Optional<UsuarioModel> usuarioModel =
        usuarioRepository.findByName(reqAddApuestaDto.usuarioNombre());

    UsuarioModel usuario =
        usuarioModel.orElseGet(
            () ->
                usuarioRepository.save(
                    new UsuarioModel(null, reqAddApuestaDto.usuarioNombre(), new ArrayList<>())));

    ApuestaModel apuesta =
        apuestaRepository.save(new ApuestaModel(null, reqAddApuestaDto.montoApuesta(), usuario, item));

    return new ResApuestaDto(apuesta.getId(), apuesta.getAmount());
  }*/

  @Override
  public ResApuestaDto addApuesta(ReqAddApuestaDto reqAddApuestaDto) {
    log.info("addApuesta: {}", reqAddApuestaDto);

    // Validación adicional de lógica de negocio si es necesaria
    if (reqAddApuestaDto.montoApuesta() <= 0) {
      throw new IllegalArgumentException("El monto debe ser positivo");
    }

    Optional<ItemModel> itemModel = itemRepository.findById(reqAddApuestaDto.itemId());
    ItemModel item = itemModel.orElseThrow(() ->
            new IllegalArgumentException("Item no encontrado con ID: " + reqAddApuestaDto.itemId()));

    Optional<UsuarioModel> usuarioModel =
            usuarioRepository.findByName(reqAddApuestaDto.usuarioNombre());

    UsuarioModel usuario =
            usuarioModel.orElseGet(
                    () ->
                            usuarioRepository.save(
                                    new UsuarioModel(null, reqAddApuestaDto.usuarioNombre(), new ArrayList<>())));

    ApuestaModel apuesta =
            apuestaRepository.save(new ApuestaModel(null, reqAddApuestaDto.montoApuesta(), usuario, item));

    return new ResApuestaDto(apuesta.getId(), apuesta.getAmount());
  }

  @Override
  public ResWinnerDto getWinner(Integer id) {
    Optional<ApuestaModel> apuestaModel = apuestaRepository.findMaxBid(id);
    return apuestaModel
        .map(
            apuesta ->
                new ResWinnerDto(
                    apuesta.getItem().getId(),
                    apuesta.getItem().getName(),
                    apuesta.getUsuario().getId(),
                    apuesta.getUsuario().getName(),
                    apuesta.getAmount()))
        .orElse(null);
  }

  // Parte 3: Optimizar getWinner
  // Nuevo método optimizado
  public ResWinnerDto getWinnerOptimized(Integer id) {
    log.info("getWinnerOptimized: {}", id);
    return apuestaRepository.findMaxBidOptimized(id).orElse(null);
  }

  @Override
  public ResTotalMontoDto getTotalMontoByUsuario(Integer usuarioId) {
    log.info("getTotalMontoByUsuario: {}", usuarioId);

    Optional<UsuarioModel> usuarioModel = usuarioRepository.findById(usuarioId);
    if (usuarioModel.isEmpty()) {
      log.warn("Usuario no encontrado con ID: {}", usuarioId);
      return null;
    }

    UsuarioModel usuario = usuarioModel.get();
    Optional<Integer> totalMontoOpt = apuestaRepository.findTotalMontoByUsuarioId(usuarioId);

    // Si no tiene apuestas, el total es 0
    Integer totalMonto = totalMontoOpt.orElse(0);

    return new ResTotalMontoDto(usuario.getId(), usuario.getName(), totalMonto);
  }

  @Override
  public List<ResApuestaDto> getAllApuestas() {
    return apuestaRepository.findAll().stream()
            .map(apuesta -> new ResApuestaDto(apuesta.getId(), apuesta.getAmount()))
            .toList();
  }

}
