package com.example.offlinrfourthapproch

import android.widget.Toast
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateProfile_UI(viewModel: CreateProfileViewModel = hiltViewModel(), navController: NavController) {

    Scaffold(topBar = {
        TopAppBar(
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(Icons.Default.Menu, contentDescription = "")

                    Text(
                        "Create Profile",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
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
            UserInput(
                onAddNote = { username, phonenumber, Gender, profession ->
                    viewModel.insertInput(username, phonenumber, Gender, profession)
                },
                navController
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserInput(
    onAddNote: (String, Int, String, String) -> Unit,
    navController: NavController
) {
    var name by remember { mutableStateOf("") }
    var phone_no by remember { mutableStateOf("") }
    val genderOptions = listOf("Male", "Female", "Other")
    var gender by remember { mutableStateOf("") }
    var job_title by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        border = BorderStroke(1.dp, color = Color.LightGray)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "",
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color.Black)
                .align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(10.dp))

        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)) {
            Text(
                "Name",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            OutlinedTextField(
                value = name, onValueChange = {
                    name = it
                    isError = false
                },
                placeholder = {
                    Text(
                        "FULL NAME",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                },
                isError = isError,
                supportingText = {
                    if (isError) {
                        Text("This field is required")
                    }
                },
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Person, contentDescription = "",
                        tint = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    errorContainerColor = Color(0xFFFFEBEE)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Phone Number",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            OutlinedTextField(
                value = phone_no, onValueChange = { value ->
                    if (value.all { it.isDigit() } && value.length <= 10) {
                        phone_no = value
                        isError = false
                    }
                },
                placeholder = {
                    Text(
                        "+1 (555) 000-0000",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                },
                isError = isError,
                supportingText = {
                    if (isError) {
                        Text("This field is required")
                    }
                },
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Phone, contentDescription = "",
                        tint = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    errorContainerColor = Color(0xFFFFEBEE)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Gender",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = gender,
                    onValueChange = {
                        gender = it
                        isError = false
                    },
                    readOnly = true,
                    label = {
                        Text(
                            "Select Gender",
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    isError = isError,
                    supportingText = {
                        if (isError) {
                            Text("This field is required")
                        }
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        errorContainerColor = Color(0xFFFFEBEE)
                    ),
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                gender = option
                                expanded = false
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                "Profession",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            OutlinedTextField(
                value = job_title, onValueChange = {
                    job_title = it
                    isError = false
                },
                placeholder = {
                    Text(
                        "Job Title or Field",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                },
                isError = isError,
                supportingText = {
                    if (isError) {
                        Text("This field is required")
                    }
                },
                leadingIcon = {
                    Icon(
                        Icons.Outlined.Info, contentDescription = "",
                        tint = Color.Gray
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    errorContainerColor = Color(0xFFFFEBEE)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
        }

    }
    Spacer(Modifier.height(12.dp))

    Button(
        onClick = {
            navController.navigate("ProfileUI")
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)
    ) {
        Text("Go to List")
    }

    Button(
        onClick = {
            if (name.isEmpty() &&
                (phone_no.isEmpty() || phone_no.length<=10) &&
                gender.isEmpty() &&
                job_title.isEmpty()
                ) {
                isError = true


            } else {
                onAddNote(name, phone_no.toIntOrNull() ?: 0, gender, job_title)
                name = ""
                phone_no = ""
                gender = ""
                job_title = ""
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
    ) {
        Text("Add")
    }
}