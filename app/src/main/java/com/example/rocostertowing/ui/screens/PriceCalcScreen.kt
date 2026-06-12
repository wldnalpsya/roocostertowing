package com.example.rocostertowing.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceCalcScreen(navController: NavController) {
    var pickUp by remember { mutableStateOf("") }
    var dropBy by remember { mutableStateOf("") }
    var estimatedPrice by remember { mutableStateOf(0) }
    var calculated by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Price Calculation", fontFamily = FontFamily.Cursive, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            PricePointField("PICK UP POINT", pickUp) { 
                pickUp = it 
                calculated = false
            }
            Spacer(modifier = Modifier.height(24.dp))
            PricePointField("DROP POINT", dropBy) { 
                dropBy = it 
                calculated = false
            }
            
            Spacer(modifier = Modifier.height(32.dp))

            if (calculated) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFDECEA)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Estimasi Biaya", fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(
                            "Rp ${String.format("%,d", estimatedPrice).replace(',', '.')}",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFCC1F1F)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            Button(
                onClick = {
                    if (calculated) {
                        // Navigate to payment with the price
                        navController.navigate("payment/${String.format("%,d", estimatedPrice).replace(',', '.')}")
                    } else {
                        // Formula dummy: harga = Rp 50.000 + (panjang input * Rp 1.000)
                        estimatedPrice = 50000 + (pickUp.length + dropBy.length) * 2500
                        calculated = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (calculated) Color.Black else Color(0xFFCC1F1F)
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = pickUp.isNotEmpty() && dropBy.isNotEmpty()
            ) {
                Text(
                    if (calculated) "PESAN SEKARANG" else "HITUNG BIAYA",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun PricePointField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column {
        Text(label, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Masukkan lokasi....", color = Color.Gray) },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF4D4D4D),
                unfocusedContainerColor = Color(0xFF4D4D4D),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
    }
}
