package ar.com.premates.presentation.ui.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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

    var loginMode   by remember { mutableStateOf("email") }
    var email       by remember { mutableStateOf("") }
    var password    by remember { mutableStateOf("") }
    var passVisible by remember { mutableStateOf(false) }
    var recordarme  by remember { mutableStateOf(false) }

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ── Brand ─────────────────────────────────────────────────────────
            LoginBrand(primary = primary, tertiary = tertiary)

            // ── Toggle email / cuenta externa ─────────────────────────────────
            PrematesSegmentedButton(
                items = listOf(
                    SegmentedItem("Email",          "email"),
                    SegmentedItem("Cuenta externa", "oauth"),
                ),
                selectedKey       = loginMode,
                onSelectionChange = { loginMode = it },
                modifier          = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            // ── Formulario activo ─────────────────────────────────────────────
            if (loginMode == "email") {
                EmailForm(
                    email              = email,
                    onEmailChange      = { email = it },
                    password           = password,
                    onPasswordChange   = { password = it },
                    passVisible        = passVisible,
                    onPassToggle       = { passVisible = !passVisible },
                    recordarme         = recordarme,
                    onRecordarmeToggle = { recordarme = it },
                    error              = (uiState as? LoginUiState.Error)?.mensaje,
                    onSubmit           = { viewModel.login(email, password) }
                )
            } else {
                OAuthForm(
                    onRiot   = { viewModel.loginConCuentaExterna() },
                    onGoogle = { viewModel.loginConCuentaExterna() }
                )
            }

            // ── Términos ──────────────────────────────────────────────────────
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
                    .padding(top = 16.dp, bottom = 16.dp)
            )
        }
    }
}

// ── Brand ──────────────────────────────────────────────────────────────────

@Composable
private fun LoginBrand(primary: Color, tertiary: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier            = Modifier.padding(top = 32.dp, bottom = 24.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(88.dp)
                .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp), clip = false)
                .clip(RoundedCornerShape(20.dp))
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
            PrematesLogoIcon(modifier = Modifier.size(50.dp))
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text  = "PREMATES",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight    = FontWeight.SemiBold,
                letterSpacing = 1.sp
            ),
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(Modifier.height(4.dp))

        Text(
            text  = "Tu compañero de invocador",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ── Email form ─────────────────────────────────────────────────────────────

@Composable
private fun EmailForm(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    passVisible: Boolean,
    onPassToggle: () -> Unit,
    recordarme: Boolean,
    onRecordarmeToggle: (Boolean) -> Unit,
    error: String?,
    onSubmit: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier            = Modifier.fillMaxWidth()
    ) {
        PrematesTextField(
            value           = email,
            onValueChange   = onEmailChange,
            label           = "Email",
            modifier        = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction    = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )
        )

        PrematesTextField(
            value                = password,
            onValueChange        = onPasswordChange,
            label                = "Contraseña",
            modifier             = Modifier.fillMaxWidth(),
            visualTransformation = if (passVisible) VisualTransformation.None
                                   else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction    = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { focusManager.clearFocus(); onSubmit() }
            ),
            trailingIcon = {
                PrematesIconButton(onClick = onPassToggle) {
                    Icon(
                        imageVector        = if (passVisible) PrematesIcons.VisibilityOff
                                            else PrematesIcons.Visibility,
                        contentDescription = if (passVisible) "Ocultar" else "Mostrar"
                    )
                }
            }
        )

        // Recordarme + ¿Olvidaste?
        Row(
            modifier              = Modifier.fillMaxWidth(),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            RecordarmeRow(checked = recordarme, onCheckedChange = onRecordarmeToggle)
            Text(
                text     = "¿Olvidaste tu contraseña?",
                style    = MaterialTheme.typography.labelLarge,
                color    = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable { }
            )
        }

        if (error != null) {
            Text(
                text     = error,
                style    = MaterialTheme.typography.labelMedium,
                color    = MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth()
            )
        }

        PrematesButton(
            text     = "Iniciar sesión",
            onClick  = { focusManager.clearFocus(); onSubmit() },
            modifier = Modifier.fillMaxWidth(),
            variant  = ButtonVariant.Filled,
            tall     = true
        )

        Text(
            text = buildAnnotatedString {
                append("¿No tenés cuenta? ")
                withStyle(SpanStyle(
                    color      = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )) {
                    append("Crear cuenta")
                }
            },
            style     = MaterialTheme.typography.bodyMedium,
            color     = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier  = Modifier
                .fillMaxWidth()
                .clickable { }
        )
    }
}

@Composable
private fun RecordarmeRow(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier          = Modifier.clickable { onCheckedChange(!checked) }
    ) {
        Checkbox(
            checked         = checked,
            onCheckedChange = onCheckedChange,
            colors          = CheckboxDefaults.colors(
                checkedColor   = MaterialTheme.colorScheme.primary,
                uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant,
                checkmarkColor = MaterialTheme.colorScheme.onPrimary
            )
        )
        Text(
            text  = "Recordarme",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ── OAuth form ─────────────────────────────────────────────────────────────

@Composable
private fun OAuthForm(onRiot: () -> Unit, onGoogle: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier            = Modifier.fillMaxWidth()
    ) {
        Text(
            text      = "Sincronizá tu progreso automáticamente vinculando tu cuenta.",
            style     = MaterialTheme.typography.bodyMedium,
            color     = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier  = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
        )

        PrematesButton(
            text     = "Continuar con Riot",
            onClick  = onRiot,
            modifier = Modifier.fillMaxWidth(),
            variant  = ButtonVariant.Filled,
            tall     = true,
            leadingIcon = {
                Icon(imageVector = PrematesIcons.Riot, contentDescription = null)
            }
        )

        PrematesButton(
            text     = "Continuar con Google",
            onClick  = onGoogle,
            modifier = Modifier.fillMaxWidth(),
            variant  = ButtonVariant.Outlined,
            tall     = true,
            leadingIcon = {
                Icon(imageVector = PrematesIcons.Google, contentDescription = null)
            }
        )
    }
}
