package com.example.mychat.data

import com.example.mychat.data.model.NewsArticle
import com.example.mychat.data.model.LibraryArticle

object SampleDataProvider {
    
    fun getNewsArticles(): List<NewsArticle> = listOf(
        NewsArticle(
            id = "news_1",
            title = "Tesla Unveils Revolutionary 4680 Battery Technology",
            summary = "Tesla's new 4680 battery cells promise 5x energy density and 6x power increase, potentially revolutionizing electric vehicle range and performance.",
            content = "Tesla has announced a breakthrough in battery technology with their new 4680 battery cells. These cylindrical cells are 46mm in diameter and 80mm in height, offering significant improvements over previous generations. The new technology promises to deliver 5 times the energy density and 6 times the power of Tesla's previous battery cells.\n\nThe 4680 cells feature a tabless design that reduces thermal issues and improves manufacturing efficiency. This innovation could lead to electric vehicles with ranges exceeding 500 miles on a single charge, making EVs more practical for long-distance travel.\n\nTesla plans to begin mass production of these batteries in their new Gigafactory facilities, with the first vehicles equipped with 4680 cells expected to roll off production lines by late 2024.",
            publishDate = "2024-01-15",
            author = "Sarah Chen",
            imageUrl = null
        ),
        NewsArticle(
            id = "news_2",
            title = "Global EV Sales Surge 40% in 2023",
            summary = "Electric vehicle sales worldwide reached record highs in 2023, with China leading the market and Europe showing strong growth.",
            content = "The global electric vehicle market experienced unprecedented growth in 2023, with sales increasing by 40% compared to the previous year. According to the International Energy Agency (IEA), over 14 million electric vehicles were sold worldwide.\n\nChina dominated the market with 8.1 million EV sales, representing nearly 60% of global sales. Europe followed with 3.2 million units, while the United States saw 1.4 million EV sales. The growth was driven by improved battery technology, expanding charging infrastructure, and government incentives.\n\nIndustry experts predict that this trend will continue, with EVs expected to represent 30% of all vehicle sales by 2030. Major automakers are investing heavily in electric platforms and battery technology to meet growing demand.",
            publishDate = "2024-01-10",
            author = "Michael Rodriguez",
            imageUrl = null
        ),
        NewsArticle(
            id = "news_3",
            title = "Solid-State Batteries: The Next EV Revolution",
            summary = "Toyota and Samsung announce breakthroughs in solid-state battery technology, promising faster charging and longer range for electric vehicles.",
            content = "Solid-state batteries are emerging as the next major breakthrough in electric vehicle technology. Unlike traditional lithium-ion batteries that use liquid electrolytes, solid-state batteries use solid electrolytes, offering several advantages.\n\nToyota recently announced that their solid-state batteries can charge to 80% capacity in just 10 minutes and offer a range of over 600 miles. Samsung has also made significant progress, with their solid-state batteries showing improved safety and longevity.\n\nThe main challenges remain in manufacturing scale and cost. However, both companies expect to have solid-state batteries in commercial vehicles by 2027. This technology could eliminate range anxiety and make electric vehicles as convenient as traditional gasoline cars.",
            publishDate = "2024-01-08",
            author = "Dr. Emily Watson",
            imageUrl = null
        ),
        NewsArticle(
            id = "news_4",
            title = "Charging Infrastructure Expansion Accelerates",
            summary = "Major investments in fast-charging networks across North America and Europe aim to eliminate range anxiety for EV drivers.",
            content = "The expansion of electric vehicle charging infrastructure is accelerating rapidly across major markets. In the United States, the Biden administration's $7.5 billion investment in charging infrastructure is beginning to show results, with over 1,000 new fast-charging stations installed in the past quarter.\n\nEurope is also seeing significant growth, with the European Union's goal of having 1 million public charging points by 2025 well on track. Companies like Electrify America, ChargePoint, and Ionity are leading the deployment of ultra-fast charging networks.\n\nThe new generation of charging stations can deliver up to 350kW of power, enabling compatible vehicles to charge from 10% to 80% in under 20 minutes. This infrastructure development is crucial for widespread EV adoption and addressing consumer concerns about charging availability.",
            publishDate = "2024-01-05",
            author = "James Thompson",
            imageUrl = null
        ),
        NewsArticle(
            id = "news_5",
            title = "Electric Trucks Gain Momentum in Commercial Sector",
            summary = "Major logistics companies are transitioning to electric trucks, with new models from Volvo, Mercedes, and Rivian leading the charge.",
            content = "The commercial trucking industry is experiencing a significant shift toward electrification. Major logistics companies including FedEx, UPS, and DHL have announced large-scale deployments of electric delivery trucks.\n\nVolvo Trucks recently delivered its first batch of electric semi-trucks to customers in Europe, while Mercedes-Benz's eActros is gaining traction in urban delivery applications. In North America, Rivian's electric delivery vans for Amazon are becoming a common sight in many cities.\n\nThe transition is driven by total cost of ownership benefits, environmental regulations, and improved battery technology. Electric trucks offer lower operating costs due to reduced fuel and maintenance expenses, making them increasingly attractive to fleet operators despite higher upfront costs.",
            publishDate = "2024-01-03",
            author = "Lisa Park",
            imageUrl = null
        )
    )
    
    fun getLibraryArticles(): List<LibraryArticle> = listOf(
        LibraryArticle(
            id = "lib_1",
            title = "Understanding Electric Vehicle Battery Technology",
            summary = "A comprehensive guide to how EV batteries work, different types available, and factors affecting battery life and performance.",
            content = "Electric vehicle batteries are the heart of any EV, determining its range, performance, and overall user experience. This comprehensive guide explores the different types of batteries used in electric vehicles and how they work.\n\n**Lithium-Ion Batteries**\nMost modern EVs use lithium-ion batteries due to their high energy density and relatively long lifespan. These batteries consist of cells that store and release electrical energy through chemical reactions. The most common chemistries include:\n\n- **NMC (Nickel Manganese Cobalt)**: Offers good balance of energy density, power, and safety\n- **LFP (Lithium Iron Phosphate)**: Provides excellent safety and longevity but lower energy density\n- **NCA (Nickel Cobalt Aluminum)**: High energy density but requires careful thermal management\n\n**Battery Management Systems**\nModern EV batteries include sophisticated management systems that monitor cell voltage, temperature, and current flow. These systems ensure optimal performance and safety by preventing overcharging, overheating, and deep discharge.\n\n**Factors Affecting Battery Life**\n- Temperature extremes (both hot and cold)\n- Charging habits (frequent fast charging vs. slow charging)\n- Depth of discharge cycles\n- Age and calendar life\n\n**Future Technologies**\nEmerging technologies like solid-state batteries and lithium-metal anodes promise even better performance, with faster charging times and higher energy densities.",
            author = "Dr. Robert Kim",
            publishDate = "2023-12-15",
            tags = listOf("battery", "technology", "lithium-ion", "chemistry"),
            readingTimeMinutes = 12,
            difficulty = "Intermediate"
        ),
        LibraryArticle(
            id = "lib_2",
            title = "EV Charging: Types, Speeds, and Best Practices",
            summary = "Everything you need to know about charging your electric vehicle, from home charging to public fast-charging networks.",
            content = "Charging is one of the most important aspects of electric vehicle ownership. Understanding the different types of charging and best practices can help you maximize your EV experience.\n\n**Charging Levels**\n\n**Level 1 Charging (120V AC)**\n- Uses standard household outlets\n- Charging speed: 2-5 miles of range per hour\n- Best for: Overnight charging, plug-in hybrids\n- Equipment: Usually included with vehicle\n\n**Level 2 Charging (240V AC)**\n- Requires 240V outlet (like electric dryer)\n- Charging speed: 10-60 miles of range per hour\n- Best for: Home charging, workplace charging\n- Equipment: Requires installation of charging station\n\n**DC Fast Charging (Level 3)**\n- High-power charging stations\n- Charging speed: 60-200+ miles of range in 20-30 minutes\n- Best for: Long trips, quick top-ups\n- Equipment: Public charging networks\n\n**Charging Best Practices**\n- Charge to 80% for daily use, 100% only when needed for long trips\n- Avoid letting battery drop below 20% regularly\n- Use slower charging when possible to extend battery life\n- Precondition battery in extreme temperatures\n\n**Home Charging Setup**\nInstalling a Level 2 charger at home provides the most convenient charging experience. Consider factors like electrical panel capacity, installation location, and smart charging features when selecting equipment.",
            author = "Jennifer Martinez",
            publishDate = "2023-12-10",
            tags = listOf("charging", "infrastructure", "home-charging", "fast-charging"),
            readingTimeMinutes = 10,
            difficulty = "Beginner"
        ),
        LibraryArticle(
            id = "lib_3",
            title = "Electric Vehicle Maintenance: What's Different?",
            summary = "Learn how EV maintenance differs from traditional vehicles and what you need to know to keep your electric car running smoothly.",
            content = "Electric vehicles require significantly less maintenance than traditional internal combustion engine vehicles, but there are still important considerations for EV owners.\n\n**Reduced Maintenance Requirements**\nEVs have fewer moving parts than conventional vehicles:\n- No oil changes required\n- No spark plugs, air filters, or fuel filters\n- Regenerative braking reduces brake pad wear\n- No transmission fluid changes\n\n**EV-Specific Maintenance**\n- **Battery Health Monitoring**: Regular software updates and battery conditioning\n- **Cooling System**: Maintain battery and motor cooling systems\n- **Tire Rotation**: EVs can be heavier, requiring more frequent tire maintenance\n- **Software Updates**: Keep vehicle software current for optimal performance\n\n**Cost Savings**\nStudies show EVs cost 40-50% less to maintain over their lifetime compared to gasoline vehicles. The main savings come from:\n- No oil changes ($500-800/year savings)\n- Reduced brake maintenance due to regenerative braking\n- Fewer fluid changes and filter replacements\n\n**When to Service**\nMost EVs require service every 12,000-15,000 miles or annually, compared to 3,000-7,500 miles for conventional vehicles.",
            author = "Mark Stevens",
            publishDate = "2023-12-05",
            tags = listOf("maintenance", "cost-savings", "service", "battery-care"),
            readingTimeMinutes = 8,
            difficulty = "Beginner"
        ),
        LibraryArticle(
            id = "lib_4",
            title = "The Environmental Impact of Electric Vehicles",
            summary = "A detailed analysis of how electric vehicles compare to gasoline cars in terms of environmental impact throughout their lifecycle.",
            content = "Understanding the true environmental impact of electric vehicles requires examining their entire lifecycle, from manufacturing to disposal.\n\n**Manufacturing Phase**\nEV production initially has a higher carbon footprint than conventional vehicles, primarily due to battery manufacturing. The production of lithium-ion batteries is energy-intensive and requires mining of materials like lithium, cobalt, and nickel.\n\n**Operational Phase**\nDuring operation, EVs produce zero direct emissions. However, their environmental impact depends on the electricity grid:\n- **Clean Grid**: In regions with renewable energy, EVs have minimal operational impact\n- **Coal-Heavy Grid**: Even with coal power, EVs typically produce 50% fewer emissions than gasoline cars\n- **Mixed Grid**: Most regions see 60-70% reduction in emissions\n\n**End-of-Life Considerations**\nEV batteries can be recycled, recovering valuable materials:\n- 95% of lithium can be recovered\n- Cobalt and nickel are highly recyclable\n- Second-life applications for stationary energy storage\n\n**Lifecycle Analysis**\nComprehensive studies show that EVs produce 50-70% fewer lifetime emissions than comparable gasoline vehicles, even accounting for manufacturing and electricity generation.\n\n**Future Improvements**\nAs the electrical grid becomes cleaner and battery recycling improves, the environmental advantage of EVs will continue to grow.",
            author = "Dr. Amanda Green",
            publishDate = "2023-11-28",
            tags = listOf("environment", "lifecycle", "emissions", "sustainability"),
            readingTimeMinutes = 15,
            difficulty = "Intermediate"
        ),
        LibraryArticle(
            id = "lib_5",
            title = "Choosing Your First Electric Vehicle",
            summary = "A buyer's guide to selecting the right electric vehicle based on your needs, budget, and driving patterns.",
            content = "Choosing your first electric vehicle can be overwhelming with so many options available. This guide helps you make an informed decision.\n\n**Assess Your Needs**\n- **Daily Driving Distance**: Most EVs offer 200-400 miles of range\n- **Charging Access**: Do you have home charging capability?\n- **Vehicle Type**: Sedan, SUV, truck, or compact car?\n- **Budget**: Consider purchase price, incentives, and operating costs\n\n**Key Factors to Consider**\n\n**Range and Efficiency**\n- EPA-rated range vs. real-world conditions\n- Impact of weather, driving style, and terrain\n- Efficiency ratings (MPGe - miles per gallon equivalent)\n\n**Charging Capabilities**\n- Maximum charging speed (kW)\n- Charging port type (CCS, CHAdeMO, Tesla)\n- Onboard charger capacity\n\n**Technology and Features**\n- Infotainment system and smartphone integration\n- Advanced driver assistance systems\n- Over-the-air update capability\n\n**Popular First EV Choices**\n- **Compact**: Nissan Leaf, Chevrolet Bolt\n- **Luxury Sedan**: Tesla Model S, BMW i4\n- **SUV**: Tesla Model Y, Ford Mustang Mach-E\n- **Truck**: Ford F-150 Lightning, Rivian R1T\n\n**Financial Considerations**\n- Federal tax credits up to $7,500\n- State and local incentives\n- Lower fuel and maintenance costs\n- Resale value considerations",
            author = "Carlos Rodriguez",
            publishDate = "2023-11-20",
            tags = listOf("buying-guide", "first-ev", "selection", "budget"),
            readingTimeMinutes = 12,
            difficulty = "Beginner"
        ),
        LibraryArticle(
            id = "lib_6",
            title = "Understanding EV Incentives and Tax Credits",
            summary = "Navigate the complex landscape of federal, state, and local incentives available for electric vehicle purchases.",
            content = "Electric vehicle incentives can significantly reduce the cost of going electric, but understanding the various programs can be complex.\n\n**Federal Tax Credits**\nThe federal EV tax credit provides up to $7,500 for new electric vehicle purchases:\n- Credit amount depends on battery capacity\n- Manufacturer cap: 200,000 vehicles per manufacturer\n- Income limits apply for buyers\n- Must have tax liability to claim full credit\n\n**State Incentives**\nMany states offer additional incentives:\n- **California**: Up to $7,000 rebate through CVRP\n- **Colorado**: $5,000 tax credit\n- **New York**: $2,000 rebate\n- **Texas**: Various local utility rebates\n\n**Local and Utility Programs**\n- Municipal rebates and tax exemptions\n- Utility company rebates for home charging equipment\n- HOV lane access and reduced toll fees\n- Free or discounted public parking\n\n**Used EV Credits**\nNew federal programs provide credits for used EVs:\n- Up to $4,000 for qualifying used EVs\n- Income restrictions apply\n- Vehicle must be at least 2 years old\n\n**Commercial Incentives**\n- Section 179 deduction for business vehicles\n- Accelerated depreciation schedules\n- State-specific commercial rebates\n\n**How to Claim**\n- Keep all purchase documentation\n- File IRS Form 8936 for federal credits\n- Check state-specific application processes\n- Some incentives applied at point of sale",
            author = "Patricia Wong",
            publishDate = "2023-11-15",
            tags = listOf("incentives", "tax-credits", "rebates", "savings"),
            readingTimeMinutes = 10,
            difficulty = "Intermediate"
        ),
        LibraryArticle(
            id = "lib_7",
            title = "Winter Driving with Electric Vehicles",
            summary = "Tips and strategies for maximizing EV performance and range during cold weather conditions.",
            content = "Cold weather can impact electric vehicle performance, but with proper preparation and techniques, you can minimize range loss and maintain comfort.\n\n**How Cold Affects EVs**\n- Battery chemistry slows down in cold temperatures\n- Typical range reduction: 20-40% in freezing conditions\n- Heating the cabin uses significant energy\n- Regenerative braking may be reduced\n\n**Pre-Conditioning Strategies**\n- Warm the vehicle while plugged in\n- Use scheduled departure features\n- Pre-heat the battery and cabin\n- Set climate control before unplugging\n\n**Driving Techniques**\n- Use Eco mode to maximize efficiency\n- Utilize seat and steering wheel heaters instead of cabin heat\n- Plan for reduced range and more frequent charging\n- Keep battery charge above 20% in extreme cold\n\n**Equipment and Preparation**\n- Winter tires improve traction and efficiency\n- Keep emergency kit with warm clothes and blankets\n- Download charging network apps for backup options\n- Monitor weather forecasts for trip planning\n\n**Charging in Cold Weather**\n- Battery may charge slower when cold\n- Some vehicles warm battery during fast charging\n- Allow extra time for charging sessions\n- Keep charging cables flexible and clean\n\n**Garage Storage Benefits**\n- Storing EV in heated garage maintains battery temperature\n- Reduces energy needed for pre-conditioning\n- Protects charging equipment from weather",
            author = "Nordic EV Team",
            publishDate = "2023-11-10",
            tags = listOf("winter", "cold-weather", "range", "efficiency"),
            readingTimeMinutes = 9,
            difficulty = "Intermediate"
        )
    )
}
