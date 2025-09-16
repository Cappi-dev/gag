package com.example.growagardencalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.growagardencalculator.ui.theme.GrowagardencalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GrowagardencalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PetCalculatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetCalculatorScreen(modifier: Modifier = Modifier) {
    val calculator = remember { PetCalculator() }
    
    var selectedPet by remember { mutableStateOf(PetDatabase.pets.first().name) }
    var age by remember { mutableStateOf("1") }
    var weight by remember { mutableStateOf("5.0") }
    var selectedMutation by remember { mutableStateOf(MutationType.NORMAL) }
    var selectedToy by remember { mutableStateOf(ToyType.NONE) }
    var calculationResult by remember { mutableStateOf<CalculationResult?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    // Search functionality
    var searchQuery by remember { mutableStateOf("") }
    var petDropdownExpanded by remember { mutableStateOf(false) }
    var showSearchResults by remember { mutableStateOf(false) }
    
    // Filter pets based on search query
    val filteredPets = remember(searchQuery) {
        calculator.searchPets(searchQuery)
    }
    
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "🐾 Grow a Garden Pet Calculator",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Calculate pet stats and optimize your farming!",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                }
            }
        }
        
        item {
            Card(
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "1. Choose Pet",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${filteredPets.size} pets",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Enhanced search field - separate from dropdown
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { 
                            searchQuery = it
                            showSearchResults = it.isNotBlank()
                            petDropdownExpanded = false
                        },
                        label = { Text("🔍 Search pets by name, ability, or description...") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Show search results in a separate section
                    if (showSearchResults && searchQuery.isNotBlank()) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "Search Results:",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )
                                
                                if (filteredPets.isEmpty()) {
                                    Text(
                                        "No pets found for '$searchQuery'",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 12.sp
                                    )
                                } else {
                                    filteredPets.take(5).forEach { pet ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = pet.name,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Text(
                                                text = pet.rarity,
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Button(
                                                onClick = {
                                                    selectedPet = pet.name
                                                    searchQuery = ""
                                                    showSearchResults = false
                                                },
                                                modifier = Modifier.height(32.dp)
                                            ) {
                                                Text("Select", fontSize = 12.sp)
                                            }
                                        }
                                    }
                                    
                                    if (filteredPets.size > 5) {
                                        Text(
                                            "... and ${filteredPets.size - 5} more",
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    
                    // Pet selection dropdown (only when not searching)
                    if (!showSearchResults) {
                        ExposedDropdownMenuBox(
                            expanded = petDropdownExpanded,
                            onExpandedChange = { petDropdownExpanded = it },
                        ) {
                            OutlinedTextField(
                                value = selectedPet,
                                onValueChange = { },
                                readOnly = true,
                                label = { Text("Select Pet") },
                                modifier = Modifier.menuAnchor(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                                )
                            )
                            
                            ExposedDropdownMenu(
                                expanded = petDropdownExpanded,
                                onDismissRequest = { petDropdownExpanded = false },
                            ) {
                                PetDatabase.pets.forEach { pet ->
                                    DropdownMenuItem(
                                        text = { 
                                            Column {
                                                Text(pet.name, fontWeight = FontWeight.Bold)
                                                Text(
                                                    pet.rarity, 
                                                    fontSize = 12.sp, 
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        },
                                        onClick = { 
                                            selectedPet = pet.name
                                            petDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                    
                    // Show pet description
                    val petDescription = calculator.getPetDescription(selectedPet)
                    if (petDescription.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer
                            )
                        ) {
                            Text(
                                text = petDescription,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
        
        item {
            Card(
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "2. Input Parameters",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    // Age input
                    OutlinedTextField(
                        value = age,
                        onValueChange = { age = it },
                        label = { Text("Age (1-100)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    // Weight input - now accepts any number
                    OutlinedTextField(
                        value = weight,
                        onValueChange = { weight = it },
                        label = { Text("Weight (any number, including decimals)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(20.dp))
                    
                    Text(
                        text = "Mutation Type:",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MutationType.values().forEach { mutation ->
                            FilterChip(
                                selected = selectedMutation == mutation,
                                onClick = { selectedMutation = mutation },
                                label = { 
                                    Text(
                                        when (mutation) {
                                            MutationType.NORMAL -> "Normal"
                                            MutationType.GOLDEN -> "Golden (+10%)"
                                            MutationType.RAINBOW -> "Rainbow (+20%)"
                                        }
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Toy Buff:",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ToyType.values().forEach { toy ->
                            FilterChip(
                                selected = selectedToy == toy,
                                onClick = { selectedToy = toy },
                                label = { 
                                    Text(
                                        when (toy) {
                                            ToyType.NONE -> "None"
                                            ToyType.SMALL -> "Small (+10%)"
                                            ToyType.MEDIUM -> "Medium (+20%)"
                                        }
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                }
            }
        }
        
        item {
            Button(
                onClick = {
                    try {
                        val ageInt = age.toIntOrNull() ?: throw IllegalArgumentException("Invalid age")
                        val weightDouble = weight.toDoubleOrNull() ?: throw IllegalArgumentException("Invalid weight")
                        
                        calculationResult = calculator.calculatePetStats(
                            selectedPet,
                            ageInt,
                            weightDouble,
                            selectedMutation,
                            selectedToy
                        )
                        errorMessage = null
                    } catch (e: Exception) {
                        errorMessage = e.message
                        calculationResult = null
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    "Calculate Stats",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        
        item {
            Text(
                text = "📊 Scroll down for results",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
        
        errorMessage?.let { error ->
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚠️",
                            fontSize = 20.sp,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "Error: $error",
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
        
        calculationResult?.let { result ->
            item {
                Card(
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Current Stats (Age: $age, Weight: $weight):",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        
                        // Display each ability
                        result.currentStats.abilities.forEachIndexed { index, ability ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    if (ability.interval > 0) {
                                        Text(
                                            text = "⏱️ Every ${calculator.formatTime(ability.interval)}",
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                        Text(
                                            text = ability.description,
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                    } else {
                                        Text(
                                            text = "✨ ${ability.description}",
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                    }
                                    
                                    // Display calculated value based on pet type
                                    val pet = PetDatabase.pets.find { it.name == selectedPet }
                                    when (pet?.name) {
                                        "Ostrich" -> {
                                            Text(
                                                text = "🎯 Age Bonus: +${String.format("%.1f", ability.calculatedValue)}",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Peacock" -> {
                                            Text(
                                                text = "🪶 Cooldown Reduction: ${String.format("%.1f", ability.calculatedValue)}s",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Capybara" -> {
                                            Text(
                                                text = "🦫 XP per Second: ${String.format("%.2f", ability.calculatedValue)}",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Scarlet Macaw" -> {
                                            Text(
                                                text = "🦜 Mutation Chance: ${String.format("%.1f", ability.calculatedValue)}%",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Mimic Octopus" -> {
                                            Text(
                                                text = "🐙 Mimic Power: ${String.format("%.1f", ability.calculatedValue)}%",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Sea Turtle" -> {
                                            when (ability.name) {
                                                "Shell Share" -> {
                                                    Text(
                                                        text = "🐢 Experience: ${String.format("%.0f", ability.calculatedValue)}",
                                                        fontSize = 12.sp,
                                                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                        modifier = Modifier.padding(top = 4.dp)
                                                    )
                                                }
                                                "Water Splash" -> {
                                                    Text(
                                                        text = "💧 Wet Chance: ${String.format("%.1f", ability.chance)}%",
                                                        fontSize = 12.sp,
                                                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                        modifier = Modifier.padding(top = 4.dp)
                                                    )
                                                }
                                            }
                                        }
                                        else -> {
                                            if (ability.chance > 0 && ability.chance < 100) {
                                                Text(
                                                    text = "🎯 Chance: ${String.format("%.1f", ability.chance)}%",
                                                    fontSize = 12.sp,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                                    modifier = Modifier.padding(top = 4.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        HorizontalDivider()
                        
                        Spacer(modifier = Modifier.height(20.dp))
                        
                        Text(
                            text = "Age 100 Prediction (Weight: $weight):",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )
                        
                        // Display each ability for age 100
                        result.age100Stats.abilities.forEachIndexed { index, ability ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    if (ability.interval > 0) {
                                        Text(
                                            text = "⏱️ Every ${calculator.formatTime(ability.interval)}",
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                        Text(
                                            text = ability.description,
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                    } else {
                                        Text(
                                            text = "✨ ${ability.description}",
                                            fontSize = 13.sp,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer
                                        )
                                    }
                                    
                                    // Display calculated value based on pet type for Age 100
                                    val pet = PetDatabase.pets.find { it.name == selectedPet }
                                    when (pet?.name) {
                                        "Ostrich" -> {
                                            Text(
                                                text = "🎯 Age Bonus: +${String.format("%.1f", ability.calculatedValue)}",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Peacock" -> {
                                            Text(
                                                text = "🪶 Cooldown Reduction: ${String.format("%.1f", ability.calculatedValue)}s",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Capybara" -> {
                                            Text(
                                                text = "🦫 XP per Second: ${String.format("%.2f", ability.calculatedValue)}",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Scarlet Macaw" -> {
                                            Text(
                                                text = "🦜 Mutation Chance: ${String.format("%.1f", ability.calculatedValue)}%",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Mimic Octopus" -> {
                                            Text(
                                                text = "🐙 Mimic Power: ${String.format("%.1f", ability.calculatedValue)}%",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        "Sea Turtle" -> {
                                            when (ability.name) {
                                                "Shell Share" -> {
                                                    Text(
                                                        text = "🐢 Experience: ${String.format("%.0f", ability.calculatedValue)}",
                                                        fontSize = 12.sp,
                                                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                        modifier = Modifier.padding(top = 4.dp)
                                                    )
                                                }
                                                "Water Splash" -> {
                                                    Text(
                                                        text = "💧 Wet Chance: ${String.format("%.1f", ability.chance)}%",
                                                        fontSize = 12.sp,
                                                        color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                        modifier = Modifier.padding(top = 4.dp)
                                                    )
                                                }
                                            }
                                        }
                                        else -> {
                                            if (ability.chance > 0 && ability.chance < 100) {
                                                Text(
                                                    text = "🎯 Chance: ${String.format("%.1f", ability.chance)}%",
                                                    fontSize = 12.sp,
                                                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f),
                                                    modifier = Modifier.padding(top = 4.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}