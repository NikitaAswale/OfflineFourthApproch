package com.example.offlinrfourthapproch

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileUI(viewModel: CreateProfileViewModel = hiltViewModel(), navController: NavController){
    val input by viewModel.input.collectAsStateWithLifecycle()
    Scaffold(topBar = {
        TopAppBar(

            title = {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(Icons.Default.Menu, contentDescription = "",
                        tint = Color.Blue)

                    Text(
                        "Profile",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Blue
                    )

                    Icon(
                        Icons.Default.Settings, contentDescription = "",
                        modifier = Modifier.padding(end = 12.dp)
                    )
                }
            }
        )
    }, bottomBar = {
        BottomAppBar() {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.DateRange, contentDescription = "")

                    Text(
                        "Notes",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Column(
                    modifier = Modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.AccountCircle, contentDescription = "")

                    Text(
                        "Profiles",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Column(
                    modifier = Modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Default.MailOutline, contentDescription = "")

                    Text(
                        "Archive",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

        }
    }) { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            LazyColumn() {
                items(input){ userList ->
                    ProfileList(userList,
                        onDeleteNote = { viewModel.deleteNotes(it) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileList(input: Input,
                onDeleteNote: (Long) -> Unit,) {
    Card(modifier = Modifier.fillMaxWidth().padding(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        border = BorderStroke(1.dp, color = Color.Gray)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {

                Image(painter = painterResource(id = R.drawable.ic_launcher_foreground), contentDescription = "",
                    modifier = Modifier.size(70.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                )

                Spacer(Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        "${input.username}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row() {
                        Icon(Icons.Default.MailOutline, contentDescription = "",
                            tint = Color.Gray
                        )
                        Spacer(Modifier.width(12.dp))
                        Text("${input.profession}",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }

                    Row() {
                        Card(
                            modifier = Modifier.padding(top = 8.dp, bottom = 12.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.LightGray)
                        ) {
                            Row(
                                modifier = Modifier.padding(4.dp),
                            ) {
                                Icon(Icons.Default.Phone, contentDescription = "")
                                Text(
                                    "+"+"${input.phoneNumber}",
                                    color = Color.Gray
                                )
                            }
                        }

                        Spacer(Modifier.width(6.dp))

                        Card(
                            modifier = Modifier.padding(top = 8.dp, bottom = 12.dp),
                           shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.LightGray)
                        ) {
                            Row(
                                modifier = Modifier.padding(4.dp),
                            ) {
                                Icon(Icons.Default.Person, contentDescription = "")
                                Text(
                                    "${input.Gender}",
                                    color = Color.Gray
                                )
                            }
                        }

                    }
                }

                IconButton(onClick = {
                    android.util.Log.d("ProfileUI", "Deleting profile with ID: ${input.id}")
                    onDeleteNote(input.id)
                }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete",
                        tint = Color.Red
                    )
                }
            }
        }
    }

}