package com.wachira.firebasebackend.ui.theme.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.wachira.firebasebackend.R
import com.wachira.firebasebackend.navigation.ROUTE_ADD_PRODUCT
import com.wachira.firebasebackend.navigation.ROUTE_VIEW_PRODUCTS
import com.wachira.firebasebackend.ui.theme.FirebasebackendTheme

// Mock Data Models
data class MatchInfo(val opponent: String, val date: String, val time: String, val competition: String)
data class PlayerStats(val name: String, val goals: Int, val assists: Int, val rating: Double)
data class TeamRanking(val position: Int, val points: Int, val form: String)

@Composable
fun HomeScreen(navController: NavHostController) {
    // Simulating data received "from the net"
    val nextMatch = MatchInfo("Liverpool FC", "Sunday, 25 Oct", "16:30", "Premier League")
    val rankings = TeamRanking(3, 18, "W W D W L")
    val topPlayers = listOf(
        PlayerStats("Bruno Fernandes", 5, 4, 8.2),
        PlayerStats("Marcus Rashford", 4, 2, 7.5),
        PlayerStats("Alejandro Garnacho", 3, 3, 7.8)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentPadding = PaddingValues(16.dp)
    ) {
        // Top Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Hello, Red Devil!", fontSize = 14.sp, color = Color.Gray)
                    Text(text = "Club Status", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                }
                IconButton(onClick = { /* TODO */ }) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Red)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Product Management Section
        item {
            Text(text = "Product Management", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DashboardCard(
                    title = "Add Product",
                    icon = Icons.Default.Add,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_ADD_PRODUCT) }
                )
                DashboardCard(
                    title = "View Products",
                    icon = Icons.Default.List,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_VIEW_PRODUCTS) }
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Next Match Card (Live Update Style)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Red)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "NEXT MATCH", fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f), fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Man Utd", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text(text = "vs ${nextMatch.opponent}", fontSize = 18.sp, color = Color.White)
                        }
                        Image(
                            painter = painterResource(id = R.drawable.mmh),
                            contentDescription = null,
                            modifier = Modifier.size(60.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = Color.White.copy(alpha = 0.3f))
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = nextMatch.date, color = Color.White, fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "•", color = Color.White)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = nextMatch.time, color = Color.White, fontSize = 14.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Team Ranking Section
        item {
            Text(text = "League Standing", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "${rankings.position}", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color.Red)
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = "Manchester United", fontWeight = FontWeight.Bold)
                            Text(text = "Form: ${rankings.form}", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                    Text(text = "${rankings.points} pts", fontWeight = FontWeight.ExtraBold, color = Color.Black)
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Top Players Section
        item {
            Text(text = "Top Performers", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
        }

        items(topPlayers) { player ->
            PlayerListItem(player)
        }
    }
}

@Composable
fun DashboardCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(100.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = Color.Red, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
fun PlayerListItem(player: PlayerStats) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.Red.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = player.name.first().toString(), color = Color.Red, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = player.name, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(text = "Goals: ${player.goals} | Assists: ${player.assists}", fontSize = 12.sp, color = Color.Gray)
                }
            }
            Text(
                text = player.rating.toString(),
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50), // Green for rating
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    FirebasebackendTheme {
        HomeScreen(rememberNavController())
    }
}
