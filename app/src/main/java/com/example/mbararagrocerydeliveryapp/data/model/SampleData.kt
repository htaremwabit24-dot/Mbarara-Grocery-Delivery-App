package com.example.mbararagrocerydeliveryapp.data.model

object SampleData {
    val sampleVendors = listOf(
        Vendor(
            vendorId = "v1",
            shopName = "Central Market Stall #12",
            category = "Fresh Produce",
            addressName = "Mbarara Main Central Market, Stall 12",
            latitude = -0.6072,
            longitude = 30.6585,
            phone = "+256772111222",
            rating = 4.8,
            isOpen = true,
            payoutPhone = "0772111222"
        ),
        Vendor(
            vendorId = "v2",
            shopName = "Rwebikoona Fresh Produce",
            category = "Fruits & Veggies",
            addressName = "Rwebikoona Market, Hub A",
            latitude = -0.6120,
            longitude = 30.6500,
            phone = "+256788333444",
            rating = 4.7,
            isOpen = true,
            payoutPhone = "0788333444"
        ),
        Vendor(
            vendorId = "v3",
            shopName = "High Street Dairy & Meats",
            category = "Dairy & Meats",
            addressName = "High Street Opp. Stanbic Bank",
            latitude = -0.6090,
            longitude = 30.6560,
            phone = "+256701555666",
            rating = 4.9,
            isOpen = true,
            payoutPhone = "0701555666"
        )
    )

    val sampleProducts = listOf(
        Product(
            productId = "p1",
            vendorId = "v1",
            vendorName = "Central Market Stall #12",
            name = "Fresh Matooke Bunch",
            description = "Large, organic green Matooke bunch freshly harvested from Rwampara plantations in Ankole. Perfect for steaming local meals.",
            priceUGX = 18000.0,
            category = "Produce",
            unit = "bunch",
            imageUrl = "🍌",
            isAvailable = true,
            stockQuantity = 25
        ),
        Product(
            productId = "p2",
            vendorId = "v1",
            vendorName = "Central Market Stall #12",
            name = "Fresh Red Tomatoes",
            description = "Firm, sun-ripened red tomatoes sourced directly from Mbarara valley farms. Sold per kilogram.",
            priceUGX = 3500.0,
            category = "Produce",
            unit = "kg",
            imageUrl = "🍅",
            isAvailable = true,
            stockQuantity = 50
        ),
        Product(
            productId = "p3",
            vendorId = "v2",
            vendorName = "Rwebikoona Fresh Produce",
            name = "Dry Yellow Onions",
            description = "Freshly harvested local yellow onions with strong aromatic flavor for stews and cooking.",
            priceUGX = 4000.0,
            category = "Produce",
            unit = "kg",
            imageUrl = "🧅",
            isAvailable = true,
            stockQuantity = 40
        ),
        Product(
            productId = "p4",
            vendorId = "v2",
            vendorName = "Rwebikoona Fresh Produce",
            name = "Sweet Passion Fruits",
            description = "Aromatic purple passion fruits packed with sweet juice and vitamin C from Kasese-Mbarara belt.",
            priceUGX = 6000.0,
            category = "Produce",
            unit = "kg",
            imageUrl = "🥭",
            isAvailable = true,
            stockQuantity = 30
        ),
        Product(
            productId = "p5",
            vendorId = "v3",
            vendorName = "High Street Dairy & Meats",
            name = "Fresh Raw Cow Milk",
            description = "Pure, unskimmed farm-fresh cow milk collected daily from Kiruhura cattle farms in Western Uganda.",
            priceUGX = 2000.0,
            category = "Dairy",
            unit = "litre",
            imageUrl = "🥛",
            isAvailable = true,
            stockQuantity = 100
        ),
        Product(
            productId = "p6",
            vendorId = "v3",
            vendorName = "High Street Dairy & Meats",
            name = "Fresh Boneless Beef",
            description = "Government-inspected, lean tender boneless beef cut daily at High Street butcheries.",
            priceUGX = 15000.0,
            category = "Meat",
            unit = "kg",
            imageUrl = "🥩",
            isAvailable = true,
            stockQuantity = 15
        ),
        Product(
            productId = "p7",
            vendorId = "v1",
            vendorName = "Central Market Stall #12",
            name = "Dry Kidney Beans (Nambale)",
            description = "Hand-picked, clean dry Nambale kidney beans. High protein staple for home cooking.",
            priceUGX = 4500.0,
            category = "Staples",
            unit = "kg",
            imageUrl = "🫘",
            isAvailable = true,
            stockQuantity = 60
        )
    )
}
