package ar.com.premates.presentation.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ar.com.premates.presentation.ui.components.*
import ar.com.premates.presentation.viewmodel.LoginUiState
import ar.com.premates.presentation.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        if (uiState is LoginUiState.Success) onLoginSuccess()
    }

    var usuario     by remember { mutableStateOf("") }
    var password    by remember { mutableStateOf("") }
    var passVisible by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    val primary  = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Surface(
        modifier = Modifier.fillMaxSize(),
        color    = MaterialTheme.colorScheme.surface
    ) {
        if (uiState is LoginUiState.Loading || uiState is LoginUiState.Success) {
            PrematesLoaderScreen()
            return@Surface
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(primary.copy(alpha = 0.18f), primary.copy(alpha = 0f)),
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
                Spacer(Modifier.weight(1f))

                // ── Hero ──────────────────────────────────────────────────
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(112.dp)
                        .shadow(elevation = 6.dp, shape = RoundedCornerShape(4.dp), clip = false)
                        .clip(RoundedCornerShape(4.dp))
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
                    PrematesLogoIcon(modifier = Modifier.size(64.dp))
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    text  = "PREMATES",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight    = FontWeight.SemiBold,
                        letterSpacing = 1.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text      = "Tu compañero de invocador",
                    style     = MaterialTheme.typography.bodyMedium,
                    color     = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.weight(1f))

                // ── Formulario ────────────────────────────────────────────
                PrematesTextField(
                    value         = usuario,
                    onValueChange = { usuario = it },
                    label         = "Usuario",
                    modifier      = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(
                        onNext = { focusManager.moveFocus(FocusDirection.Down) }
                    )
                )

                Spacer(Modifier.height(12.dp))

                PrematesTextField(
                    value         = password,
                    onValueChange = { password = it },
                    label         = "Contraseña",
                    modifier      = Modifier.fillMaxWidth(),
                    visualTransformation = if (passVisible)
                        VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction    = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            focusManager.clearFocus()
                            viewModel.login(usuario, password)
                        }
                    ),
                    trailingIcon = {
                        PrematesIconButton(onClick = { passVisible = !passVisible }) {
                            androidx.compose.material3.Icon(
                                imageVector = if (passVisible)
                                    PrematesIcons.VisibilityOff else PrematesIcons.Visibility,
                                contentDescription = if (passVisible) "Ocultar" else "Mostrar"
                            )
                        }
                    }
                )

                // ── Error ─────────────────────────────────────────────────
                if (uiState is LoginUiState.Error) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text     = (uiState as LoginUiState.Error).mensaje,
                        style    = MaterialTheme.typography.labelMedium,
                        color    = MaterialTheme.colorScheme.error,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(Modifier.height(20.dp))

                // ── Botón principal ───────────────────────────────────────
                PrematesButton(
                    text     = "Ingresar",
                    onClick  = {
                        focusManager.clearFocus()
                        viewModel.login(usuario, password)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    variant  = ButtonVariant.Filled,
                    tall     = true
                )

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
                        .padding(top = 12.dp, bottom = 16.dp)
                )
            }
        }
    }
}
