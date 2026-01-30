package com.example.touristapp;

import java.util.ArrayList;
import java.util.List;

public class AppData {

    private static List<Destination> cachedDestinations = null;

    public static List<Destination> getDestinations() {
        if (cachedDestinations == null) {
            cachedDestinations = new ArrayList<>();

            cachedDestinations.add(new Destination(
                    "Gua Kelam",
                    "Kaki Bukit",
                    "Nature",
                    "4.6",
                    "370-Meter Cave Walk",
                    "Tin Mining History",
                    "Secret Garden (Wang Tangga)",
                    "Underground River",
                    "Category\t\t\tMalaysian\t\t\tNon-Malaysian\nAdult\t\t\t\t\t\tRM 2.00\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 1.00\t\t\t\t\tRM3.00\n(Disabled)\t\tFREE\t\t\t\t\t\t\tFREE\nBuggy ride: \t\t\t\t\tRM1/pax\nParking fee: \t\t\t\tRM 1\nExtra guide fee: \tRM 150",
                    6.64926219801917,
                    100.202144659758,
                    "Gua Kelam, located near Kaki Bukit in Perlis, is a historic limestone cave once used by tin miners, featuring a 1.5-km walkway through dark caverns lined with old mining tracks. It offers visitors a unique blend of natural beauty, wildlife, and mining heritage.",
                    "Extra flashlight, good adventuring wear.",
                    "If you bring children, always hold their hands as the rail gap is quite big.",
                    "Some local stalls available",
                    "Good",
                    "Average",
                    "Good",
                    "\tMonday - Tuesday: 9:00 AM - 5:30 PM\n\t\t\t\tWednesday: Closed\n\t\t\t\tSaturday - Sunday: 9:00 AM - 6:00 PM",
                    "+6019-541 1105",
                    R.drawable.gua_kelam,
                    "gua_kelam"
            ));

            cachedDestinations.add(new Destination(
                    "Wang Burma Cave",
                    "Taman Negeri Perlis, Kaki Bukit",
                    "Adventure",
                    "4.4",
                    "Wang Burma 1 (The Scenic Cave)",
                    "Wang Burma 2 (The Adventure Cave)",
                    "Unique Biodiversity",
                    "Limestone Geopark",
                    "Category\t\t\tMalaysian\t\t\tNon-Malaysian\nAdult\t\t\t\t\t\tRM 2.00\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 1.00\t\t\t\t\tRM3.00\n(Disabled)\t\tFREE\t\t\t\t\t\t\tFREE\nA permit and guide is required. Approximately RM 80 - rm 150",
                    6.710231304158,
                    100.208265833055,
                    "Gua Wang Burma, located near the Malaysia–Thailand border in Perlis State Park, is a famous limestone cave known for its streams and exotic species of insects and fungi, stunning stalactites and stalagmites formed over millions of years. Gua Wang Burma is divided into 2 caves and Gua Wang Burma 2 offers a thrilling, high-difficulty caving experience with narrow passages and underground streams while Gua Wang Burma 1 offers a dry caving experience.",
                    "Basic equipments will be given.",
                    "You will need to use a proper and fully equiped caving gear.",
                    "-",
                    "Good",
                    "-",
                    "Good",
                    "9:00 AM - 5:00 PM daily",
                    "+604-945 7898 (Tour Agent)",
                    R.drawable.wang_burma,
                    "wang_burma"
            ));

            cachedDestinations.add(new Destination(
                    "Bukit Jernih",
                    "Kangar",
                    "Adventure",
                    "4.3",
                    "Peak Hiking (Summit View)",
                    "Sungai Bukit Jernih (Recreational River)",
                    "Wet Caving Exploration",
                    "Camping Under the Stars",
                    "Free entry.\nRm 40 for a caving experience with a guide, permit, and insurance.",
                    6.54597171000394,
                    100.208265833055,
                    "Sungai Jernih is a popular local attraction at Bukit Jernih, known for its clear river, good picnic area with stunning view and also rock climbing spots which offers both challenging routes and sheltered climbs suitable in any weather. Hiking activity is also available for those who like adventuring through nature.",
                    "Bring appropriate gear for hiking.",
                    "No fishing. No fire or campfire allowed.",
                    "Some local food stalls available",
                    "Good",
                    "-",
                    "Good",
                    "24 hours",
                    "+6014-235 2683",
                    R.drawable.bukit_jernih,
                    "bukit_jernih"
            ));

            cachedDestinations.add(new Destination(
                    "Bukit Kubu",
                    "Kuala Perlis",
                    "Adventure",
                    "4.0",
                    "Panoramic Hilltop Views",
                    "Limestone Cave Exploration",
                    "Historical Fortress Site",
                    "Lush Nature Trails",
                    "Free entry.",
                    6.40644772596465,
                    100.150096353165,
                    "Bukit Kubu in Kuala Perlis is a scenic hilltop viewpoint offering panoramic views of rice fields, limestone hills, Kuala Perlis town, the Straits of Melaka, and even southern Thailand. The area features a unique karst landscape with caves and the tranquil Tasik Puteri Kayangan below.",
                    "Bring appropriate gear for hiking.",
                    "Do not pluck or destroy anything from the forest. (Reserved Forest).",
                    "-",
                    "Satisfied",
                    "-",
                    "Good",
                    "7:00 AM - 6:00 PM daily",
                    "+604-976 5966",
                    R.drawable.bukit_kubu,
                    "bukit_kubu"
            ));

            cachedDestinations.add(new Destination(
                    "Bukit Ayer",
                    "Jalan Anak Chelong, Kangar",
                    "Nature",
                    "4.0",
                    "Natural Swimming Pools",
                    "Cascading Waterfalls",
                    "Lush Jungle Trekking",
                    "Riverside Camping Sites",
                    "Category\t\t\tMalaysian\t\t\tNon-Malaysian\nAdult\t\t\t\t\t\tRM 2.00\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 1.00\t\t\t\t\tRM2.00\nPool access: RM 5 for Adults and RM 3 for Children",
                    6.5454298829145,
                    100.168189610461,
                    "Bukit Ayer Eco Forest Park, located about 12 km from Kangar, is a family-friendly recreational area featuring waterfalls, forest trails, swimming pools, and spacious picnic areas. With complete facilities and adventure activities, it is an ideal destination for relaxation and outdoor fun.",
                    "Swimwear for pool swimming.",
                    "Do not feed monkeys.",
                    "Local food and souvenir shops available",
                    "Good",
                    "Excellent",
                    "Excellent",
                    "9:00 AM - 6:00 PM daily",
                    "+6012-555 6000",
                    R.drawable.bukit_ayer,
                    "bukit_ayer"
            ));

            cachedDestinations.add(new Destination(
                    "Perlis Herbal Forest",
                    "Sungai Batu Pahat, Kangar",
                    "Educational",
                    "4.1",
                    "Medicinal Plant Collections",
                    "Interpretation Trails",
                    "Herbal Oil Foot Soaks",
                    "Night Tours & Refreshments",
                    "Category\t\t\tMalaysian\t\t\tNon-Malaysian\nAdult\t\t\t\t\t\tRM 2.00\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 1.00\t\t\t\t\tRM3.00\nHerbal Oil Food Soak Service:\nMalaysian - RM10\nNon-Malaysian - RM 20",
                    6.53438515369181,
                    100.169540064907,
                    "Rimba Herba Perlis is a 12-hectare ethnobotanical park featuring over 1,000 species of medicinal plants, serving as a living museum within Bukit Bintang Forest Reserve. Visitors can explore herbal trails, learn about traditional remedies, and enjoy wellness activities in a natural setting.",
                    "General light wear.",
                    "Strictly no plucking or destroying herbs",
                    "Herbal products available",
                    "Good",
                    "Good",
                    "Good",
                    "\t8:00 AM - 5:00 PM daily except\n\t\t\t\tWednesday Closed",
                    "+604-976 5966",
                    R.drawable.herbal_forest,
                    "herbal_forest"
            ));

            cachedDestinations.add(new Destination(
                    "Tasik Melati",
                    "Kangar",
                    "Recreation",
                    "4.0",
                    "Elevated Walkways & Bridges",
                    "Oriental Pavilions",
                    "Flower & Lotus Views",
                    "Recreational Track",
                    "Free entry.",
                    6.50750758788677,
                    100.243234323516,
                    "Tasik Melati is a scenic recreational park famous for its shallow lake and beautiful aquatic plants. It is a popular spot for locals to exercise and for tourists to enjoy a peaceful walk over the water via its signature boardwalks.",
                    "General light wear, camera.",
                    "Keep the environment clean",
                    "Local food shops available",
                    "Satisfied",
                    "Satisfied",
                    "Excellent",
                    "24 hours",
                    "+6014-908 6267",
                    R.drawable.tasik_melati_park,
                    "tasik_melati_park"
            ));

            cachedDestinations.add(new Destination(
                    "Taman Bunga Kertas",
                    "Persiaran Tuanku Syed Putra, Kangar",
                    "Nature",
                    "4.1",
                    "Massive Bougainvillea Collection",
                    "Scenic Photography Spots",
                    "Clock Tower & Landmarks",
                    "Evening Recreation",
                    "Free entry.",
                    6.41242262337574,
                    100.193636836333,
                    "The garden is a sea of colors, featuring various species and hybrids of bougainvillea in shades of bright pink, deep purple, orange, white, and yellow. The plants are expertly manicured into different shapes, including topiary balls and cascading arches. You'll find paved walking paths, benches, and a central fountain that adds to the tranquil atmosphere.",
                    "General light wear, camera.",
                    "Strictly prohibited from plucking flowers.",
                    "N/A",
                    "Satisfied",
                    "N/A",
                    "Excellent",
                    "24 hours",
                    "+604-976 4314",
                    R.drawable.bunga_kertas,
                    "bunga_kertas"
            ));

            cachedDestinations.add(new Destination(
                    "Taman Ular dan Reptilia",
                    "Sungai Batu Pahat, Kangar",
                    "Adventure",
                    "4.0",
                    "Venomous & Non-Venomous Snake Galleries",
                    "Crocodile & Monitor Lizard Enclosures",
                    "Petting & Photo Sessions",
                    "Sunflower Garden",
                    "Category\t\t\tMalaysian\nAdult\t\t\t\t\t\tRM 10.00\nChild\t\t\t\t\t\tRM 15.00",
                    6.50880404051611,
                    100.174199784611,
                    "The farm features a long, white-tiled indoor gallery where snakes are kept in glass tanks with clear labeling. Outside, there are large open pits for pythons and king cobras. There is also a sunflower field (seasonal) and a petting zoo area with rabbits, deer, and tortoises, giving it a family-friendly vibe beyond just snakes.",
                    "General light wear, camera.",
                    "No glass tapping.",
                    "Souvenir shops avaiable",
                    "Average",
                    "Good",
                    "Excellent",
                    "9:00 AM - 5:00 PM daily",
                    "+604-976 8511",
                    R.drawable.snake_farm,
                    "snake_farm"
            ));

            cachedDestinations.add(new Destination(
                    "Titian Kanopi FRIM Perlis",
                    "Taman Negeri Perlis, Kaki Bukit",
                    "Adventure",
                    "4.4",
                    "Teak Forest Canopy Walk",
                    "Oldest Teak Plantation:",
                    "Teak Campervan Site",
                    "Nature & Research Education",
                    "Category\t\t\tMalaysian\nAdult\t\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 3.00",
                    6.65164369209642,
                    100.241714834716,
                    "The canopy walkway is approximately 100 meters long and suspended 15–20 meters above the ground. It consists of narrow wooden planks secured by heavy-duty steel cables and netting, connecting several platforms wrapped around massive teak trees. From the top, you see a sea of broad green leaves (which turn golden brown during the dry season, usually Jan–Mar), creating a stunning autumnal look.",
                    "General light walking wear, camera.",
                    "Only 2–3 people are allowed on a single span (the bridge between two trees) at a time, and a maximum of 5 people on a platform",
                    "Souvenir shops avaiable",
                    "Satisfied",
                    "Satisfied",
                    "Satisfied",
                    "\tMonday - Thursday:\t9:00 AM - 12:00 PM\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t2:30 PM - 4:00 PM\n\t\t\t\tFriday:\t\t\t\t\t\t\t\t\t\t\t\t9:00 AM - 11:00 PM\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t3:00 PM - 4:00 PM\n\t\t\t\tSaturday - Sunday:\t\t9:00 AM - 12.00 PM",
                    "+604-938 1505",
                    R.drawable.canopy_walk,
                    "canopy_walk"
            ));

            cachedDestinations.add(new Destination(
                    "Timah Tasoh Lake",
                    "Empangan Timah Tasoh, Kangar",
                    "Nature",
                    "4.8",
                    "Scenic Viewpoints and Sunsets",
                    "That Timah Tasoh Tree",
                    "Bird Watching",
                    "GeoTapak Timah Tasoh",
                    "Free entry.\nTour boat: RM50-70/boat",
                    6.57692709856737,
                    100.209064884300,
                    "This massive man-made reservoir is one of the most iconic landscapes in Perlis. It is famous for its \"mirror-like\" qualities and the dramatic limestone hills that rise directly from the water’s edge, earning it the nickname \"The Guilin of Malaysia.\"",
                    "Life jackets will be provided during lake touring",
                    "Fishing are allowed in some areas only. No swimming.",
                    "Local food stalls available",
                    "Satisfied",
                    "Good",
                    "Good",
                    "8:00 AM - 7:00 PM daily",
                    "+6011-3308 6889",
                    R.drawable.timah_tasoh,
                    "timah_tasoh"
            ));

            cachedDestinations.add(new Destination(
                    "Masjid Al-Hussain",
                    "Persiaran Putra Timur, Kuala Perlis",
                    "Cultural",
                    "4.7",
                    "Architectural Design",
                    "Twin Minarets with Laser Lights",
                    "Stunning Sunset Views",
                    "Floating Mosque",
                    "Free entry",
                    6.39749862114567,
                    100.127589339334,
                    "The iconic Al Hussain Mosque, Kuala Perlis, also known as the \"Floating Mosque,\" is built on concrete stilts over the sea near the Kuala Perlis jetty. It is a stunning landmark that blends modern Islamic architecture with natural tropical elements.",
                    "Modest clothing.",
                    "Dressed Modestly. Silence or low voice during prayers.",
                    "Local food stalls available",
                    "Good",
                    "Good",
                    "Excellent",
                    "9:00 AM - 5:00 PM daily",
                    "+6011-3545 1301",
                    R.drawable.masjid_alhussain,
                    "masjid_alhussain"
            ));

            cachedDestinations.add(new Destination(
                    "Kota Kayang Museum",
                    "Kuala Perlis",
                    "Cultural",
                    "4.5",
                    "Archaeological Finds",
                    "Royal Regalia and History",
                    "Geological Gallery",
                    "Al-Marhum Kayang Tomb",
                    "Free entry",
                    6.41583204152083,
                    100.149136534393,
                    "The Kota Kayang Museum is a beautifully landscaped historical site in Kuala Perlis that offers an immersive look into the state's royal heritage and archaeological past. The museum building itself is a reconstruction of a 19th-century traditional mansion and sits on a 4.84-hectare land rich with history.",
                    "General light wear, camera.",
                    "Remove shoes when entering gallery buildings. Be careful of monkeys.",
                    "Local food shop available nearby",
                    "Excellent",
                    "Good",
                    "Excellent",
                    "9:00 AM - 5:00 PM daily",
                    "+604-977 0027",
                    R.drawable.kota_kayang_museum,
                    "kota_kayang_museum"
            ));

            cachedDestinations.add(new Destination(
                    "Galeri Diraja Arau Perlis",
                    "Arau",
                    "Cultural",
                    "5.0",
                    "Royal Regalia & Collections",
                    "Monarchy History Exhibits",
                    "International Gifts Gallery",
                    "Classic Royal Architecture",
                    "Need official entry permission from Setiausaha Sulit Kanan Kepada DYMM Tuanku Raja Perlis.",
                    6.43160218766833,
                    100.271014195540,
                    "The Galeri DiRaja Arau Perlis is a prestigious historical site located in the royal town of Arau, situated directly next to the Istana Arau (the official residence of the Raja of Perlis). It serves as a repository for the royal paraphernalia, heirlooms, and historical records of the Perlis Sultanate.",
                    "Formal or modest clothing.",
                    "Do not step on the hibiscus mural on the floor at the entrance. No pictures unless permission granted.",
                    "Local food shop available nearby",
                    "Good",
                    "Excellent",
                    "Excellent",
                    "Monday - Friday : 9:00 AM - 5:00 PM\nSaturday - Sunday : Closed",
                    "+604-986 1226",
                    R.drawable.royal_gallery,
                    "royal_gallery"
            ));

            cachedDestinations.add(new Destination(
                    "Kangar Street Art",
                    "Pusat Bandar Kangar, Kangar",
                    "Cultural",
                    "4.0",
                    "3D Wall Murals",
                    "Cultural Heritage Themes",
                    "Colorful Umbrella Canopy",
                    "Night Illumination",
                    "Free access",
                    6.44000641815432,
                    100.195513708826,
                    "The Kangar Street Art 2.0, also known as Lorong Seni, is a vibrant back-alley transformation in the heart of Kangar that showcases the local culture and history of Perlis through large-scale murals.",
                    "General light wear, camera.",
                    "No vandalism. No littering.",
                    "Local cafe available nearby",
                    "Good",
                    "Good",
                    "Excellent",
                    "24 hours",
                    "+604-976 2188",
                    R.drawable.street_art,
                    "street_art"
            ));

            cachedDestinations.add(new Destination(
                    "Dataran Kuala Perlis",
                    "Kuala Perlis",
                    "Landmark",
                    "4.3",
                    "Seafood and Local Street Food",
                    "Waterfront Promenade",
                    "The Kuala Perlis Landmark",
                    "Proximity to the Floating Mosque",
                    "Free entry",
                    6.39460023312980,
                    100.128539799977,
                    "Dataran Kuala Perlis is a bustling waterfront square located at the mouth of the Perlis River, serving as the main social hub for the coastal town of Kuala Perlis. It is a popular spot for both locals and travelers waiting for ferries to Langkawi to enjoy the sea breeze and local flavors.",
                    "General light wear, camera.",
                    "No vandalism. No littering.",
                    "Local food stalls available nearby",
                    "Good",
                    "Good",
                    "Excellent",
                    "24 hours",
                    "+604-985 5500",
                    R.drawable.dataran_putera,
                    "dataran_putera"
            ));

            cachedDestinations.add(new Destination(
                    "Padang Besar Street",
                    "Jalan Baru Sadao, Padang Besar",
                    "Shopping",
                    "4.4",
                    "Duty-free Shopping",
                    "Local & Thai Street Food",
                    "Cultural & Daily Life Murals",
                    "1 Step away from Thailand",
                    "Free entry",
                    6.66156842649425,
                    100.326060530263,
                    "Padang Besar Street is a newly developed shopping and lifestyle attraction in the border town of Padang Besar. It offers a more modern, vibrant, and organized retail experience compared to the traditional markets nearby, serving as a hub for both international visitors and locals. It is also known as a famous duty-free shopping heaven near the Thailand border.",
                    "General light wear.",
                    "No littering",
                    "Local food and souvenir shops available",
                    "Good",
                    "Good",
                    "Good",
                    "\tMonday - Thursday:\t10:00 AM - 6:30 PM\n\t\t\t\tSaturday - Sunday:\t\t10:00 AM - 7.30 PM",
                    "+604-946 2919",
                    R.drawable.padang_besar,
                    "padang_besar"
            ));

            cachedDestinations.add(new Destination(
                    "Floating Market Perlis",
                    "Taman Pengkalan Asam, Kangar",
                    "Shopping",
                    "4.0",
                    "Sampan Shopping",
                    "Duck Paddle Boat",
                    "Mini Petting Zoo",
                    "Titian Gantung",
                    "Free entry.\nPaddle boats: RM 55/boat (~4 adults)",
                    6.43623426835511,
                    100.182876878316,
                    "Floating Market Perlis, located within the JPS Complex in Kangar, is the most established floating market in the state. It is designed to mimic the famous Khlong Hae market in Hat Yai, offering a mix of food, relaxation, and water activities.",
                    "General light wear.",
                    "Life jacket is a must when riding the paddle boats.",
                    "Various floating food stalls available",
                    "Good",
                    "Good",
                    "Excellent",
                    "\tMonday - Friday:\t\t\tClosed\n\t\t\t\tSaturday - Sunday:\t9:00 AM - 7:00 PM",
                    "+6010-770 3977",
                    R.drawable.floating_market,
                    "floating_market"
            ));

            cachedDestinations.add(new Destination(
                    "Kampung wai",
                    "Kuala Perlis",
                    "Nature",
                    "4.6",
                    "Paddy Field Vistas",
                    "Eco-Tourism and Homestays",
                    "Kayaking, Boating",
                    "River Tour",
                    "Free entry.\nKayaking: RM10\nBoat: RM50 (5-6 people)\nParking fee: RM1",
                    6.42826984780473,
                    100.144212273669,
                    "Kampung Wai is a scenic \"healing\" spot where you can kayak or take a boat through a lush 800-meter \"Time Tunnel\" formed by overhanging trees along a calm canal. The area is beautifully framed by golden paddy fields and 500-million-year-old limestone hills, offering a tranquil \"mini-Amazon\" experience perfect for sunset photography.",
                    "General light wear, camera.",
                    "Wear life jacket when kayaking.",
                    "Local food shop available",
                    "Good",
                    "Good",
                    "Poor",
                    "\tMonday - Saturday:\t9:00 AM - 7:00 PM\n\t\t\t\tSunday:\t\t\t\t\t\t\t\t\t\t9:00 AM - 5:00 PM",
                    "+6017-416 6011",
                    R.drawable.kampung_wai,
                    "kampung_wai"
            ));

            cachedDestinations.add(new Destination(
                    "Patung Ketam Besar",
                    "Kuala Perlis",
                    "Landmark",
                    "4.3",
                    "Icon of the \"Color-Rich\" Village",
                    "Symbol of Kuala Perlis Seafood",
                    "Perfect Photo Op",
                    "Explore the Decorated Alleys",
                    "Free access",
                    6.40614870923605,
                    100.125003983077,
                    "The iconic Patung Ketam Besar Seberang Ramai, also known as the Giant Crab Monument, is a vibrant tribute to the heritage of the local fishing community in Kuala Perlis. Situated at the waterfront entrance of the colorful Kampung Seberang Ramai, this massive fiber-and-iron sculpture serves as the primary landmark for visitors exploring the \"Rainbow Village\" and its scenic mangrove-lined coast.",
                    "General light wear, camera.",
                    "No vandalism. No littering.",
                    "Local food stalls available nearby",
                    "Good",
                    "Satisfied",
                    "Good",
                    "24 hours",
                    "+604-985 1876",
                    R.drawable.ketam_besar,
                    "ketam_besar"
            ));

            cachedDestinations.add(new Destination(
                    "Perlis Vineyard",
                    "Kampung Lembah Tuwi, Kangar",
                    "Agriculture",
                    "4.1",
                    "Tropical Grape Varieties",
                    "Fresh Harvest & Seedlings",
                    "Lakeside Scenery",
                    "Educational Tours",
                    "Category\t\t\tMalaysian\t\t\tNon-Malaysian\nAdult\t\t\t\t\t\tRM 2.00\t\t\t\t\tRM 5.00\nChild\t\t\t\t\t\tRM 1.00\t\t\t\t\tRM3.00",
                    6.51835057914975,
                    100.174552945983,
                    "The Perlis Vineyard, also known as the Perlis Grapes Garden (Ladang Anggur Perlis), is a unique agricultural attraction in Kangar that allows visitors to experience a vineyard setting in Malaysia's tropical climate. It is part of the Bukit Ayer agricultural research station and is particularly popular for its scenic rows of grapevines and educational value.",
                    "General light wear.",
                    "Strictly no plucking fruits.",
                    "Fresh fruits available for purcahse(depends on harvest seasons)",
                    "Satisfied",
                    "Average",
                    "Excellent",
                    "9:00 AM - 5:00 PM daily",
                    "+604-973 1861.",
                    R.drawable.vineyard,
                    "vineyard"
            ));

            cachedDestinations.add(new Destination(
                    "Wang Kelian Viewpoint",
                    "Kaki Bukit",
                    "Landmark",
                    "4.6",
                    "Sea of Clouds",
                    "Panoramic Border Views",
                    "Accessible Scenic Spot",
                    "Cool Mountain Air",
                    "Entry Fee:\nMalaysian\t\t\t\t\t\tRM 2.00\nNon-Malaysian\t\tRM 5.00\nBuggy: RM3",
                    6.66597153212893,
                    100.202092085809,
                    "The Wang Kelian View Point is one of Perlis’ most spectacular natural attractions, famous for its \"carpet of clouds\" and panoramic views of the Malaysia-Thailand border. Perched 304 meters above sea level, it offers a dramatic vantage point over the lush landscape, including Timah Tasoh Lake and the distant Bukit Chabang.",
                    "General light wear, sweater, camera.",
                    "No vandalism. No littering.",
                    "Local food and souvenir shops available",
                    "Satisfied",
                    "Good",
                    "Excellent",
                    "\tMonday - Friday:\t\t\t6:30 AM - 6:00 PM\n\t\t\t\tSaturday - Sunday:\t6:30 AM - 6.30 PM",
                    "+604-976 5966",
                    R.drawable.wang_kelian,
                    "wang_kelian"
            ));

            cachedDestinations.add(new Destination(
                    "Kampung Warna Warni",
                    "Kampung Warna Warni",
                    "Cultural",
                    "4.6",
                    "Rainbow Path",
                    "Jambatan Tuanku Syed Putra",
                    "Heritage Murals",
                    "Local Snack Stops",
                    "Free access",
                    6.40547111407648,
                    100.131235213529,
                    "Kampung Warna Warni, also known as Kampung Seberang Ramai, is a vibrant transformation of a traditional fishing village into a living art gallery. It serves as one of the most significant cultural landmarks in Kuala Perlis, where every alleyway and stilt house has been revitalized with bold colors and meaningful murals.",
                    "General light wear, camera.",
                    "No vandalism. No littering.",
                    "Local food and souvenir shops available",
                    "Good",
                    "Good",
                    "Excellent",
                    "9:00 AM - 7:30 PM daily",
                    "+60194449672",
                    R.drawable.warna_warni,
                    "warna_warni"
            ));
        }

        return cachedDestinations;
    }

    public static List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("All", true));
        categories.add(new Category("Nature", false));
        categories.add(new Category("Adventure", false));
        categories.add(new Category("Cultural", false));
        categories.add(new Category("Shopping", false));
        categories.add(new Category("Landmark", false));
        categories.add(new Category("Recreation", false));
        categories.add(new Category("Educational", false));
        categories.add(new Category("Agriculture", false));
        return categories;
    }
}
