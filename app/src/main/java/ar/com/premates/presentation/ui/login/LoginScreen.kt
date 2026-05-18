package ar.com.premates.presentation.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import ar.com.premates.presentation.ui.components.ButtonVariant
import ar.com.premates.presentation.ui.components.PrematesButton
import ar.com.premates.presentation.ui.components.PrematesIcons
import ar.com.premates.presentation.ui.components.PrematesLogoIcon

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    val primary   = MaterialTheme.colorScheme.primary
    val tertiary  = MaterialTheme.colorScheme.tertiary
    val onPrimary = MaterialTheme.colorScheme.onPrimary

    Surface(
        modifier = Modifier.fillMaxSize(),
        color    = MaterialTheme.colorScheme.surface
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primary.copy(alpha = 0.18f),
                                primary.copy(alpha = 0f)
                            ),
                            center = Offset(size.width * 0.3f, size.height * 0.2f),
                            radius = size.width * 0.9f
                        )
                    )
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Espaciador superior — centra el hero en pantalla
                Spacer(Modifier.weight(1f))

                // ── Hero ──────────────────────────────────────────────────
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(112.dp)
                        .shadow(elevation = 6.dp, shape = RoundedCornerShape(28.dp), clip = false)
                        .clip(RoundedCornerShape(28.dp))
                        .drawBehind {
                            drawRect(
                                brush = Brush.linearGradient(
                                    colors = listOf(primary, tertiary),
                                    start  = Offset.Zero,
                                    end    = Offset(size.width, size.height)
                                )
                            )
                        }
                ) {
                    PrematesLogoIcon(
                        modifier       = Modifier.size(64.dp),
                        onPrimaryColor = onPrimary,
                        primaryColor   = primary
                    )
                }

                Spacer(Modifier.height(32.dp))

                Text(
                    text  = "PREMATES",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight    = FontWeight.SemiBold,
                        letterSpacing = 1.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text      = "Tu compañero de invocador.\nStats, partidas y meta en tiempo real.",
                    style     = MaterialTheme.typography.bodyLarge,
                    color     = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                // Espaciador inferior — empuja los botones hacia el fondo
                Spacer(Modifier.weight(1f))

                // ── Actions ───────────────────────────────────────────────
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    PrematesButton(
                        text        = "Continuar con Riot",
                        onClick     = onLoginSuccess,
                        modifier    = Modifier.fillMaxWidth(),
                        variant     = ButtonVariant.Filled,
                        tall        = true,
                        leadingIcon = {
                            Icon(
                                imageVector = PrematesIcons.Riot,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp),
                                tint = onPrimary
                            )
                        }
                    )
                    PrematesButton(
                        text        = "Continuar con Google",
                        onClick     = onLoginSuccess,
                        modifier    = Modifier.fillMaxWidth(),
                        variant     = ButtonVariant.Outlined,
                        tall        = true,
                        leadingIcon = {
                            Icon(
                                imageVector = PrematesIcons.Google,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    )
                }

                // ── Términos ──────────────────────────────────────────────
                Text(
                    text = buildAnnotatedString {
                        append("Al continuar aceptás los ")
                        withStyle(SpanStyle(color = primary, fontWeight = FontWeight.Medium)) {
                            append("Términos")
                        }
                        append(" y la ")
                        withStyle(SpanStyle(color = primary, fontWeight = FontWeight.Medium)) {
                            append("Política de privacidad")
                        }
                    },
                    style     = MaterialTheme.typography.bodySmall,
                    color     = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier  = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 16.dp)
                )
            }
        }
    }
}
