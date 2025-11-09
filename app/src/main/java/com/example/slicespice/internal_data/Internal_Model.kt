package com.example.slicespice.internal_data


import com.example.slicespice.R


data class InternalModel(
    var title: Int,
    var theMethod: Int,
    var tools: Int,
    var image: Int,
    val category: Category,
)

public var listOfAll = listOf(
    InternalModel(
        title = R.string.botato_in_oven_title,
        theMethod = R.string.botato_in_oven_method,
        tools = R.string.botato_in_oven_tools,
        image = R.drawable.botato_in_oven,
        category = Category.VEGETABLES,

    ),

    InternalModel(
        title = R.string.pizza_tako_title,
        theMethod = R.string.pizza_tako_method,
        tools = R.string.pizza_tako_tools,
        image = R.drawable.pizza_tako,
        category = Category.PASTRY,
    ),
    InternalModel(
        title = R.string.bamia_in_the_oven_title,
        theMethod = R.string.bamia_in_the_oven_method,
        tools = R.string.bamia_in_the_oven_tools,
        image = R.drawable.bamia_in_the_oven,
        category = Category.VEGETABLES,
    ),
    InternalModel(
        image = R.drawable.chicken_with_vegetables,
        title = R.string.chicken_with_vegetables_title,
        tools = R.string.chicken_with_vegetables_tools,
        theMethod = R.string.chicken_with_vegetables_method,
        category = Category.MEAT,
    ),
    InternalModel(
        image = R.drawable.asudi_chichen_kabsa,
        title = R.string.asudi_chichen_kabsa_title,
        tools = R.string.asudi_chichen_kabsa_tools,
        theMethod = R.string.asudi_chichen_kabsa_method,
        category = Category.MEAT,
    ),
    InternalModel(
        image = R.drawable.grilled_leg,
        title = R.string.grilled_lage_title,
        tools = R.string.grilled_lage_tools,
        theMethod = R.string.grilled_lage_method,
        category = Category.MEAT,
    ),

    InternalModel(
        image = R.drawable.molokhia,
        title = R.string.molokhia_title,
        tools = R.string.molokhia_tools,
        theMethod = R.string.molokhia_method,
        category = Category.VEGETABLES,
    ),
    InternalModel(
        image = R.drawable.meet_kapsa,
        title = R.string.meet_kapsa_title,
        tools = R.string.meet_kapsa_tools,
        theMethod = R.string.meet_kapsa_method,
        category = Category.MEAT,
    ),
    InternalModel(
        image = R.drawable.pasta_mozzarella,
        title = R.string.pasta_mozzarella_title,
        tools = R.string.pasta_mozzarella_tools,
        theMethod = R.string.pasta_mozzarella_method,
        category = Category.PASTRY,
    ),
    InternalModel(
        image = R.drawable.fatta,
        title = R.string.fatta_title,
        tools = R.string.fatta_tools,
        theMethod = R.string.fatta_method,
        category = Category.MEAT,
    ),
    InternalModel(
        image = R.drawable.eggs_dish,
        title = R.string.eggs_dish_title,
        tools = R.string.eggs_dish_tools,
        theMethod = R.string.eggs_dish_method,
        category = Category.BREAKFAST,
    ),
    InternalModel(
        image = R.drawable.foul_tahini,
        title = R.string.foul_tahini_title,
        tools = R.string.foul_tahini_tools,
        theMethod = R.string.foul_tahini_method,
        category = Category.BREAKFAST,
    ),
    InternalModel(
        image = R.drawable.omelette_veggie,
        title = R.string.omelette_veggie_title,
        tools = R.string.omelette_veggie_tools,
        theMethod = R.string.omelette_veggie_method,
        category = Category.BREAKFAST,
    ),
    InternalModel(
        image = R.drawable.fish_rice,
        title = R.string.fish_rice_title,
        tools = R.string.fish_rice_tools,
        theMethod = R.string.fish_rice_method,
        category = Category.FISH
    ),
    InternalModel(
        image = R.drawable.fish_tray,
        title = R.string.fish_tray_title,
        tools = R.string.fish_tray_tools,
        theMethod = R.string.fish_tray_method,
        category = Category.FISH
    ),
    InternalModel(
        image = R.drawable.seafood_tagine,
        title = R.string.seafood_tagine_title,
        tools = R.string.seafood_tagine_tools,
        theMethod = R.string.seafood_tagine_method,
        category = Category.FISH
    ),
    InternalModel(
        image = R.drawable.pasta_tuna_shrimp,
        title = R.string.pasta_tuna_shrimp_title,
        tools = R.string.pasta_tuna_shrimp_tools,
        theMethod = R.string.pasta_tuna_shrimp_method,
        category = Category.FISH
    ),
    InternalModel(
        image = R.drawable.rice_shrimp,
        title = R.string.rice_shrimp_title,
        tools = R.string.rice_shrimp_tools,
        theMethod = R.string.rice_shrimp_method,
        category = Category.FISH
    ),
    InternalModel(
        image = R.drawable.saj_meat_pizza,
        title = R.string.saj_meat_pizza_title,
        tools = R.string.saj_meat_pizza_tools,
        theMethod = R.string.saj_meat_pizza_title,
        category = Category.PASTRY
    ),
    InternalModel(
        image = R.drawable.chicken_mortadella_pizza,
        title = R.string.chicken_mortadella_pizza_title,
        tools = R.string.chicken_mortadella_pizza_tools,
        theMethod = R.string.chicken_mortadella_pizza_method,
        category = Category.PASTRY
    ),
    InternalModel(
        image = R.drawable.salami_pizza,
        title = R.string.salami_pizza_title,
        tools = R.string.salami_pizza_tools,
        theMethod = R.string.salami_pizza_method,
        category = Category.PASTRY
    ),
    InternalModel(
        image = R.drawable.pepperoni_pizza,
        title = R.string.pepperoni_pizza_title,
        tools = R.string.pepperoni_pizza_tools,
        theMethod = R.string.pepperoni_pizza_method,
        category = Category.PASTRY
    ),
    InternalModel(
        image = R.drawable.minced_meat_pizza,
        title = R.string.minced_meat_pizza_title,
        tools = R.string.minced_meat_pizza_tools,
        theMethod = R.string.minced_meat_pizza_method,
        category = Category.PASTRY
    ),


    )


public val collectItems = listOf(
    "الفطار",
    "اسماك",
    "لحوم",
    "خضار",
    "معجنات",
)

public val listOfRow = listOfAll.filterIndexed { index, _ ->
    index in listOf(0, 1, 2, 3, 4)
}