package com.example.mbararagrocerydeliveryapp.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mbararagrocerydeliveryapp.data.model.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onBackClick: () -> Unit,
    onRegisterSubmit: (name: String, phone: String, pin: String, role: UserRole, nin: String?, business: String?) -> Unit,
    errorMessage: String? = null,
    isLoading: Boolean = false
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf(UserRole.CUSTOMER) }
    var ninOrId by remember { mutableStateOf("") }
    var businessDetails by remember { mutableStateOf("") }
    var expandedRoleDropdown by remember { mutableStateOf(false) }

    val isFormValid = name.trim().isNotBlank() &&
            phone.trim().isNotBlank() &&
            pin.length >= 4 &&
            (selectedRole == UserRole.CUSTOMER || ninOrId.trim().isNotBlank())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Account", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Join Mbarara Grocery Platform",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            )

            if (!errorMessage.isNullOrEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone Number (e.g. 0771234567)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = pin,
                onValueChange = { if (it.length <= 6) pin = it },
                label = { Text("4-6 Digit Password / PIN") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Text("Select Account Type", fontWeight = FontWeight.SemiBold)
            ExposedDropdownMenuBox(
                expanded = expandedRoleDropdown,
                onExpandedChange = { expandedRoleDropdown = !expandedRoleDropdown }
            ) {
                OutlinedTextField(
                    value = when (selectedRole) {
                        UserRole.CUSTOMER -> "Customer / Buyer"
                        UserRole.VENDOR -> "Grocery Vendor / Shop"
                        UserRole.MIDDLEMAN -> "Middleman / Hub Collector"
                        UserRole.RIDER -> "Boda Boda Rider"
                    },
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRoleDropdown) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    shape = RoundedCornerShape(12.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandedRoleDropdown,
                    onDismissRequest = { expandedRoleDropdown = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Customer / Buyer") },
                        onClick = {
                            selectedRole = UserRole.CUSTOMER
                            expandedRoleDropdown = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Grocery Vendor / Shop") },
                        onClick = {
                            selectedRole = UserRole.VENDOR
                            expandedRoleDropdown = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Middleman / Hub Collector") },
                        onClick = {
                            selectedRole = UserRole.MIDDLEMAN
                            expandedRoleDropdown = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Boda Boda Rider") },
                        onClick = {
                            selectedRole = UserRole.RIDER
                            expandedRoleDropdown = false
                        }
                    )
                }
            }

            if (selectedRole != UserRole.CUSTOMER) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Verification Details (Required for Admin Approval)",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )

                        OutlinedTextField(
                            value = ninOrId,
                            onValueChange = { ninOrId = it },
                            label = { Text("National ID / NIN Number") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(10.dp)
                        )

                        if (selectedRole == UserRole.VENDOR) {
                            OutlinedTextField(
                                value = businessDetails,
                                onValueChange = { businessDetails = it },
                                label = { Text("Market Stall / Shop Name & Location") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp)
                            )
                        } else if (selectedRole == UserRole.RIDER) {
                            OutlinedTextField(
                                value = businessDetails,
                                onValueChange = { businessDetails = it },
                                label = { Text("Motorcycle Stage & License Plate Number") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    onRegisterSubmit(
                        name,
                        phone,
                        pin,
                        selectedRole,
                        if (ninOrId.isBlank()) null else ninOrId,
                        if (businessDetails.isBlank()) null else businessDetails
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = !isLoading && isFormValid,
                shape = RoundedCornerShape(14.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Register & Verify Phone", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
