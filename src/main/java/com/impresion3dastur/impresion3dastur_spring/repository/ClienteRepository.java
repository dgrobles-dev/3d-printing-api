package com.impresion3dastur.impresion3dastur_spring.repository;

import com.impresion3dastur.impresion3dastur_spring.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {


    //  Consultas Derivadas (Spring Data JPA)
    /**
     * Busca un cliente por su email.
     *
     * @param email El email del cliente a buscar.
     * @return Un Optional que contiene el cliente si se encuentra, o un Optional vacío si no.
     */
    Optional<Cliente> findByEmail(String email);

    /**
     * Busca clientes por su nombre.
     *
     * @param nombre El nombre de los clientes a buscar.
     * @return Una lista de clientes con el nombre especificado.
     */
    List<Cliente> findByNombre(String nombre);

    /**
     * Busca clientes por su nombre y apellido.
     *
     * @param nombre   El nombre de los clientes a buscar.
     * @param apellido El apellido de los clientes a buscar.
     * @return Una lista de clientes con el nombre y apellido especificados.
     */
    List<Cliente> findByNombreAndApellido(String nombre, String apellido);


    //  Consultas JPQL con @Query

    /**
     * Busca clientes cuyo nombre contenga una cadena específica (case-insensitive).
     *
     * @param cadena La cadena a buscar en el nombre del cliente.
     * @return Una lista de clientes cuyo nombre contiene la cadena especificada.
     */
    @Query("SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :cadena, '%'))")
    List<Cliente> findByNombreContainingIgnoreCase(@Param("cadena") String cadena);

    /**
     * Busca todos los clientes ordenados por apellido (ascendente).
     *
     * @return Una lista de todos los clientes, ordenados por apellido.
     */
    @Query("SELECT c FROM Cliente c ORDER BY c.apellido ASC")
    List<Cliente> findAllOrderByApellidoAsc();

    /**
     * Cuenta el número de clientes con un nombre específico (case-sensitive).
     *
     * @param nombre El nombre de los clientes a contar.
     * @return El número de clientes con el nombre especificado.
     */
    @Query("SELECT COUNT(c) FROM Cliente c WHERE c.nombre = :nombre")
    Long countByNombre(@Param("nombre") String nombre);

    //  Método de ordenamiento (derivado)
    List<Cliente> findAllByOrderByApellidoAsc();

    /**
     * Busca clientes que coincidan con el nombre y apellido especificados,
     * o con el email especificado.
     *
     * @param nombre   El nombre a buscar.
     * @param apellido El apellido a buscar.
     * @param email    El email a buscar.
     * @return Una lista de clientes que cumplen con la condición OR.
     */
    @Query("SELECT c FROM Cliente c WHERE (c.nombre = :nombre AND c.apellido = :apellido) OR c.email = :email")
    List<Cliente> findByNombreApellidoOrEmail(
            @Param("nombre") String nombre,
            @Param("apellido") String apellido,
            @Param("email") String email);

    /**
     * Busca clientes que contengan una cadena en su nombre (case-insensitive)
     * Y cuyo email contenga otra cadena (case-insensitive)
     * Y que hayan realizado al menos un pedido.
     *
     * @param nombreCadena La cadena a buscar en el nombre.
     * @param emailCadena  La cadena a buscar en el email.
     * @return Una lista de clientes que cumplen con todos los criterios.
     */
    @Query("SELECT c FROM Cliente c " +
            "WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombreCadena, '%')) " +
            "AND LOWER(c.email) LIKE LOWER(CONCAT('%', :emailCadena, '%')) " +
            "AND EXISTS (SELECT p FROM Pedido p WHERE p.cliente.idCliente = c.idCliente)")
    List<Cliente> findByNombreAndEmailContainingAndHasPedidos(
            @Param("nombreCadena") String nombreCadena,
            @Param("emailCadena") String emailCadena);

    /**
     * Busca los nombres y apellidos de los clientes que tienen al menos un pedido
     * con un total superior a un valor específico, ordenados por apellido.
     * Retorna una lista de arrays de Object con [nombre, apellido].
     *
     * @param totalMinimo El valor mínimo del total del pedido.
     * @return Una lista de arrays de Object conteniendo nombre y apellido de los clientes.
     */
    @Query("SELECT c.nombre, c.apellido FROM Cliente c " +
            "WHERE EXISTS (SELECT p FROM Pedido p WHERE p.cliente.idCliente = c.idCliente AND p.total > :totalMinimo) " +
            "ORDER BY c.apellido ASC")
    List<Object[]> findClientesConPedidosTotalMayorQueOrdenadoPorApellido(
            @Param("totalMinimo") Double totalMinimo);

    /**
     * Busca clientes que no tienen ningún pedido asociado.
     *
     * @return Una lista de clientes sin pedidos.
     */
    @Query("SELECT c FROM Cliente c WHERE NOT EXISTS (SELECT p FROM Pedido p WHERE p.cliente.idCliente = c.idCliente)")
    List<Cliente> findClientesSinPedidos();

    /**
     * Busca clientes cuyo nombre contenga una cadena (case-insensitive).
     *
     * @param nombreContenido Cadena a buscar en el nombre del cliente.
     * @return Una lista de clientes cuyo nombre contiene la cadena especificada.
     */
    @Query("SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombreContenido, '%'))")
    List<Cliente> findClientesPorNombrePedidoFechaLocalidadOrdenadoPorCantidadPedidos(
            @Param("nombreContenido") String nombreContenido);
}