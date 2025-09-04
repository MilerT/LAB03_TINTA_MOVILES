package com.example.bienvebidoalcurso


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle

import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RoyaleTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    RoyaleHome()
                }
            }
        }
    }
}

@Composable
fun RoyaleHome() {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = { TopResourceBar(playerName = "Miler", trophies = 8567, gold = 8560, gems = 124) },
        bottomBar = {
            BottomNavBar(selected = selectedTab, onSelected = { selectedTab = it })
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (selectedTab) {
                0 -> BattleTab()
                1 -> CardsTab()
                2 -> ShopTab()
                3 -> ClanTab()
            }
        }
    }
}

@Composable
fun TopResourceBar(playerName: String, trophies: Int, gold: Int, gems: Int) {
    // Colores "realeza": azul, dorado, verde
    val royalBlue = Color(0xFF2D5BBA)
    val royalDark = Color(0xFF1C3E7A)
    val gold = Color(0xFFFFC300)
    val emerald = Color(0xFF2ECC71)

    Surface(shadowElevation = 6.dp) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(royalBlue)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Home, contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(playerName, color = Color.White, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = gold)
                        Spacer(Modifier.width(4.dp))
                        Text("$trophies", color = Color.White)
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                ResourceChip(label = "$gold", bg = royalDark, iconText = "G")
                Spacer(Modifier.width(8.dp))
                ResourceChip(label = "$gems", bg = emerald, iconText = "💎")
            }
        }
    }
}

@Composable
fun ResourceChip(label: String, bg: Color, iconText: String) {
    Row(
        Modifier
            .clip(RoundedCornerShape(20))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(iconText, color = Color.White, fontSize = 12.sp)
        Spacer(Modifier.width(4.dp))
        Text("10000", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}

@Composable
fun BattleTab() {
    val arenaBlue = Color(0xFF20438F)
    val panel = Color(0xFF163067)

    Column(
        Modifier
            .fillMaxSize()
            .background(arenaBlue)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ArenaPanel(panel)
        Spacer(Modifier.height(14.dp))
        BattleButton()
        Spacer(Modifier.height(18.dp))
        DeckStrip(title = "Tu Mazo", cardCount = 8)
    }
}

@Composable
fun ArenaPanel(panelColor: Color) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20))
            .background(panelColor)
            .padding(16.dp)
    ) {
        Text("Arena 5 - Valle Hechizado", color = Color.White, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        // Slots de cofres
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            repeat(4) { index -> ChestSlot(index) }
        }
    }
}

@Composable
fun ChestSlot(index: Int) {
    val frame = RoundedCornerShape(16)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(60.dp)
                .clip(frame)
                .background(Color(0xFFBFCBE7))
                .border(5.dp, Color(0xFF17E744), frame),
            contentAlignment = Alignment.Center
        ) {
            Text("\uD83D\uDD12", fontSize = 24.sp) // candado/cofre placeholder
        }
        Spacer(Modifier.height(6.dp))
        Text("${2 + index}h", color = Color(0xFFBFD7FF), fontSize = 12.sp)
    }
}

@Composable
fun BattleButton() {
    val green = Color(0xFF2ECC71)
    Button(
        onClick = { /* iniciar batalla */ },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = green),
        contentPadding = PaddingValues(vertical = 14.dp)
    ) {
        Text("BATALLA", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, letterSpacing = 2.sp)
    }
}

@Composable
fun DeckStrip(title: String, cardCount: Int) {
    Column(Modifier.fillMaxWidth()) {
        Text(title, color = Color(0xFFEAF2FF), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items((1..cardCount).toList()) { i -> CardItem(level = (i % 13) + 1) }
        }
    }
}

@Composable
fun CardItem(level: Int, size: Dp = 84.dp) {
    val frame = RoundedCornerShape(18)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(size)
                .clip(frame)
                .background(Color(0xFF152A61))
                .border(3.dp, Color(0xFF8EC5FF), frame),
            contentAlignment = Alignment.Center
        ) {
            // avatar circular simulando carta
            Box(
                Modifier
                    .size(size * 0.6f)
                    .clip(CircleShape)
                    .background(Color(0xFF274A9D)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Color(0xFFBFD7FF), modifier = Modifier.size(size * 0.5f))
            }
        }
        Spacer(Modifier.height(6.dp))
        LevelTag(level)
    }
}

@Composable
fun LevelTag(level: Int) {
    Row(
        Modifier
            .clip(RoundedCornerShape(10))
            .background(Color(0xFF0E1F49))
            .border(1.dp, Color(0xFF8EC5FF), RoundedCornerShape(10))
            .padding(horizontal = 8.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Nv.", color = Color(0xFF8EC5FF), fontSize = 11.sp)
        Spacer(Modifier.width(4.dp))
        Text("$level", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}

@Composable
fun CardsTab() {
    CenterInfo(icon = Icons.Default.Home, title = "Cartas", subtitle = "Edita y mejora tu mazo")
}

@Composable
fun ShopTab() {
    CenterInfo(icon = Icons.Default.ShoppingCart, title = "Tienda", subtitle = "Ofertas diarias")
}

@Composable
fun ClanTab() {
    CenterInfo(icon = Icons.Default.AccountCircle, title = "Clan", subtitle = "Chatea y dona cartas")
}

@Composable
fun CenterInfo(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Box(Modifier.fillMaxSize().background(Color(0xFF20438F))) {
        Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(64.dp))
            Spacer(Modifier.height(8.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Text(subtitle, color = Color(0xFFBFD7FF))
        }
    }
}

@Composable
fun BottomNavBar(selected: Int, onSelected: (Int) -> Unit) {
    NavigationBar(containerColor = Color(0xFF0E1F49)) {
        NavItem(0, selected, onSelected, Icons.Default.Home, "Batalla")
        NavItem(1, selected, onSelected, Icons.Default.Home, "Cartas")
        NavItem(2, selected, onSelected, Icons.Default.ShoppingCart, "Tienda")
        NavItem(3, selected, onSelected, Icons.Default.AccountCircle, "Clan")
    }
}

@Composable
fun RowScope.NavItem(index: Int, selected: Int, onSelected: (Int) -> Unit, icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    NavigationBarItem(
        selected = selected == index,
        onClick = { onSelected(index) },
        icon = { Icon(icon, contentDescription = label) },
        label = { Text(label) },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.White,
            selectedTextColor = Color.White,
            indicatorColor = Color(0xFF274A9D),
            unselectedIconColor = Color(0xFFBFD7FF),
            unselectedTextColor = Color(0xFFBFD7FF)
        )
    )
}

// ------------------ THEME ------------------
@Composable
fun RoyaleTheme(content: @Composable () -> Unit) {
    val colorScheme = darkColorScheme(
        primary = Color(0xFF2D5BBA),
        secondary = Color(0xFFFFC300),
        background = Color(0xFF0B1A3D),
        surface = Color(0xFF0E1F49),
        onPrimary = Color.White,
        onSecondary = Color.Black,
        onBackground = Color(0xFFEAF2FF),
        onSurface = Color(0xFFEAF2FF)
    )
    MaterialTheme(colorScheme = colorScheme, typography = Typography(), content = content)
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun PreviewRoyaleHome() {
    RoyaleTheme { RoyaleHome() }
}





