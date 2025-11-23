# Reglas de negocio

1. Usuarios
   - Email único: la entidad `Usuario.email` es única (`@Column(unique = true)`).
   - Contraseña segura: se almacena con `BCryptPasswordEncoder`.
   - Rol por defecto: los registros se crean con `Rol.AGRICULTOR` y `EstadoUsuario.PENDIENTE`.

2. Productos
   - Solo `AGRICULTOR` con `EstadoUsuario.ACTIVO` puede publicar productos.
   - Precio mínimo: 0.01
   - Stock mínimo: 0

3. Pedidos
   - Solo `COMPRADOR` puede realizar pedidos.
   - La creación de pedidos es atómica (`@Transactional`).
   - Validación de stock: si no hay stock suficiente -> HTTP 409 CONFLICT.
   - Al crear pedido se reduce el stock del producto.
   - DetallePedido guarda snapshot del `precioUnitario`.
