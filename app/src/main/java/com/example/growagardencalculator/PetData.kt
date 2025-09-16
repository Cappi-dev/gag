package com.example.growagardencalculator

// Enums for mutation and toy types
enum class MutationType(val multiplier: Double) {
    NORMAL(1.0),
    GOLDEN(1.1),
    RAINBOW(1.2)
}

enum class ToyType(val multiplier: Double) {
    NONE(1.0),
    SMALL(1.1),
    MEDIUM(1.2)
}

// Data class for individual pet abilities
data class PetAbility(
    val name: String,
    val baseInterval: Double, // in seconds
    val baseChance: Double,
    val baseEffect: Double, // base effect value
    val effect: String,
    val description: String
)

// Data class for pet base stats
data class PetBaseStats(
    val name: String,
    val rarity: String,
    val baseXp: Double,
    val abilities: List<PetAbility>,
    val description: String
)

// Data class for calculated pet ability stats
data class CalculatedAbility(
    val name: String,
    val interval: Double,
    val chance: Double,
    val effect: String,
    val description: String,
    val calculatedValue: Double // the calculated effect value
)

// Data class for calculated pet stats
data class PetStats(
    val abilities: List<CalculatedAbility>
)

// Data class for calculation result including age 100 prediction
data class CalculationResult(
    val currentStats: PetStats,
    val age100Stats: PetStats
)

// Pet database with base stats - Only pets from the user's list
object PetDatabase {
    val pets = listOf(
        PetBaseStats("Ostrich", "Special", 20.0, 
            listOf(PetAbility("Eggsperience", 0.0, 100.0, 1.0, "age bonus", "grants pets hatched from eggs an age bonus")),
            "Eggsperience: Grants pets hatched from eggs an age bonus"),
        
        PetBaseStats("Peacock", "Special", 30.0, 
            listOf(PetAbility("Utter Beauty", 300.0, 100.0, 10.0, "cooldown advance", "occasionally fans its feathers and all nearby pets will advance ability cooldowns")),
            "Utter Beauty: Occasionally fans its feathers and all nearby pets will advance ability cooldowns"),
        
        PetBaseStats("Capybara", "Special", 25.0, 
            listOf(PetAbility("Chill Zone", 0.0, 100.0, 3.48, "hunger + XP", "all pets within 15.48 studs won't lose hunger and will gain 3.48xp every second")),
            "Chill Zone: All pets within 15.48 studs won't lose hunger and will gain 3.48xp every second"),
        
        PetBaseStats("Scarlet Macaw", "Special", 35.0, 
            listOf(PetAbility("Verdant Bird", 711.0, 15.95, 15.95, "Verdant mutation", "every 11:51 minutes, 15.95% chance to mutate a nearby fruit, applying the Verdant mutation")),
            "Verdant Bird: Every 11:51 minutes, 15.95% chance to mutate a nearby fruit, applying the Verdant mutation"),
        
        PetBaseStats("Mimic Octopus", "Special", 40.0, 
            listOf(PetAbility("Mimicry", 1200.0, 100.0, 100.0, "copy ability", "every 20 minutes, mimics and copies an ability from another pet and performs its ability")),
            "Mimicry: Every 20 minutes, mimics and copies an ability from another pet and performs its ability"),
        
        PetBaseStats("Flamingo", "Special", 45.0, 
            listOf(PetAbility("Flamboyance", 240.0, 100.0, 15.0, "15× growth speed", "every ~4 minutes, stands on one leg for ~15 seconds. All plants and fruits/crops within ~13 studs grows ~15x faster")),
            "Flamboyance: Every ~4 minutes, stands on one leg for ~15 seconds. All plants and fruits/crops within ~13 studs grows ~15x faster"),
        
        PetBaseStats("Toucan", "Special", 35.0, 
            listOf(PetAbility("Tropical Lover", 0.0, 100.0, 1.5, "Tropical boost", "makes all nearby Tropical type plants have increased variant chance and grow bigger")),
            "Tropical Lover: Makes all nearby Tropical type plants have increased variant chance and grow bigger"),
        
        PetBaseStats("Sea Turtle", "Special", 40.0, 
            listOf(
                PetAbility("Shell Share", 688.0, 100.0, 1060.0, "wisdom share", "occasionally shares its wisdom to a random active pet granting bonus experience"),
                PetAbility("Water Splash", 149.0, 13.0, 13.0, "wet fruit", "occasionally has a chance to Wet a nearby fruit")
            ),
            "Shell Share: Occasionally shares its wisdom to a random active pet granting bonus experience. Water Splash: Occasionally has a chance to Wet a nearby fruit"),
        
        PetBaseStats("Orangutan", "Special", 30.0, 
            listOf(PetAbility("Helping Hands", 0.0, 15.0, 15.0, "save materials", "when crafting, each material has a chance for it not to be consumed")),
            "Helping Hands: When crafting, each material has a chance for it not to be consumed"),
        
        PetBaseStats("Seal", "Special", 25.0, 
            listOf(PetAbility("Seal the Deal", 0.0, 2.0, 2.0, "get pet back", "when selling pets, has a 2% chance to get the pet back as its egg equivalent")),
            "Seal the Deal: When selling pets, has a 2% chance to get the pet back as its egg equivalent"),
        
        PetBaseStats("Hedgehog", "Special", 18.0, 
            listOf(PetAbility("Prickly Lover", 0.0, 100.0, 1.25, "prickly fruit size", "makes nearby prickly fruit grow bigger")),
            "Prickly Lover: Makes nearby prickly fruit grow bigger"),
        
        PetBaseStats("Mole", "Special", 15.0, 
            listOf(PetAbility("Treasure Hunter", 120.0, 100.0, 100.0, "find gear/sheckles", "will occasionally dig down to find gear or sheckles")),
            "Treasure Hunter: Will occasionally dig down to find gear or sheckles"),
        
        PetBaseStats("Frog", "Special", 12.0, 
            listOf(PetAbility("Croak", 180.0, 100.0, 24.0, "advance growth", "will occasionally advance a nearby plant's growth by 24 hours")),
            "Croak: Will occasionally advance a nearby plant's growth by 24 hours"),
        
        PetBaseStats("Echo Frog", "Special", 15.0, 
            listOf(PetAbility("Echo Croak", 180.0, 100.0, 24.0, "advance growth", "will occasionally advance a nearby plant's growth by 24 hours")),
            "Echo Croak: Will occasionally advance a nearby plant's growth by 24 hours"),
        
        PetBaseStats("Night Owl", "Special", 45.0, 
            listOf(PetAbility("King of the Night", 0.0, 100.0, 5.0, "bonus XP/s", "grants bonus experience per second gain to all active pets")),
            "King of the Night: Grants bonus experience per second gain to all active pets"),
        
        PetBaseStats("Raccoon", "Special", 22.0, 
            listOf(PetAbility("Rascal", 240.0, 100.0, 100.0, "steal fruit", "occasionally steals (duplicates) fruit from other player's plot and hands it to the player")),
            "Rascal: Occasionally steals (duplicates) fruit from other player's plot and hands it to the player"),
        
        PetBaseStats("Meerkat", "Special", 28.0, 
            listOf(PetAbility("Lookout", 300.0, 100.0, 60.0, "advance cooldown", "occasionally goes to another pet and does a lookout for it. That pet advances cooldown. Has a chance to do it again after each lookout")),
            "Lookout: Occasionally goes to another pet and does a lookout for it. That pet advances cooldown. Has a chance to do it again after each lookout"),
        
        PetBaseStats("Sand Snake", "Special", 20.0, 
            listOf(PetAbility("Coiled Commerce", 0.0, 5.0, 5.0, "duplicate bought item", "buying from the seed/gear shop has a small chance to duplicate the bought item")),
            "Coiled Commerce: Buying from the seed/gear shop has a small chance to duplicate the bought item"),
        
        PetBaseStats("Axolotl", "Special", 25.0, 
            listOf(PetAbility("Summer Regeneration", 0.0, 10.0, 10.0, "summer fruit stay", "summer type fruits have a chance to stay after collecting")),
            "Summer Regeneration: Summer type fruits have a chance to stay after collecting"),
        
        PetBaseStats("Hyacinth Macaw", "Special", 38.0, 
            listOf(PetAbility("Cloudtouched Bird", 600.0, 100.0, 100.0, "Cloudtouched mutation", "occasionally has a chance to mutate nearby fruits Cloudtouched")),
            "Cloudtouched Bird: Occasionally has a chance to mutate nearby fruits Cloudtouched"),
        
        PetBaseStats("Fennec Fox", "Special", 32.0, 
            listOf(PetAbility("Sly", 480.0, 100.0, 1.0, "copy mutation", "occasionally goes to another player's random fruit, has a chance to copy 1 mutation from it and applies it to a random fruit")),
            "Sly: Occasionally goes to another player's random fruit, has a chance to copy 1 mutation from it and applies it to a random fruit"),
        
        PetBaseStats("Bagel Bunny", "Special", 35.0, 
            listOf(PetAbility("Carrot Eating", 25.0, 100.0, 5.0, "5× carrot value", "every 5–45s, eats a carrot for >5x value bonus")),
            "Every 5–45s, eats a carrot for >5x value bonus"),
        
        PetBaseStats("Pancake Mole", "Special", 30.0, 
            listOf(PetAbility("Treasure Digging", 45.0, 100.0, 100.0, "find treasure", "every 10–80s, digs down underground to find treasure. Can dig up gear or sheckles")),
            "Every 10–80s, digs down underground to find treasure. Can dig up gear or sheckles"),
        
        PetBaseStats("Sushi Bear", "Special", 50.0, 
            listOf(
                PetAbility("Chilled/Frozen", 45.0, 15.0, 15.0, "Chilled/Frozen mutation", "every 10–80s, >15% chance a nearby fruit becomes Chilled or Frozen"),
                PetAbility("Feed Pet", 385.0, 100.0, 25.0, "feed pet", "every 100–670s, flings a sushi towards a random pet and feeds it for 1–50% of its hunger")
            ),
            "Every 10–80s, >15% chance a nearby fruit becomes Chilled or Frozen. Every 100–670s, flings a sushi towards a random pet and feeds it for 1–50% of its hunger"),
        
        PetBaseStats("Spaghetti Sloth", "Special", 60.0, 
            listOf(PetAbility("Al dente", 200.0, 100.0, 100.0, "cooking mutations", "every 3:20–14:00m, goes to a nearby fruit and does-a-cooking! Applying Pasta, Sauce or Meatball mutation! If all Mutations are applied, Replaces with Spaghetti Mutation")),
            "Al dente: Every 3:20–14:00m, goes to a nearby fruit and does-a-cooking! Applying Pasta, Sauce or Meatball mutation! If all Mutations are applied, Replaces with Spaghetti Mutation"),
        
        PetBaseStats("French Fry Ferret", "Special", 70.0, 
            listOf(PetAbility("Level Up", 1200.0, 100.0, 1.0, "increase level", "every 20:00–60:32m, increases a random pet's level by 1! Ability cannot be mimicked or refreshed, However it can be sped up by pets such as the Dilophosaur")),
            "Every 20:00–60:32m, increases a random pet's level by 1! Ability cannot be mimicked or refreshed, However it can be sped up by pets such as the Dilophosaur")
    )
}

// Calculator class
class PetCalculator {
    
    fun calculatePetStats(
        petName: String,
        age: Int,
        weight: Double,
        mutationType: MutationType,
        toyType: ToyType
    ): CalculationResult {
        
        // Find pet base stats
        val pet = PetDatabase.pets.find { it.name == petName }
            ?: throw IllegalArgumentException("Pet not found: $petName")
        
        // Validate inputs - only age has limits, weight can be any number
        require(age in 1..100) { "Age must be between 1 and 100" }
        
        // Calculate current stats
        val currentStats = calculateStats(pet, age, weight, mutationType, toyType)
        
        // Calculate stats at age 100
        val age100Stats = calculateStats(pet, 100, weight, mutationType, toyType)
        
        return CalculationResult(currentStats, age100Stats)
    }
    
    private fun calculateStats(
        pet: PetBaseStats,
        age: Int,
        weight: Double,
        mutationType: MutationType,
        toyType: ToyType
    ): PetStats {
        
        // Calculate each ability based on the reference formulas
        val calculatedAbilities = pet.abilities.map { ability ->
            val (interval, chance, calculatedValue) = when (pet.name) {
                "Ostrich" -> calculateOstrich(ability, age, weight)
                "Peacock" -> calculatePeacock(ability, age, weight)
                "Capybara" -> calculateCapybara(ability, age, weight)
                "Scarlet Macaw" -> calculateScarletMacaw(ability, age, weight)
                "Mimic Octopus" -> calculateMimicOctopus(ability, age, weight)
                "Sea Turtle" -> calculateSeaTurtle(ability, age, weight)
                else -> calculateGeneric(ability, age, weight)
            }
            
            CalculatedAbility(
                name = ability.name,
                interval = interval,
                chance = chance,
                effect = ability.effect,
                description = ability.description,
                calculatedValue = calculatedValue
            )
        }
        
        return PetStats(calculatedAbilities)
    }
    
    // Ostrich - Eggsperience
    private fun calculateOstrich(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // BonusAge = BaseBonus + (OstrichAge × 0.5)
        val bonusAge = ability.baseEffect + (age * 0.5)
        return Triple(ability.baseInterval, ability.baseChance, bonusAge)
    }
    
    // Peacock - Utter Beauty
    private fun calculatePeacock(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // CooldownReduction = BaseReduction × (1 + Weight × 0.02)
        // Radius = BaseRadius + (Age × 0.3)
        val cooldownReduction = ability.baseEffect * (1 + weight * 0.02)
        val radius = 10.0 + (age * 0.3) // Base radius of 10 studs
        return Triple(ability.baseInterval, ability.baseChance, cooldownReduction)
    }
    
    // Capybara - Chill Zone
    private fun calculateCapybara(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // XPperSec = BaseXP + (Age × 0.1)
        // Radius = BaseRadius + (Weight × 0.2)
        val xpPerSec = ability.baseEffect + (age * 0.1)
        val radius = 15.48 + (weight * 0.2)
        return Triple(ability.baseInterval, ability.baseChance, xpPerSec)
    }
    
    // Scarlet Macaw - Verdant Bird
    private fun calculateScarletMacaw(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // MutationChance = BaseChance + (Age × 0.05)
        // Interval = BaseInterval - (Weight × 0.1)
        val mutationChance = ability.baseChance + (age * 0.05)
        val interval = (ability.baseInterval - (weight * 0.1)).coerceAtLeast(1.0)
        return Triple(interval, mutationChance, mutationChance)
    }
    
    // Mimic Octopus - Mimicry
    private fun calculateMimicOctopus(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // MimicPower = CopiedAbility × (1 + Age × 0.1)
        // MimicCooldown = BaseCooldown - (Weight × 0.3)
        val mimicPower = ability.baseEffect * (1 + age * 0.1)
        val mimicCooldown = (ability.baseInterval - (weight * 0.3)).coerceAtLeast(1.0)
        return Triple(mimicCooldown, ability.baseChance, mimicPower)
    }
    
    // Sea Turtle - Shell Share & Water Splash
    private fun calculateSeaTurtle(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        return when (ability.name) {
            "Shell Share" -> {
                // Based on reference website: 688 seconds at age 1, decreases with age
                val interval = (ability.baseInterval - (age * 0.5)).coerceAtLeast(1.0)
                val experience = ability.baseEffect * (1 + age * 0.1) * (1 + weight * 0.02)
                Triple(interval, ability.baseChance, experience)
            }
            "Water Splash" -> {
                // Based on reference website: 149 seconds at age 1, 13% chance
                val interval = (ability.baseInterval - (age * 0.5)).coerceAtLeast(1.0)
                val chance = (ability.baseChance + (age * 0.1)).coerceAtMost(100.0)
                Triple(interval, chance, chance)
            }
            else -> calculateGeneric(ability, age, weight)
        }
    }
    
    // Generic calculation for other pets
    private fun calculateGeneric(ability: PetAbility, age: Int, weight: Double): Triple<Double, Double, Double> {
        // Generic formula: AbilityPower = BasePower × (1 + Age × AgeMultiplier)
        // AbilityEffect = BaseEffect × (1 + Weight × WeightMultiplier)
        val ageMultiplier = 0.1
        val weightMultiplier = 0.02
        
        val interval = if (ability.baseInterval > 0) {
            (ability.baseInterval - (age * 0.5)).coerceAtLeast(1.0)
        } else {
            0.0
        }
        
        val chance = (ability.baseChance + (age * 0.1)).coerceAtMost(100.0)
        val effect = ability.baseEffect * (1 + age * ageMultiplier) * (1 + weight * weightMultiplier)
        
        return Triple(interval, chance, effect)
    }
    
    // Helper function to format time
    fun formatTime(seconds: Double): String {
        if (seconds == 0.0) return "Passive"
        
        val minutes = (seconds / 60).toInt()
        val remainingSeconds = (seconds % 60).toInt()
        
        return if (minutes > 0) {
            "$minutes:${String.format("%02d", remainingSeconds)}"
        } else {
            "${remainingSeconds}s"
        }
    }
    
    // Helper function to get pet description
    fun getPetDescription(petName: String): String {
        return PetDatabase.pets.find { it.name == petName }?.description ?: ""
    }
    
    // Helper function to search pets with improved search
    fun searchPets(query: String): List<PetBaseStats> {
        if (query.isBlank()) return PetDatabase.pets
        
        val searchTerms = query.lowercase().split(" ").filter { it.isNotBlank() }
        
        return PetDatabase.pets.filter { pet ->
            searchTerms.all { term ->
                pet.name.lowercase().contains(term) ||
                pet.rarity.lowercase().contains(term) ||
                pet.description.lowercase().contains(term) ||
                pet.abilities.any { ability ->
                    ability.name.lowercase().contains(term) ||
                    ability.effect.lowercase().contains(term) ||
                    ability.description.lowercase().contains(term)
                }
            }
        }
    }
}
