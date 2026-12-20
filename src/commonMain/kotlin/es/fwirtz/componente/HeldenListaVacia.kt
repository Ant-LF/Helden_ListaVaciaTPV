package es.fwirtz.componente

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * Muestra un estado vacío mediante un icono, un mensaje
 * y una acción opcional.
 *
 * Utiliza los colores y estilos del tema de Material 3.
 *
 * @param icono Icono que representa el estado vacío.
 * @param mensaje Mensaje descriptivo que se muestra al usuario.
 * @param onAccion Acción que se ejecuta al pulsar el botón.
 * @param modifier Modificador para personalizar el componente.
 * @param textoAccion Texto opcional del botón.
 * @param contentDescription Descripción accesible del icono.
 */
@Composable
fun ListaVaciaTpv(
    icono: ImageVector,
    mensaje: String,
    onAccion: () -> Unit,
    modifier: Modifier = Modifier,
    textoAccion: String? = null,
    contentDescription: String? = null,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icono,
                contentDescription = contentDescription,
                modifier = Modifier.size(56.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = mensaje,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (!textoAccion.isNullOrBlank()) {
                Button(
                    onClick = onAccion,
                    modifier = Modifier.sizeIn(
                        minWidth = 48.dp,
                        minHeight = 48.dp
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(textoAccion)
                }
            }
        }
    }
}

@Preview(name = "Estados vacíos TPV", showBackground = true)
@Composable
private fun ListaVaciaTpvPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            ListaVaciaTpv(
                icono = Icons.Default.ShoppingCart,
                mensaje = "Ticket vacío",
                textoAccion = "Añadir producto",
                contentDescription = "Carrito",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                onAccion = {}
            )

            HorizontalDivider()

            ListaVaciaTpv(
                icono = Icons.Default.Search,
                mensaje = "Sin resultados",
                contentDescription = "Búsqueda",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                onAccion = {}
            )
        }
    }
}