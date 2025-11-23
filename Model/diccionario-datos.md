# Diccionario de datos (resumen)

- Usuario
  - `id` (PK, Long)
  - `nombre` (String)
  - `email` (String, único)
  - `password` (String, hash)
  - `rol` (ENUM: AGRICULTOR, COMPRADOR, ADMIN)
  - `estado` (ENUM: PENDIENTE, ACTIVO, SUSPENDIDO)

- Producto
  - `id` (PK, Long)
  - `nombre` (String)
  - `descripcion` (String)
  - `precio` (BigDecimal, >= 0.01)
  - `stock` (Integer, >= 0)
  - `owner_id` (FK -> Usuario)

- Pedido
  - `id` (PK, Long)
  - `comprador_id` (FK -> Usuario)
  - `total` (BigDecimal)
  - `estado` (ENUM: EstadoPedido)

- DetallePedido
  - `id` (PK, Long)
  - `producto_id` (FK -> Producto)
  - `cantidad` (Integer)
  - `precioUnitario` (BigDecimal)
  - `pedido_id` (FK -> Pedido)
