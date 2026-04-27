package com.wachira.firebasebackend.ui.theme.screen.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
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
import com.wachira.firebasebackend.R

data class Player(val name: String, val position: String, val number: String, val imageRes: Int)

@Composable
fun SearchScreen() {
    var query by remember { mutableStateOf("") }
    val players = listOf(
        Player("Bruno Fernandes", "Midfielder", "8", R.drawable.mmh),
        Player("Marcus Rashford", "Forward", "10", R.drawable.mmh),
        Player("Kobbie Mainoo", "Midfielder", "37", R.drawable.mmh),
        Player("Lisandro Martinez", "Defender", "6", R.drawable.mmh),
        Player("Andre Onana", "Goalkeeper", "24", R.drawable.mmh),
        Player("Alejandro Garnacho", "Forward", "17", R.drawable.mmh)
    ).filter { it.name.contains(query, ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Squad Search",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search players...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Red) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Red,
                focusedLabelColor = Color.Red
            )
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        LazyColumn {
            items(players) { player ->
                PlayerCard(player)
            }
        }
    }
}

@Composable
fun PlayerCard(player: Player) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = player.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(text = player.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = player.position, color = Color.Gray, fontSize = 14.sp)
            }
            
            Text(
                text = "#${player.number}",
                fontWeight = FontWeight.Black,
                fontSize = 20.sp,
                color = Color.Red.copy(alpha = 0.2f)
            )
        }
    }
}

@Preview
@Composable
private fun SearchScreenPreview() {
    SearchScreen()
}
