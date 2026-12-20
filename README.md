# Helden - ListaVaciaTpv

Componente reutilizable de Compose Multiplatform para mostrar estados vacíos en una interfaz.

```
Creado por: Helden
```

## Características

- Icono personalizable.
- Mensaje descriptivo.
- Botón de acción opcional.
- Diseño centrado.
- Colores adaptados al tema de Material 3.
- Personalización mediante Modifier.
- No almacena estado propio.

## Uso

```kotlin
ListaVaciaTpv(
    icono = Icons.Default.ShoppingCart,
    mensaje = "Ticket vacío",
    modifier = Modifier.fillMaxSize(),
    textoAccion = "Añadir producto",
    contentDescription = "Carrito",
    onAccion = {
        // Acción para añadir un producto
    }
)
```

## Ejemplo sin botón

```kotlin
ListaVaciaTpv(
    icono = Icons.Default.Search,
    mensaje = "Sin resultados",
    modifier = Modifier.fillMaxSize(),
    contentDescription = "Búsqueda",
    onAccion = {}
)
```

## Parámetros

| Parámetro | Descripción |
|---|---|
| icono | Icono que representa el estado vacío. |
| mensaje | Mensaje mostrado al usuario. |
| onAccion | Lambda ejecutada al pulsar el botón. |
| modifier | Modificador para personalizar el diseño. |
| textoAccion | Texto opcional del botón. |
| contentDescription | Descripción accesible del icono. |