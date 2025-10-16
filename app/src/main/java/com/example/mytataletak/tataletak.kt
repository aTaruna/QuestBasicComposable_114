package com.example.mytataletak

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun TataletakColumn(modifier: Modifier){
    Column (modifier = modifier.padding(top = 20.dp, start = 20.dp, end = 20.dp)){
        Text(text = "komponen1")
        Text(text = "komponen2")
        Text(text = "komponen3")
        Text(text = "komponen4")
    }
}

@Composable
fun TataletakBox(modifier: Modifier){
    Box(
        modifier = modifier
            .fillMaxHeight()
            .fillMaxWidth(), contentAlignment = Alignment.Center
    ){
        Text(text = "Box 1")
        Text(text = "Column 1")
        Text(text = "Row 1")
        Text(text = "Box 2")
        Text(text = "Column 2")
    }
}

@Composable
fun TataletakColumnRow(modifier: Modifier) {
    Column() {
//baris1
        Row(modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            Text(text = "Baris1")
            Text(text = "Baris1")
            Text(text = "Baris1")
        }
//baris2
        Row(modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly) {
            Text(text = "Baris2")
            Text(text = "Baris2")
            Text(text = "Baris2")
        }
    }
}

@Composable
fun TataletakRowColumn(modifier: Modifier) {
    Row(modifier = modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        //kolom1
        Column (){
        Text(text = "Kolom1")
        Text(text = "Kolom1")
        Text(text = "Kolom1")
        }
        //Kolom2
    Column() {
        Text(text = "Kolom2")
        Text(text = "Kolom2")
        Text(text = "Kolom2")
        }
    }
}

@Composable
fun TataletakBoxColumnRow(modifier: Modifier) {
    Column {
        //box1
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(height = 110.dp)
                .background(color = Color.Yellow),
            contentAlignment = Alignment.Center
        ) {
            Column() {
                Row(
                    modifier = modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ){
                    Text(text = "brs 1")
                    Text(text = "brs 2")
                    Text(text = "brs 3")
                }
            }
        }
        Spacer(modifier = Modifier.height(height = 10.dp))
        //box2
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(height = 100.dp)
                .background(color = Color.Cyan),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "coba2",
                fontSize = 50.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Cursive,
                modifier = Modifier.align(
                    alignment = Alignment.Center
                )
            )
        }
        Spacer(modifier = Modifier.height(height = 10.dp))
        //box3
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(height = 100.dp)
                .background(color = Color.Green),
            contentAlignment = Alignment.Center
        ){
            Column() {
                Row(
                    modifier = modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ){
                    Text(text = "tes 1")
                    Text(text = "tes 2")
                    Text(text = "tes 3")
                }
            }
        }
        //box4
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(height = 100.dp)
                .background(color = Color.Green),
            contentAlignment = Alignment.Center
        ){
            Row(
                modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(text = "cb 1")
                Text(text = "cb 2")
                Text(text = "cb 3")
            }
        }
    }
}