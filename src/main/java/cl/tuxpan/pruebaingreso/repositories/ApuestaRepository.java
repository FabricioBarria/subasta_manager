package cl.tuxpan.pruebaingreso.repositories;

import cl.tuxpan.pruebaingreso.dtos.ResWinnerDto;
import cl.tuxpan.pruebaingreso.models.ApuestaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ApuestaRepository extends JpaRepository<ApuestaModel, Integer> {

  // Parte 1: Se agrega metodo para obtenener el monto total apostado por id de usuario
  @Query("SELECT SUM(a.amount) FROM ApuestaModel a WHERE a.usuario.id = ?1")
  Optional<Integer> findTotalMontoByUsuarioId(Integer usuarioId);


  // Parte 3:
  /*@Query("select p from ApuestaModel p where p.item.id = ?1 order by p.amount DESC LIMIT 1")
  Optional<ApuestaModel> findMaxBid(Integer id);*/

  //  PROBLEMAS DE PERFORMANCE IDENTIFICADOS:
  // 1. La query actual hace múltiples JOINs implícitos (N+1 problem)
  // 2. No hay índices en la base de datos
  // 3. Se cargan objetos completos cuando solo necesitamos datos específicos

  // OPTIMIZACIÓN 1: MEJORAR LA QUERY CON FETCH JOINS
  // Archivo: src/main/java/cl/tuxpan/pruebaingreso/repositories/ApuestaRepository.java
  // Reemplazar el método findMaxBid existente:

  @Query("SELECT a FROM ApuestaModel a " +
          "JOIN FETCH a.usuario " +
          "JOIN FETCH a.item " +
          "WHERE a.item.id = ?1 " +
          "ORDER BY a.amount DESC " +
          "LIMIT 1")
  Optional<ApuestaModel> findMaxBid(Integer id);

  // OPTIMIZACIÓN 2: QUERY DIRECTA SIN CARGAR ENTIDADES COMPLETAS
  // Método alternativo más eficiente (agregar al ApuestaRepository):
  @Query("SELECT NEW cl.tuxpan.pruebaingreso.dtos.ResWinnerDto(" +
          "a.item.id, a.item.name, a.usuario.id, a.usuario.name, a.amount) " +
          "FROM ApuestaModel a " +
          "WHERE a.item.id = ?1 " +
          "ORDER BY a.amount DESC " +
          "LIMIT 1")
  Optional<ResWinnerDto> findMaxBidOptimized(Integer id);

  //Parte 4: Implementación del Job CRON
  // 2. CREAR QUERY EN ApuestaRepository PARA ENCONTRAR USUARIOS CON CARACTERES ESPECIALES
  // Archivo: src/main/java/cl/tuxpan/pruebaingreso/repositories/ApuestaRepository.java
  // Agregar estos métodos:

  //@Query("SELECT a FROM ApuestaModel a WHERE a.usuario.name ~ '[^a-zA-Z0-9\\s]'")
  //List<ApuestaModel> findApuestasWithSpecialCharacters();

  @Query(value = "SELECT * FROM subasta_apuesta a JOIN subasta_usuario u ON a.apuesta_usuario_id = u.usuario_id WHERE u.usuario_nombre ~ '[^a-zA-Z0-9\\s]'", nativeQuery = true)
  List<ApuestaModel> findApuestasWithSpecialCharacters();


  //@Modifying
  //@Query("DELETE FROM ApuestaModel a WHERE a.usuario.name ~ '[^a-zA-Z0-9\\s]'")
  //int deleteApuestasWithSpecialCharacters();

  @Modifying
  @Query(value = "DELETE FROM subasta_apuesta a USING subasta_usuario u WHERE a.apuesta_usuario_id = u.usuario_id AND u.usuario_nombre ~ '[^a-zA-Z0-9\\s]'", nativeQuery = true)
  int deleteApuestasWithSpecialCharacters();


}
