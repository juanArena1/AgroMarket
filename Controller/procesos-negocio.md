# Procesos de negocio (pseudocódigo)

Publicar producto
1. Recibir ProductoRequest
2. Obtener usuario actual por email (SecurityContext)
3. Verificar rol == AGRICULTOR y estado == ACTIVO
4. Guardar producto con owner = usuario

Realizar pedido
1. Recibir PedidoRequest con items (productoId, cantidad)
2. Obtener usuario actual -> verificar rol == COMPRADOR
3. Para cada item: obtener producto, verificar stock >= cantidad
   - Si alguno falla -> lanzar 409 CONFLICT y rollback
4. Reducir stock de cada producto
5. Crear Pedido y DetallePedido con precioUnitario = precio del producto
6. Guardar todo en transacción

Actualizar estado de pedido
1. Obtener usuario actual
2. Buscar pedido por id
3. Verificar que usuario es AGRICULTOR y propietario de los productos del pedido
4. Cambiar estado (desde EstadoPedido enum)
