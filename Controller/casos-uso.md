# Casos de Uso (CU-001 a CU-007)

CU-001 Registrar usuario
- Actor: Usuario (visitante)
- Flujo: POST /api/auth/register (RegisterRequest)
- Reglas: email único, rol por defecto AGRICULTOR, estado PENDIENTE

CU-002 Login
- Actor: Usuario
- Flujo: POST /api/auth/login (LoginRequest) -> AuthenticationManager

CU-003 Publicar producto
- Actor: Agricultor (ACTIVO)
- Flujo: POST /api/productos
- Seguridad: @PreAuthorize("hasAuthority('AGRICULTOR')")

CU-004 Buscar productos
- Actor: Público
- Flujo: GET /api/productos?q=texto (permitAll)

CU-005 Realizar pedido
- Actor: Comprador
- Flujo: POST /api/pedidos (PedidoRequest)
- Reglas: transaccional, validar stock, reducir stock, guardar snapshot precio

CU-007 Actualizar estado de pedido
- Actor: Agricultor propietario del producto
- Flujo: PUT /api/pedidos/{id}/estado?estado=ACEPTADO
- Reglas: validar propietario, usar EstadoPedido enum
