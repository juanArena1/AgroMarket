# Entidades

Descripción de las entidades principales:

- Usuario: `id, nombre, email(unique), password, rol, estado`
- Producto: `id, nombre, descripcion, precio, stock, owner (Usuario)`
- Pedido: `id, comprador (Usuario), detalles, total, estado`
- DetallePedido: `id, producto (snapshot), cantidad, precioUnitario`
