# los-peluches-backend

Sitio web estático para Pastel Plushes, un emprendimiento de compra y venta de peluches ubicado en Santiago de Chile. Proyecto hecho con HTML, CSS y JavaScript puro (vanilla), usando Bootstrap 5.3.8 vía CDN.

 > Este es un proyecto **backend puro / mockup de curso**. No hay frontend

## Estructura del proyecto

```
LosPeluchesDelLado-master/
├───ms-auth
│   │   .gitattributes
│   │   .gitignore
│   │   Dockerfile
│   │   mvnw
│   │   mvnw.cmd
│   │   pom.xml
│   │   
│   ├───.mvn
│   │   └───wrapper
│   │           maven-wrapper.properties
│   │           
│   ├───logs
│   │       auth-service-2026-07-07.json
│   │       auth-service-2026-07-09.json
│   │       auth-service.json
│   │       
│   ├───src
│   │   ├───main
│   │   │   ├───java
│   │   │   │   └───com
│   │   │   │       └───example
│   │   │   │           └───ms_auth
│   │   │   │               │   MsAuthApplication.java
│   │   │   │               │   
│   │   │   │               ├───config
│   │   │   │               │       SecurityBeansConfig.java
│   │   │   │               │       SecurityConfig.java
│   │   │   │               │       
│   │   │   │               ├───controller
│   │   │   │               │       AuthController.java
│   │   │   │               │       
│   │   │   │               ├───dto
│   │   │   │               │       ApiResponse.java
│   │   │   │               │       AuthResponse.java
│   │   │   │               │       LoginRequest.java
│   │   │   │               │       RefreshRequest.java
│   │   │   │               │       RegisterRequest.java
│   │   │   │               │       
│   │   │   │               ├───exception
│   │   │   │               │       GlobalExceptionHandler.java
│   │   │   │               │       
│   │   │   │               ├───model
│   │   │   │               │       RefreshToken.java
│   │   │   │               │       Usuario.java
│   │   │   │               │       
│   │   │   │               ├───repository
│   │   │   │               │       RefreshTokenRepository.java
│   │   │   │               │       UsuarioRepository.java
│   │   │   │               │       
│   │   │   │               ├───security
│   │   │   │               │       CustomUserDetailsService.java
│   │   │   │               │       JwtUtil.java
│   │   │   │               │       
│   │   │   │               └───service
│   │   │   │                       AuthService.java
│   │   │   │                       
│   │   │   └───resources
│   │   │       │   application.properties
│   │   │       │   logback-spring.xml
│   │   │       │   
│   │   │       └───db
│   │   │           └───migration
│   │   │                   V1__init.sql
│   │   │                   
│   │   └───test
│   │       └───java
│   │           └───com
│   │               └───example
│   │                   └───ms_auth
│   │                           MsAuthApplicationTests.java
│   │                           
│   └───target
│       ├───classes
│       │   │   application.properties
│       │   │   logback-spring.xml
│       │   │   
│       │   ├───com
│       │   │   └───example
│       │   │       └───ms_auth
│       │   │           │   MsAuthApplication.class
│       │   │           │   
│       │   │           ├───config
│       │   │           │       SecurityBeansConfig.class
│       │   │           │       SecurityConfig.class
│       │   │           │       
│       │   │           ├───controller
│       │   │           │       AuthController.class
│       │   │           │       
│       │   │           ├───dto
│       │   │           │       ApiResponse$ApiResponseBuilder.class
│       │   │           │       ApiResponse.class
│       │   │           │       AuthResponse.class
│       │   │           │       LoginRequest.class
│       │   │           │       RefreshRequest.class
│       │   │           │       RegisterRequest.class
│       │   │           │       
│       │   │           ├───exception
│       │   │           │       GlobalExceptionHandler.class
│       │   │           │       
│       │   │           ├───model
│       │   │           │       RefreshToken.class
│       │   │           │       Usuario.class
│       │   │           │       
│       │   │           ├───repository
│       │   │           │       RefreshTokenRepository.class
│       │   │           │       UsuarioRepository.class
│       │   │           │       
│       │   │           ├───security
│       │   │           │       CustomUserDetailsService.class
│       │   │           │       JwtUtil.class
│       │   │           │       
│       │   │           └───service
│       │   │                   AuthService.class
│       │   │                   
│       │   └───db
│       │       └───migration
│       │               V1__init.sql
│       │               
│       ├───generated-sources
│       │   └───annotations
│       ├───generated-test-sources
│       │   └───test-annotations
│       ├───maven-status
│       │   └───maven-compiler-plugin
│       │       ├───compile
│       │       │   └───default-compile
│       │       │           createdFiles.lst
│       │       │           inputFiles.lst
│       │       │           
│       │       └───testCompile
│       │           └───default-testCompile
│       │                   createdFiles.lst
│       │                   inputFiles.lst
│       │                   
│       └───test-classes
│           └───com
│               └───example
│                   └───ms_auth
│                           MsAuthApplicationTests.class
│                           
├───ms-orden
│   │   .gitattributes
│   │   .gitignore
│   │   HELP.md
│   │   mvnw
│   │   mvnw.cmd
│   │   pom.xml
│   │   
│   ├───.mvn
│   │   └───wrapper
│   │           maven-wrapper.properties
│   │           
│   ├───src
│   │   ├───main
│   │   │   ├───java
│   │   │   │   └───com
│   │   │   │       └───example
│   │   │   │           └───ms_orden
│   │   │   │               │   MsOrdenApplication.java
│   │   │   │               │   
│   │   │   │               ├───config
│   │   │   │               │       OpenApiConfig.java
│   │   │   │               │       SecurityConfig.java
│   │   │   │               │       WebClientConfig.java
│   │   │   │               │       
│   │   │   │               ├───controller
│   │   │   │               │       OrdenController.java
│   │   │   │               │       
│   │   │   │               ├───dto
│   │   │   │               │       ApiResponse.java
│   │   │   │               │       OrdenDTO.java
│   │   │   │               │       
│   │   │   │               ├───exception
│   │   │   │               │       GlobalExceptionHandler.java
│   │   │   │               │       
│   │   │   │               ├───model
│   │   │   │               │       Orden.java
│   │   │   │               │       
│   │   │   │               ├───repository
│   │   │   │               │       OrdenRepository.java
│   │   │   │               │       
│   │   │   │               ├───security
│   │   │   │               │       JwtFilter.java
│   │   │   │               │       JwtUtil.java
│   │   │   │               │       
│   │   │   │               └───service
│   │   │   │                       OrdenService.java
│   │   │   │                       
│   │   │   └───resources
│   │   │           application.properties
│   │   │           
│   │   └───test
│   │       └───java
│   │           └───com
│   │               └───example
│   │                   └───ms_orden
│   │                           MsOrdenApplicationTests.java
│   │                           
│   └───target
│       ├───classes
│       │   │   application.properties
│       │   │   
│       │   └───com
│       │       └───example
│       │           └───ms_orden
│       │               │   MsOrdenApplication.class
│       │               │   
│       │               ├───config
│       │               │       OpenApiConfig.class
│       │               │       SecurityConfig.class
│       │               │       WebClientConfig.class
│       │               │       
│       │               ├───controller
│       │               │       OrdenController.class
│       │               │       
│       │               ├───dto
│       │               │       ApiResponse$ApiResponseBuilder.class
│       │               │       ApiResponse.class
│       │               │       OrdenDTO.class
│       │               │       
│       │               ├───exception
│       │               │       GlobalExceptionHandler.class
│       │               │       
│       │               ├───model
│       │               │       Orden.class
│       │               │       
│       │               ├───repository
│       │               │       OrdenRepository.class
│       │               │       
│       │               ├───security
│       │               │       JwtFilter.class
│       │               │       JwtUtil.class
│       │               │       
│       │               └───service
│       │                       OrdenService.class
│       │                       
│       ├───generated-sources
│       │   └───annotations
│       ├───generated-test-sources
│       │   └───test-annotations
│       ├───maven-status
│       │   └───maven-compiler-plugin
│       │       ├───compile
│       │       │   └───default-compile
│       │       │           createdFiles.lst
│       │       │           inputFiles.lst
│       │       │           
│       │       └───testCompile
│       │           └───default-testCompile
│       │                   createdFiles.lst
│       │                   inputFiles.lst
│       │                   
│       └───test-classes
│           └───com
│               └───example
│                   └───ms_orden
│                           MsOrdenApplicationTests.class
│                           
└───ms-productos
    │   .gitattributes
    │   .gitignore
    │   HELP.md
    │   mvnw
    │   mvnw.cmd
    │   pom.xml
    │   
    ├───.mvn
    │   └───wrapper
    │           maven-wrapper.properties
    │           
    ├───src
    │   ├───main
    │   │   ├───java
    │   │   │   └───com
    │   │   │       └───example
    │   │   │           └───ms_productos
    │   │   │               │   MsProductosApplication.java
    │   │   │               │   
    │   │   │               ├───config
    │   │   │               │       OpenApiConfig.java
    │   │   │               │       SecurityConfig.java
    │   │   │               │       WebClientConfig.java
    │   │   │               │       
    │   │   │               ├───controller
    │   │   │               │       ProductosController.java
    │   │   │               │       
    │   │   │               ├───dto
    │   │   │               │       ApiResponse.java
    │   │   │               │       ProductosDTO.java
    │   │   │               │       
    │   │   │               ├───exception
    │   │   │               │       GlobalExceptionHandler.java
    │   │   │               │       
    │   │   │               ├───model
    │   │   │               │       Productos.java
    │   │   │               │       
    │   │   │               ├───repository
    │   │   │               │       ProductosRepository.java
    │   │   │               │       
    │   │   │               ├───security
    │   │   │               │       JwtFilter.java
    │   │   │               │       JwtUtil.java
    │   │   │               │       
    │   │   │               └───service
    │   │   │                       ProductosService.java
    │   │   │                       
    │   │   └───resources
    │   │           application.properties
    │   │           
    │   └───test
    │       └───java
    │           └───com
    │               └───example
    │                   └───ms_productos
    │                           MsProductosApplicationTests.java
    │                           
    └───target
        ├───classes
        │   │   application.properties
        │   │   
        │   └───com
        │       └───example
        │           └───ms_productos
        │               │   MsProductosApplication.class
        │               │   
        │               ├───config
        │               │       OpenApiConfig.class
        │               │       SecurityConfig.class
        │               │       WebClientConfig.class
        │               │       
        │               ├───controller
        │               │       ProductosController.class
        │               │       
        │               ├───dto
        │               │       ApiResponse$ApiResponseBuilder.class
        │               │       ApiResponse.class
        │               │       ProductosDTO.class
        │               │       
        │               ├───exception
        │               │       GlobalExceptionHandler.class
        │               │       
        │               ├───model
        │               │       Productos.class
        │               │       
        │               ├───repository
        │               │       ProductosRepository.class
        │               │       
        │               ├───security
        │               │       JwtFilter.class
        │               │       JwtUtil.class
        │               │       
        │               └───service
        │                       ProductosService.class
        │                       
        ├───generated-sources
        │   └───annotations
        ├───generated-test-sources
        │   └───test-annotations
        ├───maven-status
        │   └───maven-compiler-plugin
        │       ├───compile
        │       │   └───default-compile
        │       │           createdFiles.lst
        │       │           inputFiles.lst
        │       │           
        │       └───testCompile
        │           └───default-testCompile
        │                   createdFiles.lst
        │                   inputFiles.lst
        │                   
        └───test-classes
            └───com
                └───example
                    └───ms_productos
                            MsProductosApplicationTests.class
```
## Microservicios
ms-auth: crear y registrar de usuarios
ms-productos: crea, lista, modifica y elimina productos (se necesita rol admin)
ms-ordenes: crea, lista, modifica y elimina productos (se necesito rol admin o vendedor)


## Limitaciones conocidas / Deuda técnica

Estas son observaciones de una revisión de código, documentadas para que quien continúe el proyecto sepa dónde está parado:

1. **`PeluHistorial.html` no carga ningún `<script>`**: el buscador y las flechas de carrusel de esa página son puramente decorativos.
2. **Duplicación de lógica de búsqueda**: existen dos implementaciones casi idénticas del autocompletado (una en `BusquedaIndex.js`, otra en `BusquedaGeneral.js`) solo porque los ids no están unificados entre páginas.
3. **HTML inválido**: `Categoria_Snoopys.html` y `Categoria_Sonic.html` deja un `<video>` sin cerrar, generando un `</div>` sin apertura correspondiente.
4. **El formulario de usuario no persiste datos**: `validacion()` solo valida formato con regex; no hay `action`, `fetch` ni backend. Al pasar la validación, el formulario simplemente se envía a sí mismo (recarga de página) sin guardar nada.
5. **Catálogo duplicado**: `PeluDuctos.html` muestra todas las categorías en una sola página, mientras cada `Categoria_*.html` repite el mismo contenido a mano. Agregar o modificar un producto requiere editar en más de un lugar.
6. **Carpeta `PeluAssets/Pruebas-Uso Opcional/`** contiene ~11MB de pruebas de diseño descartadas que no se usan en el sitio — candidata a eliminarse o moverse fuera del repo a futuro.

## Próximos pasos sugeridos

- Unificar los ids del buscador entre todas las páginas para poder borrar `Busqueda*.js` y usar un solo script.
- Generar el catálogo de productos desde una única fuente de datos (JSON o similar) en vez de HTML repetido.
- Decidir si el formulario de usuario necesita backend real o si se queda como mockup (y dejarlo explícito en el código).
- Validar el HTML con un linter (p. ej. el validador de W3C) para limpiar las etiquetas mal cerradas.

## Créditos

Grupo 8 de Jóvenes Vendedores — © 2026 Lo Quieres, Te lo Vendo. Todos los derechos reservados.
