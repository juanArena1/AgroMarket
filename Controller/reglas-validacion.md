# Reglas de validación (controller/service)

- `Usuario.email`: `@Email` y `@NotBlank` en DTO y `@Column(unique=true)` en entidad.
- `Usuario.password`: `@NotBlank` en DTO; almacenada con `BCryptPasswordEncoder`.
- `Producto.precio`: `@DecimalMin("0.01")`.
- `Producto.stock`: `@Min(0)`.
- `DetallePedido.cantidad`: `@Min(1)`.
- `Pedido.create`: si stock insuficiente -> HTTP 409 CONFLICT.
- `Publicar producto`: `@PreAuthorize("hasAuthority('AGRICULTOR')")` y servicio valida `EstadoUsuario.ACTIVO`.
- `Realizar pedido`: `@PreAuthorize("hasAuthority('COMPRADOR')")` y método `@Transactional`.
