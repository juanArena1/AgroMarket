# Servir mockups con npm

Este folder contiene mockups estáticos que puedes servir con un servidor HTTP simple usando `npm`.

Pasos (PowerShell):

1. Abrir PowerShell y cambiar al directorio de mockups:

```powershell
cd c:\AgroMarket\View\mockups
```

2. Ejecutar el script que instala dependencias (si no están) y arranca el servidor:

```powershell
.\start-npm.ps1
```

3. Alternativa manual:

```powershell
npm install
npm start
```

4. Abrir en el navegador:

http://localhost:8081/index.html

Notas:
- El `start` script usa `http-server` y sirve el directorio actual en el puerto `8081`.
- Cambia el puerto en `package.json` si es necesario.
- Esto sólo sirve las páginas estáticas; el backend Spring Boot sigue ejecutándose con Java/Maven si lo necesitas.
