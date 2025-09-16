# Grow a Garden Pet Calculator

An Android app that helps players of the Roblox game "Grow a Garden" calculate their pet stats and optimize their gameplay.

## Features

- **Complete Pet Database**: 25 special pets with unique abilities
- **Real Pet Abilities**: Accurate intervals, chances, and effects based on actual game mechanics
- **Stat Calculation**: Calculate current pet stats based on age, weight, mutation type, and toy buffs
- **Age 100 Prediction**: See what your pet's stats will be at maximum age (100)
- **Time Formatting**: Displays intervals in MM:SS format for easy reading
- **Pet Descriptions**: Shows detailed descriptions of each pet's abilities
- **Advanced Search**: Multi-word search across pet names, abilities, and descriptions
- **Unlimited Weight**: Accept any weight value including decimals and negative numbers
- **Modern UI**: Beautiful Material 3 design with enhanced visual feedback

## Pet Database

### Special Pets (25 Pets)
- **Ostrich**: Eggsperience - grants pets hatched from eggs an age bonus
- **Peacock**: Utter Beauty - occasionally fans its feathers and all nearby pets will advance ability cooldowns
- **Capybara**: Chill Zone - all pets within 15.48 studs won't lose hunger and will gain 3.48xp every second
- **Scarlet Macaw**: Verdant Bird - every 11:51 minutes, 15.95% chance to mutate a nearby fruit with Verdant mutation
- **Mimic Octopus**: Mimicry - every 20 minutes, mimics and copies an ability from another pet
- **Flamingo**: Flamboyance - every ~4 minutes, stands on one leg for ~15 seconds. All plants and fruits/crops within ~13 studs grows ~15x faster
- **Toucan**: Tropical Lover - makes all nearby Tropical type plants have increased variant chance and grow bigger
- **Sea Turtle**: Shell Share + Water Splash - shares wisdom and wets fruit
- **Orangutan**: Helping Hands - when crafting, each material has a chance for it not to be consumed
- **Seal**: Seal the Deal - when selling pets, has a 2% chance to get the pet back as its egg equivalent
- **Hedgehog**: Prickly Lover - makes nearby prickly fruit grow bigger
- **Mole**: Treasure Hunter - will occasionally dig down to find gear or sheckles
- **Frog**: Croak - will occasionally advance a nearby plant's growth by 24 hours
- **Echo Frog**: Echo Croak - will occasionally advance a nearby plant's growth by 24 hours
- **Night Owl**: King of the Night - grants bonus experience per second gain to all active pets
- **Raccoon**: Rascal - occasionally steals (duplicates) fruit from other player's plot
- **Meerkat**: Lookout - occasionally goes to another pet and does a lookout for it, advancing cooldown
- **Sand Snake**: Coiled Commerce - buying from the seed/gear shop has a small chance to duplicate the bought item
- **Axolotl**: Summer Regeneration - summer type fruits have a chance to stay after collecting
- **Hyacinth Macaw**: Cloudtouched Bird - occasionally has a chance to mutate nearby fruits Cloudtouched
- **Fennec Fox**: Sly - occasionally goes to another player's random fruit, has a chance to copy 1 mutation
- **Bagel Bunny**: Every 5–45s, eats a carrot for >5x value bonus
- **Pancake Mole**: Every 10–80s, digs down underground to find treasure
- **Sushi Bear**: Dual abilities - Chilled/Frozen mutations and feeding pets
- **Spaghetti Sloth**: Al dente - every 3:20–14:00m, applies cooking mutations (Pasta, Sauce, Meatball, or Spaghetti)
- **French Fry Ferret**: Level Up - every 20:00–60:32m, increases a random pet's level by 1

## How to Use

1. **Search & Choose Pet**: Use the enhanced search field to find pets by name, ability, or description
2. **Input Parameters**:
   - Age (1-100)
   - Weight (any number, including decimals and negative values)
   - Mutation Type: Normal (×1.0), Golden (+10%), Rainbow (+20%)
   - Toy Buff: None (×1.0), Small (+10%), Medium (+20%)
3. **Calculate**: Tap "Calculate Stats" to see results
4. **View Results**: See both current stats and predicted stats at age 100

## Enhanced Search Functionality

The improved search feature allows you to quickly find pets by:
- **Multi-word Search**: Type "flamingo growth" to find Flamingo
- **Ability Search**: Search "mimic" to find Mimic Octopus
- **Description Search**: Search "tropical" to find Toucan
- **Partial Matches**: Search "bear" to find Sushi Bear

The search is case-insensitive and searches across:
- Pet names
- Ability names and effects
- Pet descriptions
- All search terms must match for results

## Stat Formulas

### XP Bonus
```
XP = BaseXP × (1 + (Weight / 100)) × MutationMultiplier × ToyMultiplier
```

### Ability Interval
```
Interval = BaseInterval - (Age × 0.5)
```
(Higher age = shorter interval = faster activation)

### Success Chance
```
Chance = BaseChance + (Age × 0.1)
```

## UI Improvements

- **Modern Design**: Material 3 with enhanced cards and elevation
- **Visual Feedback**: Color-coded sections and emojis for better readability
- **Enhanced Search**: Multi-word search with real-time filtering
- **Better Results Display**: Individual cards for each ability with icons
- **Error Handling**: Clear error messages with icons
- **Responsive Layout**: Optimized for different screen sizes

## Building and Running

1. Open the project in Android Studio
2. Sync Gradle files
3. Build the project: `./gradlew build`
4. Run on an emulator or device

## Requirements

- Android Studio
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 35 (Android 15)
- Kotlin 1.9+
- Jetpack Compose

## Game Context

This calculator is designed for the Roblox game "Grow a Garden" where players:
- Collect and raise special pets with unique abilities
- Use pets to generate XP, boost farming efficiency, and apply mutations
- Optimize pet combinations for maximum farming output
- Understand how age, weight, mutations, and toys affect pet performance

The app helps players understand how their pet's age, weight, mutations, and toys affect their performance in the game, making it easier to choose the best pets for their farming strategy.
