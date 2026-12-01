package com.luvora.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF100D18)
private val Panel = Color(0xFF211A2E)
private val Gold = Color(0xFFD8B45A)
private val Purple = Color(0xFF7042A6)
private val Cream = Color(0xFFF7F1E5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LuvoraApp() }
    }
}

@Composable
fun LuvoraApp() {
    var page by remember { mutableStateOf("Welcome") }
    var selectedRole by remember { mutableStateOf("Student") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var displayName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Karibu LUVORA") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Gold, secondary = Purple,
        onBackground = Cream, onSurface = Cream, onPrimary = Ink
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            when (page) {
                "Welcome" -> WelcomeScreen(
                    onLogin = { page = "Login" },
                    onSignup = { page = "Sign Up" }
                )
                "Login", "Sign Up" -> AuthScreen(
                    signup = page == "Sign Up",
                    name = displayName, onName = { displayName = it },
                    email = email, onEmail = { email = it },
                    password = password, onPassword = { password = it },
                    role = selectedRole, onRole = { selectedRole = it },
                    onBack = { page = "Welcome" },
                    onSubmit = {
                        message = if (page == "Sign Up")
                            "Akaunti ya majaribio imefunguliwa kwenye kifaa hiki. Uthibitishaji wa mtandaoni utaongezwa hatua inayofuata."
                        else "Huu ni ukurasa wa majaribio. Mfumo halisi wa kuingia utaunganishwa na seva."
                        page = "Home"
                    }
                )
                else -> MainScreen(
                    page = page, name = displayName.ifBlank { "Mwanachama" },
                    message = message,
                    onPage = { page = it },
                    onLogout = { page = "Welcome" }
                )
            }
        }
    }
}

@Composable
fun WelcomeScreen(onLogin: () -> Unit, onSignup: () -> Unit) {
    Column(
        Modifier.fillMaxSize().background(Ink).padding(26.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("LUVORA", color = Gold, fontSize = 42.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
        Spacer(Modifier.height(8.dp))
        Text("LOVE  •  LEARN  •  CONNECT", color = Cream, fontSize = 12.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(38.dp))
        Text("Jifunze lugha. Ungana na dunia.", color = Cream, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Text("Jukwaa la kujifunza lugha na kujenga mahusiano yenye heshima.", color = Cream.copy(alpha = .72f), fontSize = 14.sp)
        Spacer(Modifier.height(36.dp))
        GoldButton("Fungua akaunti", onSignup)
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = onLogin, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
            Text("Ingia kwenye akaunti", color = Gold)
        }
        Spacer(Modifier.height(22.dp))
        Text("Toleo la kwanza la majaribio", color = Cream.copy(alpha = .45f), fontSize = 11.sp)
    }
}

@Composable
fun AuthScreen(
    signup: Boolean, name: String, onName: (String) -> Unit,
    email: String, onEmail: (String) -> Unit,
    password: String, onPassword: (String) -> Unit,
    role: String, onRole: (String) -> Unit,
    onBack: () -> Unit, onSubmit: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("LUVORA", color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.height(20.dp))
        Text(if (signup) "Tengeneza akaunti" else "Karibu tena", color = Cream, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(18.dp))
        if (signup) {
            Field("Jina lako", name, onName)
            Spacer(Modifier.height(10.dp))
        }
        Field("Barua pepe", email, onEmail)
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = password, onValueChange = onPassword, label = { Text("Nenosiri") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = fieldColors()
        )
        if (signup) {
            Spacer(Modifier.height(18.dp))
            Text("Chagua nafasi yako", color = Gold, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Student", "Tutor", "Both").forEach { item ->
                    FilterChip(selected = role == item, onClick = { onRole(item) }, label = { Text(item) })
                }
            }
            Text("Waliochagua Tutor au Both watahitaji kupita tathmini kabla ya kufundisha.", color = Cream.copy(alpha = .65f), fontSize = 12.sp)
        }
        Spacer(Modifier.height(24.dp))
        GoldButton(if (signup) "Endelea" else "Ingia", onSubmit)
        TextButton(onClick = onBack) { Text("Rudi nyuma", color = Gold) }
        Text("Demo: akaunti hazijahifadhiwa kwenye seva bado.", color = Cream.copy(alpha = .45f), fontSize = 11.sp)
    }
}

@Composable
fun MainScreen(page: String, name: String, message: String, onPage: (String) -> Unit, onLogout: () -> Unit) {
    val pages = listOf("Home", "Learn", "Connect", "Marketplace", "Profile")
    Column(Modifier.fillMaxSize().background(Ink)) {
        Column(Modifier.fillMaxWidth().background(Panel).padding(18.dp)) {
            Text("LUVORA", color = Gold, fontSize = 25.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            Text("LOVE • LEARN • CONNECT", color = Cream.copy(alpha = .65f), fontSize = 10.sp)
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(18.dp)) {
            when (page) {
                "Home" -> {
                    Text("Karibu, $name", color = Cream, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text(message, color = Cream.copy(alpha = .7f), fontSize = 13.sp)
                    Spacer(Modifier.height(20.dp))
                    FeatureCard("Jifunze lugha", "Pata masomo na walimu wa lugha mbalimbali.", "Learn") { onPage("Learn") }
                    FeatureCard("Ungana na watu", "Tuma ombi la mazungumzo kwa heshima.", "Connect") { onPage("Connect") }
                    FeatureCard("Marketplace", "Huduma na fursa za LUVORA.", "Marketplace") { onPage("Marketplace") }
                }
                "Learn" -> SimplePage("LUVORA Learn", "Chagua lugha ya kujifunza: English, Kiswahili, French, Arabic, Spanish, Portuguese, German na Mandarin.", "Masomo na walimu halisi vitaunganishwa hatua inayofuata.")
                "Connect" -> SimplePage("LUVORA Connect", "Kutana na wanafunzi na marafiki kutoka sehemu mbalimbali duniani.", "Mfumo wa kutuma maombi ya mazungumzo na usalama utaunganishwa baadaye.")
                "Marketplace" -> SimplePage("LUVORA Marketplace", "Sehemu ya huduma na fursa za biashara za LUVORA.", "Malipo na miamala bado havijaunganishwa.")
                "Profile" -> {
                    SimplePage("Wasifu wako", "Jina: $name\nAina ya akaunti: Demo", "Taarifa za wasifu zitahifadhiwa kwenye akaunti yako baada ya backend kuunganishwa.")
                    Spacer(Modifier.height(12.dp))
                    OutlinedButton(onClick = onLogout) { Text("Toka", color = Gold) }
                }
            }
        }
        Row(Modifier.fillMaxWidth().background(Panel).padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            pages.forEach { p ->
                Column(Modifier.clickable { onPage(p) }.padding(horizontal = 4.dp, vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(if (p == page) "●" else "○", color = if (p == page) Gold else Cream.copy(alpha = .5f))
                    Text(p, color = if (p == page) Gold else Cream.copy(alpha = .75f), fontSize = 9.sp)
                }
            }
        }
    }
}

@Composable
fun SimplePage(title: String, body: String, note: String) {
    Text(title, color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(14.dp))
    Text(body, color = Cream, fontSize = 16.sp, lineHeight = 24.sp)
    Spacer(Modifier.height(18.dp))
    Text(note, color = Cream.copy(alpha = .6f), fontSize = 13.sp, lineHeight = 20.sp)
}

@Composable
fun FeatureCard(title: String, body: String, tag: String, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(title, color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(body, color = Cream.copy(alpha = .8f), fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            Text("Fungua  →", color = Gold, fontSize = 12.sp)
        }
    }
}

@Composable
fun Field(label: String, value: String, onValue: (String) -> Unit) {
    OutlinedTextField(value = value, onValueChange = onValue, label = { Text(label) }, modifier = Modifier.fillMaxWidth(), colors = fieldColors())
}

@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Gold, unfocusedBorderColor = Cream.copy(alpha = .3f),
    focusedLabelColor = Gold, unfocusedLabelColor = Cream.copy(alpha = .6f),
    focusedTextColor = Cream, unfocusedTextColor = Cream, cursorColor = Gold
)

@Composable
fun GoldButton(label: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(52.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink), shape = RoundedCornerShape(14.dp)) {
        Text(label, fontWeight = FontWeight.Bold)
    }
}
