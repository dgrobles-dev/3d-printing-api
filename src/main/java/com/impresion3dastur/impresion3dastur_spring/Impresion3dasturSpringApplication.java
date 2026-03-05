package com.impresion3dastur.impresion3dastur_spring;

import com.impresion3dastur.impresion3dastur_spring.model.Usuario;
import com.impresion3dastur.impresion3dastur_spring.repository.UsuarioRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;
import com.impresion3dastur.impresion3dastur_spring.dto.*;
import com.impresion3dastur.impresion3dastur_spring.service.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import com.impresion3dastur.impresion3dastur_spring.model.NombreRol; // Importar NombreRol
import com.impresion3dastur.impresion3dastur_spring.model.Rol;       // Importar Rol
import com.impresion3dastur.impresion3dastur_spring.repository.RolRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Impresion3dasturSpringApplication {



	public static void main(String[] args) {
		SpringApplication.run(Impresion3dasturSpringApplication.class, args);
	}

	@Autowired
	private ClienteService clienteService;
	@Autowired
	private PedidoService pedidoService;
	@Autowired
	private TiendaService tiendaService;
	@Autowired
	private LocalidadService localidadService;
	@Autowired
	private EmpleadoService empleadoService;
	@Autowired
	private Impresion3DService impresion3DService;



	@Bean
	CommandLineRunner run(RolRepository rolRepository,
						  UsuarioRepository usuarioRepository,
						  PasswordEncoder passwordEncoder) {

		return args -> {


			if (rolRepository.findByNombre(NombreRol.ROLE_CLIENTE).isEmpty()) {
				rolRepository.save(new Rol(NombreRol.ROLE_CLIENTE));
			}
			if (rolRepository.findByNombre(NombreRol.ROLE_GESTOR).isEmpty()) {
				rolRepository.save(new Rol(NombreRol.ROLE_GESTOR));
			}
			System.out.println("Roles de seguridad inicializados.");

			//========================
			// Solo creamos el gestor si no existe.
			if (usuarioRepository.findByEmail("gestor@impresion3dastur.com").isEmpty()) {
				Usuario gestor = new Usuario();
				gestor.setEmail("gestor@impresion3dastur.com");
				// ¡Contraseña encriptada! Usa una fácil de recordar para la demo.
				gestor.setPassword(passwordEncoder.encode("demo1234"));

				// Asignar el Rol de Gestor
				Rol rolGestor = rolRepository.findByNombre(NombreRol.ROLE_GESTOR)
						.orElseThrow(() -> new RuntimeException("Error: Rol GESTOR no encontrado."));
				gestor.setRoles(Collections.singleton(rolGestor));

				usuarioRepository.save(gestor);
				System.out.println("Gestor de prueba creado: gestor@impresion3dastur.com / demo1234");
			}


			//=======CREACIÓN DE ENTIDADES PARA LUEGO USAR MÉTODOS===========

			// Crear Localidad
			LocalidadDTO localidadDto1 = new LocalidadDTO();
			localidadDto1.setNombre("Oviedo");
			localidadDto1.setCodigoPostal("33001");
			LocalidadDTO localidadOviedo = localidadService.crearLocalidad(localidadDto1);

			LocalidadDTO localidadDto2 = new LocalidadDTO();
			localidadDto2.setNombre("Gijón");
			localidadDto2.setCodigoPostal("33201");
			LocalidadDTO localidadGijon = localidadService.crearLocalidad(localidadDto2);

			LocalidadDTO localidadDto3 = new LocalidadDTO();
			localidadDto3.setNombre("Avilés");
			localidadDto3.setCodigoPostal("33401");
			LocalidadDTO localidadAviles = localidadService.crearLocalidad(localidadDto3);

			LocalidadDTO localidadDto4 = new LocalidadDTO();
			localidadDto4.setNombre("Mieres");
			localidadDto4.setCodigoPostal("33600");
			LocalidadDTO localidadMieres = localidadService.crearLocalidad(localidadDto4);

			LocalidadDTO localidadDto5 = new LocalidadDTO();
			localidadDto5.setNombre("Langreo");
			localidadDto5.setCodigoPostal("33900");
			LocalidadDTO localidadLangreo = localidadService.crearLocalidad(localidadDto5);

// Crear Tienda
			TiendaDTO tiendaDto1 = new TiendaDTO();
			tiendaDto1.setNombre("Tienda Oviedo Centro");
			tiendaDto1.setEmail("oviedo.centro@tienda.com");
			tiendaDto1.setDireccion("Calle Uria, 1");
			tiendaDto1.setTelefono("985123456");
			tiendaDto1.setLocalidadId(localidadOviedo.getIdLocalidad());
			TiendaDTO tiendaOviedoCentroDto = tiendaService.crearTienda(tiendaDto1);

			TiendaDTO tiendaDto2 = new TiendaDTO();
			tiendaDto2.setNombre("Tienda Gijón Playa");
			tiendaDto2.setEmail("gijon.playa@tienda.com");
			tiendaDto2.setDireccion("Paseo de Begoña, 10");
			tiendaDto2.setTelefono("985654321");
			tiendaDto2.setLocalidadId(localidadGijon.getIdLocalidad());
			TiendaDTO tiendaGijonPlayaDto = tiendaService.crearTienda(tiendaDto2);

			TiendaDTO tiendaDto3 = new TiendaDTO();
			tiendaDto3.setNombre("Tienda Avilés Centro");
			tiendaDto3.setEmail("aviles.centro@tienda.com");
			tiendaDto3.setDireccion("Calle San Francisco, 5");
			tiendaDto3.setTelefono("985987654");
			tiendaDto3.setLocalidadId(localidadAviles.getIdLocalidad());
			TiendaDTO tiendaAvilesCentroDto = tiendaService.crearTienda(tiendaDto3);

			TiendaDTO tiendaDto4 = new TiendaDTO();
			tiendaDto4.setNombre("Tienda Mieres Norte");
			tiendaDto4.setEmail("mieres.norte@tienda.com");
			tiendaDto4.setDireccion("Avenida de la Libertad, 22");
			tiendaDto4.setTelefono("985112233");
			tiendaDto4.setLocalidadId(localidadMieres.getIdLocalidad());
			TiendaDTO tiendaMieresNorteDto = tiendaService.crearTienda(tiendaDto4);

			TiendaDTO tiendaDto5 = new TiendaDTO();
			tiendaDto5.setNombre("Tienda Langreo Centro");
			tiendaDto5.setEmail("langreo.centro@tienda.com");
			tiendaDto5.setDireccion("Calle Mayor, 30");
			tiendaDto5.setTelefono("985445566");
			tiendaDto5.setLocalidadId(localidadLangreo.getIdLocalidad());
			TiendaDTO tiendaLangreoCentroDto = tiendaService.crearTienda(tiendaDto5);

// Crear Empleado
			EmpleadoDTO empleadoDto1 = new EmpleadoDTO();
			empleadoDto1.setNombre("Ana");
			empleadoDto1.setApellido("García");
			empleadoDto1.setEmail("ana.garcia@example.com");
			empleadoDto1.setTelefono("666555444");
			empleadoDto1.setCargo("Vendedor");
			empleadoDto1.setTiendaId(tiendaOviedoCentroDto.getIdTienda());
			EmpleadoDTO empleadoAnaGarcia = empleadoService.crearEmpleado(empleadoDto1);

			EmpleadoDTO empleadoDto2 = new EmpleadoDTO();
			empleadoDto2.setNombre("Carlos");
			empleadoDto2.setApellido("López");
			empleadoDto2.setEmail("carlos.lopez@example.com");
			empleadoDto2.setTelefono("654321789");
			empleadoDto2.setCargo("Gerente");
			empleadoDto2.setTiendaId(tiendaGijonPlayaDto.getIdTienda());
			EmpleadoDTO empleadoCarlosLopez = empleadoService.crearEmpleado(empleadoDto2);

			EmpleadoDTO empleadoDto3 = new EmpleadoDTO();
			empleadoDto3.setNombre("Sofía");
			empleadoDto3.setApellido("Martínez");
			empleadoDto3.setEmail("sofia.martinez@example.com");
			empleadoDto3.setTelefono("601234567");
			empleadoDto3.setCargo("Cajero");
			empleadoDto3.setTiendaId(tiendaAvilesCentroDto.getIdTienda());
			EmpleadoDTO empleadoSofiaMartinez = empleadoService.crearEmpleado(empleadoDto3);

			EmpleadoDTO empleadoDto4 = new EmpleadoDTO();
			empleadoDto4.setNombre("Javier");
			empleadoDto4.setApellido("Fernández");
			empleadoDto4.setEmail("javier.fernandez@example.com");
			empleadoDto4.setTelefono("678901234");
			empleadoDto4.setCargo("Vendedor");
			empleadoDto4.setTiendaId(tiendaMieresNorteDto.getIdTienda());
			EmpleadoDTO empleadoJavierFernandez = empleadoService.crearEmpleado(empleadoDto4);

			EmpleadoDTO empleadoDto5 = new EmpleadoDTO();
			empleadoDto5.setNombre("Elena");
			empleadoDto5.setApellido("Sánchez");
			empleadoDto5.setEmail("elena.sanchez@example.com");
			empleadoDto5.setTelefono("643210987");
			empleadoDto5.setCargo("Gerente");
			empleadoDto5.setTiendaId(tiendaLangreoCentroDto.getIdTienda());
			EmpleadoDTO empleadoElenaSanchez = empleadoService.crearEmpleado(empleadoDto5);

// Crear Clientes
			ClienteDTO cliente1 = new ClienteDTO();
			cliente1.setNombre("Juan");
			cliente1.setApellido("Pérez");
			cliente1.setEmail("juan.perez@example.com");
			cliente1.setTelefono("123456789");
			cliente1.setDireccion("Calle Principal, 1");
			ClienteDTO nuevoCliente1 = clienteService.crearCliente(cliente1);

			ClienteDTO cliente2 = new ClienteDTO();
			cliente2.setNombre("María");
			cliente2.setApellido("Gómez");
			cliente2.setEmail("maria.gomez@example.com");
			cliente2.setTelefono("987654321");
			cliente2.setDireccion("Avenida Secundaria, 2");
			ClienteDTO nuevoCliente2 = clienteService.crearCliente(cliente2);

			ClienteDTO cliente3 = new ClienteDTO();
			cliente3.setNombre("Pedro");
			cliente3.setApellido("López");
			cliente3.setEmail("pedro.lopez@example.com");
			cliente3.setTelefono("112233445");
			cliente3.setDireccion("Travesía Tercera, 3");
			ClienteDTO nuevoCliente3 = clienteService.crearCliente(cliente3);

			ClienteDTO cliente4 = new ClienteDTO();
			cliente4.setNombre("Sofía");
			cliente4.setApellido("Ruiz");
			cliente4.setEmail("sofia.ruiz@example.com");
			cliente4.setTelefono("556677889");
			cliente4.setDireccion("Plaza Central, 4");
			ClienteDTO nuevoCliente4 = clienteService.crearCliente(cliente4);

			ClienteDTO cliente5 = new ClienteDTO();
			cliente5.setNombre("Javier");
			cliente5.setApellido("Sánchez");
			cliente5.setEmail("javier.sanchez@example.com");
			cliente5.setTelefono("998877665");
			cliente5.setDireccion("Ronda del Sur, 5");
			ClienteDTO nuevoCliente5 = clienteService.crearCliente(cliente5);

			// Crear Pedido 1
			PedidoDTO pedido1 = new PedidoDTO();
			pedido1.setClienteId(nuevoCliente1.getIdCliente());
			pedido1.setTiendaId(tiendaOviedoCentroDto.getIdTienda()); // Usando una de las tiendas creadas anteriormente
			pedido1.setFechaPedido(LocalDate.now());
			pedido1.setEstado("Pendiente");
			pedido1.setTotal(100.0);
			PedidoDTO nuevoPedido1 = pedidoService.crearPedido(pedido1);
			Long pedidoId1 = nuevoPedido1.getIdPedido();  // Obtener el ID del pedido creado

// Crear Impresion3D para Pedido 1
			Impresion3DDTO impresion3DDto1 = new Impresion3DDTO();
			impresion3DDto1.setImpresion("Objeto Decorativo 1");
			impresion3DDto1.setColor("Rojo");
			impresion3DDto1.setMaterial("PLA");
			impresion3DDto1.setDimensiones("10x10x5 cm");
			impresion3DDto1.setDescripcion("Figura geométrica 1");
			impresion3DDto1.setPrecio(25.0);
			impresion3DDto1.setPedidoId(pedidoId1); // Asignar al pedido creado
			Impresion3DDTO impresionCreada1 = impresion3DService.crearImpresion(impresion3DDto1);

// Crear Pedido 2
			PedidoDTO pedido2 = new PedidoDTO();
			pedido2.setClienteId(nuevoCliente2.getIdCliente());
			pedido2.setTiendaId(tiendaGijonPlayaDto.getIdTienda()); // Usando otra tienda
			pedido2.setFechaPedido(LocalDate.now().plusDays(1));
			pedido2.setEstado("En Proceso");
			pedido2.setTotal(75.50);
			PedidoDTO nuevoPedido2 = pedidoService.crearPedido(pedido2);
			Long pedidoId2 = nuevoPedido2.getIdPedido();

// Crear Impresion3D para Pedido 2
			Impresion3DDTO impresion3DDto2 = new Impresion3DDTO();
			impresion3DDto2.setImpresion("Soporte Móvil 2");
			impresion3DDto2.setColor("Azul");
			impresion3DDto2.setMaterial("ABS");
			impresion3DDto2.setDimensiones("8x6x4 cm");
			impresion3DDto2.setDescripcion("Soporte ergonómico para teléfono");
			impresion3DDto2.setPrecio(18.99);
			impresion3DDto2.setPedidoId(pedidoId2);
			Impresion3DDTO impresionCreada2 = impresion3DService.crearImpresion(impresion3DDto2);

// Crear Pedido 3
			PedidoDTO pedido3 = new PedidoDTO();
			pedido3.setClienteId(nuevoCliente3.getIdCliente());
			pedido3.setTiendaId(tiendaAvilesCentroDto.getIdTienda()); // Usando una tercera tienda
			pedido3.setFechaPedido(LocalDate.now().plusDays(2));
			pedido3.setEstado("Completado");
			pedido3.setTotal(120.00);
			PedidoDTO nuevoPedido3 = pedidoService.crearPedido(pedido3);
			Long pedidoId3 = nuevoPedido3.getIdPedido();

// Crear Impresion3D para Pedido 3
			Impresion3DDTO impresion3DDto3 = new Impresion3DDTO();
			impresion3DDto3.setImpresion("Llavero Personalizado 3");
			impresion3DDto3.setColor("Verde");
			impresion3DDto3.setMaterial("PETG");
			impresion3DDto3.setDimensiones("3x3x0.5 cm");
			impresion3DDto3.setDescripcion("Llavero con iniciales");
			impresion3DDto3.setPrecio(12.50);
			impresion3DDto3.setPedidoId(pedidoId3);
			Impresion3DDTO impresionCreada3 = impresion3DService.crearImpresion(impresion3DDto3);

// Impresión por consola de que se han creado.
			System.out.println("Localidad creada (Oviedo): " + localidadOviedo);
			System.out.println("Tienda creada (Oviedo Centro): " + tiendaOviedoCentroDto);
			System.out.println("Empleado creado (Ana García): " + empleadoAnaGarcia);
			System.out.println("Cliente creado (Juan Pérez): " + nuevoCliente1);
			System.out.println("Pedido creado 1: " + nuevoPedido1);
			System.out.println("Impresion3D creada 1: " + impresionCreada1);

			System.out.println("Cliente creado (María Gómez): " + nuevoCliente2);
			System.out.println("Tienda creada (Gijón Playa): " + tiendaGijonPlayaDto);
			System.out.println("Pedido creado 2: " + nuevoPedido2);
			System.out.println("Impresion3D creada 2: " + impresionCreada2);

			System.out.println("Cliente creado (Pedro López): " + nuevoCliente3);
			System.out.println("Tienda creada (Avilés Centro): " + tiendaAvilesCentroDto);
			System.out.println("Pedido creado 3: " + nuevoPedido3);
			System.out.println("Impresion3D creada 3: " + impresionCreada3);

			// ==================== Métodos de CLIENTE ====================
			System.out.println("\n--- Métodos de Cliente ---");

			// 1. Obtener todos los clientes
			System.out.println("\n1. Obtener todos los clientes:");
			try {
				List<ClienteDTO> todosLosClientes = clienteService.obtenerTodosLosClientes();
				todosLosClientes.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todos los clientes: " + e.getMessage());
			}

			// 2. Obtener cliente por ID
			System.out.println("\n2. Obtener cliente por ID (ID del cliente creado):");
			try {
				ClienteDTO clientePorId = clienteService.obtenerClientePorId(nuevoCliente1.getIdCliente());
				System.out.println(clientePorId);
			} catch (Exception e) {
				System.err.println("Error al obtener cliente por ID: " + e.getMessage());
			}

			// 3. Obtener cliente por Email
			System.out.println("\n3. Obtener cliente por Email (email del cliente creado):");
			try {
				ClienteDTO clientePorEmail = clienteService.obtenerClientePorEmail(nuevoCliente1.getEmail());
				System.out.println(clientePorEmail);
			} catch (Exception e) {
				System.err.println("Error al obtener cliente por Email: " + e.getMessage());
			}

			// 4. Obtener clientes por nombre
			System.out.println("\n4. Obtener clientes por nombre (nombre del cliente creado):");
			try {
				List<ClienteDTO> clientesPorNombre = clienteService.obtenerClientesPorNombre(nuevoCliente1.getNombre());
				clientesPorNombre.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener clientes por nombre: " + e.getMessage());
			}

			// 5. Obtener clientes por nombre ignorando mayúsculas
			System.out.println("\n5. Obtener clientes por nombre ignorando mayúsculas (nombre del cliente creado en minúsculas):");
			try {
				List<ClienteDTO> clientesPorNombreIgnoreCase = clienteService.obtenerClientesPorNombreIgnoreCase(nuevoCliente1.getNombre().toLowerCase());
				clientesPorNombreIgnoreCase.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener clientes por nombre ignorando mayúsculas: " + e.getMessage());
			}

			// 6. Obtener clientes ordenados por apellido
			System.out.println("\n6. Obtener clientes ordenados por apellido:");
			try {
				List<ClienteDTO> clientesOrdenadosPorApellido = clienteService.obtenerClientesOrdenadosPorApellido();
				clientesOrdenadosPorApellido.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener clientes ordenados por apellido: " + e.getMessage());
			}

			// 7. Contar clientes por nombre
			System.out.println("\n7. Contar clientes por nombre (nombre del cliente creado):");
			try {
				Long cantidadClientesConNombre = clienteService.contarClientesPorNombre(nuevoCliente1.getNombre());
				System.out.println("Cantidad de clientes con el nombre '" + nuevoCliente1.getNombre() + "': " + cantidadClientesConNombre);
			} catch (Exception e) {
				System.err.println("Error al contar clientes por nombre: " + e.getMessage());
			}

			// 8. Buscar clientes por nombre y apellido o email
			System.out.println("\n8. Buscar clientes por nombre y apellido o email:");
			try {
				List<ClienteDTO> clientesEncontrados = clienteService.buscarClientesPorNombreApellidoOEmail(nuevoCliente1.getNombre(), nuevoCliente1.getApellido(), "no_existe@email.com");
				System.out.println("Clientes encontrados: " + clientesEncontrados);
			} catch (Exception e) {
				System.err.println("Error al buscar clientes por nombre y apellido o email: " + e.getMessage());
			}

			// ==================== Métodos de PEDIDO ====================
			System.out.println("\n--- Métodos de Pedido ---");

			// 1. Obtener pedido por ID
			System.out.println("\n1. Obtener pedido por ID (ID del pedido creado):");
			try {
				PedidoDTO pedidoObtenidoPorId = pedidoService.obtenerPedidoPorIdDTO(pedidoId1);
				System.out.println(pedidoObtenidoPorId);
			} catch (Exception e) {
				System.err.println("Error al obtener pedido por ID: " + e.getMessage());
			}

			// 2. Obtener pedidos por fecha de pedido
			System.out.println("\n2. Obtener pedidos por fecha de pedido:");
			try {
				List<PedidoDTO> pedidosPorFecha = pedidoService.obtenerPedidosPorFechaPedidoDTO(LocalDate.now());
				pedidosPorFecha.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener pedidos por fecha de pedido: " + e.getMessage());
			}

			// 3. Obtener pedidos por Cliente ID
			System.out.println("\n3. Obtener pedidos por Cliente ID:");
			try {
				List<PedidoDTO> pedidosDeCliente = pedidoService.obtenerPedidosPorClienteIdDTO(nuevoCliente1.getIdCliente());
				pedidosDeCliente.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener pedidos por Cliente ID: " + e.getMessage());
			}

			// 4. Obtener todos los pedidos
			System.out.println("\n4. Obtener todos los pedidos:");
			try {
				List<PedidoDTO> todosLosPedidos = pedidoService.obtenerTodosLosPedidosDTO();
				todosLosPedidos.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todos los pedidos: " + e.getMessage());
			}

			// 5. Obtener pedidos entre fechas
			LocalDate fechaInicio = LocalDate.now().minusDays(7);
			LocalDate fechaFin = LocalDate.now();
			System.out.println("\n5. Obtener pedidos entre fechas " + fechaInicio + " y " + fechaFin + ":");
			try {
				List<PedidoDTO> pedidosEntreFechas = pedidoService.obtenerPedidosEntreFechasDTO(fechaInicio, fechaFin);
				pedidosEntreFechas.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener pedidos entre fechas: " + e.getMessage());
			}

			// 6. Actualizar un pedido
			System.out.println("\n6. Actualizar Pedido:");
			PedidoDTO pedidoActualizado = new PedidoDTO();
			pedidoActualizado.setIdPedido(pedidoId2); // Importante: Usa el ID del pedido que quieres actualizar
			pedidoActualizado.setClienteId(nuevoCliente1.getIdCliente());
			pedidoActualizado.setTiendaId(tiendaAvilesCentroDto.getIdTienda());  // Usa el ID de la tienda creada
			pedidoActualizado.setFechaPedido(LocalDate.now());
			pedidoActualizado.setEstado("Enviado"); // Nuevo estado
			pedidoActualizado.setTotal(120.00);    // Nuevo total
			try {
				PedidoDTO pedidoActualizadoDTO = pedidoService.actualizarPedido(pedidoId1, pedidoActualizado);
				System.out.println(pedidoActualizadoDTO);
			} catch (Exception e) {
				System.err.println("Error al actualizar pedido: " + e.getMessage());
			}

			// 7. Verificar la actualización
			System.out.println("\n7. Verificar la actualización del pedido:");
			try {
				PedidoDTO pedidoObtenidoPorId2 = pedidoService.obtenerPedidoPorIdDTO(pedidoId1);
				System.out.println(pedidoObtenidoPorId2);
			} catch (Exception e) {
				System.err.println("Error al verificar la actualización del pedido: " + e.getMessage());
			}

			// ==================== Métodos de IMPRESION3D ====================
			System.out.println("\n--- Métodos de Impresion3D ---");

			// 1. Obtener todas las impresiones 3D
			System.out.println("\n1. Obtener todas las impresiones 3D:");
			try {
				List<Impresion3DDTO> todasLasImpresiones = impresion3DService.obtenerTodasLasImpresionesDTO();
				todasLasImpresiones.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todas las impresiones 3D: " + e.getMessage());
			}

			// 2. Obtener impresión 3D por ID
			System.out.println("\n2. Obtener impresión 3D por ID (ID de la impresión creada):");
			try {
				Impresion3DDTO impresionPorId = impresion3DService.obtenerImpresionPorIdDTO(impresionCreada1.getIdImpresion());
				System.out.println(impresionPorId);
			} catch (Exception e) {
				System.err.println("Error al obtener impresión 3D por ID: " + e.getMessage());
			}

			// 3. Crear impresión 3D
			System.out.println("\n3. Crear impresión 3D:");
			Impresion3DDTO nuevaImpresion3DDTO = new Impresion3DDTO();
			nuevaImpresion3DDTO.setImpresion("Nueva Impresión");
			nuevaImpresion3DDTO.setDescripcion("Descripción de prueba");
			nuevaImpresion3DDTO.setMaterial("ABS");
			nuevaImpresion3DDTO.setColor("Azul");
			nuevaImpresion3DDTO.setDimensiones("20x20x10 cm");
			nuevaImpresion3DDTO.setPrecio(30.0);
			nuevaImpresion3DDTO.setPedidoId(pedidoId1); // Usar el ID del pedido creado anteriormente
			try {
				Impresion3DDTO impresion6 = impresion3DService.crearImpresion(nuevaImpresion3DDTO);
				System.out.println(impresionCreada2);
			} catch (Exception e) {
				System.err.println("Error al crear impresión 3D: " + e.getMessage());
			}

			// 4. Actualizar impresión 3D
			System.out.println("\n4. Actualizar impresión 3D (ID de la impresión creada):");
			Impresion3DDTO impresionActualizadaDTO = new Impresion3DDTO();
			impresionActualizadaDTO.setIdImpresion(impresionCreada1.getIdImpresion()); // Usar el ID de la impresión creada
			impresionActualizadaDTO.setImpresion("Impresión Actualizada");
			impresionActualizadaDTO.setDescripcion("Descripción actualizada");
			impresionActualizadaDTO.setMaterial("PETG");
			impresionActualizadaDTO.setColor("Verde");
			impresionActualizadaDTO.setDimensiones("25x25x15 cm");
			impresionActualizadaDTO.setPrecio(35.0);
			impresionActualizadaDTO.setPedidoId(pedidoId1); // Asegurar que el ID del pedido se mantiene o se actualiza si es necesario
			try {
				Impresion3DDTO impresionActualizada2 = impresion3DService.actualizarImpresion(impresionCreada1.getIdImpresion(), impresionActualizadaDTO);
				System.out.println(impresionActualizada2);
			} catch (Exception e) {
				System.err.println("Error al actualizar impresión 3D: " + e.getMessage());
			}

			// 5. Eliminar impresión 3D
			System.out.println("\n5. Eliminar impresión 3D (ID de la impresión creada):");
			try {
				impresion3DService.eliminarImpresion(impresionCreada1.getIdImpresion());
				System.out.println("Impresión 3D eliminada con ID: " + impresionCreada1.getIdImpresion());
			} catch (Exception e) {
				System.err.println("Error al eliminar impresión 3D: " + e.getMessage());
			}

			// 6. Obtener impresión 3D por nombre
			System.out.println("\n6. Obtener impresión 3D por nombre (nombre de una impresión creada):");
			try {
				Impresion3DDTO impresionPorNombre = impresion3DService.obtenerImpresionPorNombreDTO("Nueva Impresión");
				System.out.println(impresionPorNombre);
			} catch (Exception e) {
				System.err.println("Error al obtener impresión 3D por nombre: " + e.getMessage());
			}

			// 7. Obtener impresiones 3D por material
			System.out.println("\n7. Obtener impresiones 3D por material (material de impresiones creadas):");
			try {
				List<Impresion3DDTO> impresionesPorMaterial = impresion3DService.obtenerImpresionesPorMaterialDTO("PETG");
				impresionesPorMaterial.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener impresiones 3D por material: " + e.getMessage());
			}

			// 8. Obtener impresiones 3D por precio menor o igual
			System.out.println("\n8. Obtener impresiones 3D por precio menor o igual (precio máximo):");
			try {
				List<Impresion3DDTO> impresionesPorPrecio = impresion3DService.obtenerImpresionesPorPrecioMenorOIgualDTO(35.0);
				impresionesPorPrecio.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener impresiones 3D por precio menor o igual: " + e.getMessage());
			}

			// ==================== Métodos de EMPLEADO ====================
			System.out.println("\n--- Métodos de Empleado ---");

			// 1. Obtener todos los empleados
			System.out.println("\n1. Obtener todos los empleados:");
			try {
				List<EmpleadoDTO> todosLosEmpleados = empleadoService.obtenerTodosLosEmpleados();
				todosLosEmpleados.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todos los empleados: " + e.getMessage());
			}

			// 2. Obtener empleado por ID
			System.out.println("\n2. Obtener empleado por ID (ID del empleado creado):");
			try {
				EmpleadoDTO empleadoPorId = empleadoService.obtenerEmpleadoPorId(empleadoElenaSanchez.getIdEmpleado());
				System.out.println(empleadoPorId);
			} catch (Exception e) {
				System.err.println("Error al obtener empleado por ID: " + e.getMessage());
			}

			// 3. Obtener empleados por nombre
			System.out.println("\n3. Obtener empleados por nombre (nombre del empleado creado):");
			try {
				List<EmpleadoDTO> empleadosPorNombre = empleadoService.obtenerEmpleadosPorNombre(empleadoCarlosLopez.getNombre());
				empleadosPorNombre.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener empleados por nombre: " + e.getMessage());
			}

			// 4. Actualizar empleado
			System.out.println("\n4. Actualizar empleado (ID del empleado creado):");
			EmpleadoDTO empleadoActualizadoDTO = new EmpleadoDTO();
			empleadoActualizadoDTO.setIdEmpleado(empleadoDto3.getIdEmpleado()); // Usar el ID del empleado creado
			empleadoActualizadoDTO.setNombre("Ana"); // Actualizar el nombre
			empleadoActualizadoDTO.setApellido("García");
			empleadoActualizadoDTO.setEmail("ana.garcia@example.com");
			empleadoActualizadoDTO.setTelefono("666555444");
			empleadoActualizadoDTO.setCargo("Gerente"); // Actualizar el cargo
			empleadoActualizadoDTO.setTiendaId(empleadoActualizadoDTO.getTiendaId()); // Asegurar que el ID de la tienda se mantiene
			try {
				EmpleadoDTO empleadoActualizado = empleadoService.actualizarEmpleado(empleadoCarlosLopez.getIdEmpleado(), empleadoActualizadoDTO);
				System.out.println(empleadoActualizado);
			} catch (Exception e) {
				System.err.println("Error al actualizar empleado: " + e.getMessage());
			}

			// 5. Verificar la actualización del empleado
			System.out.println("\n5. Verificar la actualización del empleado:");
			try {
				EmpleadoDTO empleadoActualizadoVerificado = empleadoService.obtenerEmpleadoPorId(empleadoJavierFernandez.getIdEmpleado());
				System.out.println(empleadoActualizadoVerificado);
			} catch (Exception e) {
				System.err.println("Error al verificar la actualización del empleado: " + e.getMessage());
			}

			// ==================== Métodos de TIENDA ====================
			System.out.println("\n--- Métodos de Tienda ---");

			// 1. Obtener todas las tiendas
			System.out.println("\n1. Obtener todas las tiendas:");
			try {
				List<TiendaDTO> todasLasTiendas = tiendaService.obtenerTodasLasTiendasDTO();
				todasLasTiendas.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todas las tiendas: " + e.getMessage());
			}

			// 3. Crear tienda
			System.out.println("\n3. Crear tienda:");
			TiendaDTO nuevaTiendaDTO = new TiendaDTO();
			nuevaTiendaDTO.setNombre("Tienda Gijón");
			nuevaTiendaDTO.setEmail("gijon@tienda.com");
			nuevaTiendaDTO.setDireccion("Calle Corrida, 20");
			nuevaTiendaDTO.setTelefono("985234567");
			nuevaTiendaDTO.setLocalidadId(localidadOviedo.getIdLocalidad()); // Usar la localidad de Oviedo
			try {
				TiendaDTO tiendaCreadaGijon = tiendaService.crearTienda(nuevaTiendaDTO);
				System.out.println(tiendaCreadaGijon);
			} catch (Exception e) {
				System.err.println("Error al crear tienda: " + e.getMessage());
			}

			// 4. Actualizar tienda
			System.out.println("\n4. Actualizar tienda (ID de la tienda creada en Oviedo):");
			TiendaDTO tiendaActualizadaDTO = new TiendaDTO();
			tiendaActualizadaDTO.setIdTienda(tiendaGijonPlayaDto.getIdTienda()); // Usar el ID de la tienda creada
			tiendaActualizadaDTO.setNombre("Tienda Oviedo Actualizada"); // Actualizar el nombre
			tiendaActualizadaDTO.setEmail("oviedo_actualizada@tienda.com");  // Actualizar el email
			tiendaActualizadaDTO.setDireccion("Calle Uria, 1 Actualizada");
			tiendaActualizadaDTO.setTelefono("985123456");
			tiendaActualizadaDTO.setLocalidadId(localidadOviedo.getIdLocalidad());
			try {
				TiendaDTO tiendaActualizada = tiendaService.actualizarTienda(tiendaDto3.getIdTienda(), tiendaActualizadaDTO);
				System.out.println(tiendaActualizada);
			} catch (Exception e) {
				System.err.println("Error al actualizar tienda: " + e.getMessage());
			}

			// 5. Eliminar tienda
			System.out.println("\n5. Eliminar tienda (ID de la tiendacreada en Gijón):");
			try {
				TiendaDTO tiendaGijon = tiendaService.obtenerTiendaPorNombreDTO("Tienda Gijón"); //Obtener tienda de Gijon
				if(tiendaGijon != null) {
					tiendaService.eliminarTienda(tiendaGijon.getIdTienda());
					System.out.println("Tienda eliminada con ID: " + tiendaGijon.getIdTienda());
				}
				else{
					System.out.println("No se ha encontrado la tienda de Gijón");
				}

			} catch (Exception e) {
				System.err.println("Error al eliminar tienda: " + e.getMessage());
			}

			// 6. Obtener tienda por nombre
			System.out.println("\n6. Obtener tienda por nombre (nombre de la tienda actualizada en Oviedo):");
			try {
				TiendaDTO tiendaPorNombre = tiendaService.obtenerTiendaPorNombreDTO("Tienda Oviedo Actualizada");
				System.out.println(tiendaPorNombre);
			} catch (Exception e) {
				System.err.println("Error al obtener tienda por nombre: " + e.getMessage());
			}

			// 7. Obtener tienda por email
			System.out.println("\n7. Obtener tienda por email (email de la tienda actualizada):");
			try {
				TiendaDTO tiendaPorEmail = tiendaService.obtenerTiendaPorEmailDTO("oviedo_actualizada@tienda.com");
				System.out.println(tiendaPorEmail);
			} catch (Exception e) {
				System.err.println("Error al obtener tienda por email: " + e.getMessage());
			}

			// 8. Obtener tiendas por localidad
			System.out.println("\n8. Obtener tiendas por localidad (ID de la localidad de Oviedo):");
			try {
				List<TiendaDTO> tiendasPorLocalidad = tiendaService.obtenerTiendasPorLocalidadIdDTO(localidadOviedo.getIdLocalidad());
				tiendasPorLocalidad.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener tiendas por localidad: " + e.getMessage());
			}

			// 9. Obtener tiendas por dirección que contiene
			System.out.println("\n9. Obtener tiendas por dirección que contiene 'Calle Uria':");
			try {
				List<TiendaDTO> tiendasPorDireccion = tiendaService.obtenerTiendasPorDireccionConteniendoDTO("Calle Uria");
				tiendasPorDireccion.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener tiendas por dirección que contiene: " + e.getMessage());
			}

			// 10. Obtener todas las tiendas ordenadas por nombre
			System.out.println("\n10. Obtener todas las tiendas ordenadas por nombre:");
			try {
				List<TiendaDTO> tiendasOrdenadas = tiendaService.obtenerTodasLasTiendasOrdenadasPorNombreAscendenteDTO();
				tiendasOrdenadas.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todas las tiendas ordenadas por nombre: " + e.getMessage());
			}

			// 11. Obtener tienda por teléfono
			System.out.println("\n11. Obtener tienda por teléfono (teléfono de la tienda de Oviedo):");
			try {
				TiendaDTO tiendaPorTelefono = tiendaService.obtenerTiendaPorTelefonoDTO("985123456");
				System.out.println(tiendaPorTelefono);
			} catch (Exception e) {
				System.err.println("Error al obtener tienda por teléfono: " + e.getMessage());
			}

			// 12. Obtener tiendas con empleados
			System.out.println("\n12. Obtener tiendas con empleados:");
			try {
				List<TiendaDTO> tiendasConEmpleados = tiendaService.obtenerTiendasConEmpleadosDTO();
				tiendasConEmpleados.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener tiendas con empleados: " + e.getMessage());
			}

			// ==================== Métodos de LOCALIDAD ====================
			System.out.println("\n--- Métodos de Localidad ---");

			// 1. Obtener todas las localidades
			System.out.println("\n1. Obtener todas las localidades:");
			try {
				List<LocalidadDTO> todasLasLocalidades = localidadService.obtenerTodasLasLocalidadesDTO();
				todasLasLocalidades.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todas las localidades: " + e.getMessage());
			}

			// 2. Obtener localidad por ID
			System.out.println("\n2. Obtener localidad por ID (ID de la localidad creada):");
			try {
				LocalidadDTO localidadPorId = localidadService.obtenerLocalidadPorIdDTO(localidadOviedo.getIdLocalidad());
				System.out.println(localidadPorId);
			} catch (Exception e) {
				System.err.println("Error al obtener localidad por ID: " + e.getMessage());
			}



			// 5. Eliminar localidad
			System.out.println("\n5. Eliminar localidad (ID de la localidad de Gijón):");
			try {
				LocalidadDTO localidadEliminar = localidadService.obtenerLocalidadPorNombreDTO("Mieres");
				if (localidadEliminar  != null) {
					localidadService.eliminarLocalidad(localidadGijon.getIdLocalidad());
					System.out.println("Localidad eliminada con ID: " + localidadGijon.getIdLocalidad());
				}
				else{
					System.out.println("No se ha encontrado la Localidad de Gijón");
				}

			} catch (Exception e) {
				System.err.println("Error al eliminar localidad: " + e.getMessage());
			}

			// 6. Obtener localidad por nombre
			System.out.println("\n6. Obtener localidad por nombre (nombre de la localidad actualizada):");
			try {
				LocalidadDTO localidadPorNombre = localidadService.obtenerLocalidadPorNombreDTO("Oviedo Actualizado");
				System.out.println(localidadPorNombre);
			} catch (Exception e) {
				System.err.println("Error al obtener localidad por nombre: " + e.getMessage());
			}

			// 7. Obtener localidad por código postal
			System.out.println("\n7. Obtener localidad por código postal (código postal de la localidad actualizada):");
			try {
				LocalidadDTO localidadPorCodigoPostal = localidadService.obtenerLocalidadPorCodigoPostalDTO("33002");
				System.out.println(localidadPorCodigoPostal);
			} catch (Exception e) {
				System.err.println("Error al obtener localidad por código postal: " + e.getMessage());
			}

			// 8. Obtener localidades por nombre que contiene
			System.out.println("\n8. Obtener localidades por nombre que contiene 'Oviedo':");
			try {
				List<LocalidadDTO> localidadesPorNombreConteniendo = localidadService.obtenerLocalidadesPorNombreConteniendoDTO("Oviedo");
				localidadesPorNombreConteniendo.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener localidades por nombre que contiene: " + e.getMessage());
			}

			// 9. Obtener todas las localidades ordenadas por nombre
			System.out.println("\n9. Obtener todas las localidades ordenadas por nombre:");
			try {
				List<LocalidadDTO> localidadesOrdenadas = localidadService.obtenerTodasLasLocalidadesOrdenadasPorNombreAscendenteDTO();
				localidadesOrdenadas.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener todas las localidades ordenadas por nombre: " + e.getMessage());
			}

			// 10. Obtener localidades por región
			System.out.println("\n10. Obtener localidades por región (región de la localidad actualizada):");
			try {
				List<LocalidadDTO> localidadesPorRegion = localidadService.obtenerLocalidadesPorRegionDTO("Principado de Asturias");
				localidadesPorRegion.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener localidades por región: " + e.getMessage());
			}

			// 11. Obtener localidades por país
			System.out.println("\n11. Obtener localidades por país (país de las localidades):");
			try {
				List<LocalidadDTO> localidadesPorPais = localidadService.obtenerLocalidadesPorPaisDTO("España");
				localidadesPorPais.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener localidades por país: " + e.getMessage());
			}

			// 12. Obtener localidades con tiendas
			System.out.println("\n12. Obtener localidades con tiendas:");
			try {
				List<LocalidadDTO> localidadesConTiendas = localidadService.obtenerLocalidadesConTiendasDTO();
				localidadesConTiendas.forEach(System.out::println);
			} catch (Exception e) {
				System.err.println("Error al obtener localidades con tiendas: " + e.getMessage());
			}
		};
	}
}
