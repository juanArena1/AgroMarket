Flujos de navegación (baja fidelidad)

1. Login (pantalla de entrada)
   - Campos: email, password
   - Acciones: Iniciar sesión -> /api/auth/login, Ir a registro

2. Registro
   - Campos: nombre, email, password
   - Acciones: Registrarse -> /api/auth/register

3. Catálogo (público)
   - Mostrar lista de productos; búsqueda por nombre (q)
   - Acción: Ver detalle, Agregar al carrito (si está autenticado)

4. Publicar producto (solo agricultor activo)
   - Formulario: nombre, descripcion, precio, stock -> POST /api/productos

5. Realizar pedido (comprador)
   - Confirmar items y cantidades -> POST /api/pedidos
