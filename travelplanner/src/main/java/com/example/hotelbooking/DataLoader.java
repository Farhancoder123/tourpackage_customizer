package com.example.hotelbooking;

import com.example.hotelbooking.model.*;
import com.example.hotelbooking.model.Hotel.HotelType;
import com.example.hotelbooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

        private final DestinationRepository destinationRepository;
        private final HotelRepository hotelRepository;
        private final ActivityRepository activityRepository;
        private final CouponRepository couponRepository;

        @Autowired
        public DataLoader(DestinationRepository destinationRepository,
                        HotelRepository hotelRepository,
                        ActivityRepository activityRepository,
                        CouponRepository couponRepository) {
                this.destinationRepository = destinationRepository;
                this.hotelRepository = hotelRepository;
                this.activityRepository = activityRepository;
                this.couponRepository = couponRepository;
        }

        @Override
        public void run(String... args) {
                if (destinationRepository.count() > 0)
                        return;

                // ======================= DESTINATIONS =======================
                // transportInfo format:
                // "flight:CODE|Name,CODE|Name,CODE|Name;bus:Stop,Stop,Stop;cab:Point,Point,Point"
                Destination goa = save(Destination.builder()
                                .name("Goa").state("Goa")
                                .baseCostPerDay(800.0)
                                .description("India's premier beach destination — golden sands, vibrant nightlife, and Portuguese heritage.")
                                .imageUrl("https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?w=800")
                                .bestSeason("November to February")
                                .popularFor("Beaches, Nightlife, Water Sports, Heritage")
                                .peakMonths("12,1,2")
                                .offMonths("6,7,8")
                                .transportInfo("flight:GOI|Goa Intl (Dabolim),BOM|Mumbai Chhatrapati Shivaji,HYD|Hyderabad Rajiv Gandhi;bus:Panaji Central Bus Stand,Margao Kadamba Bus Stand,Mapusa Bus Stand;cab:Panaji City Center,Goa Dabolim Airport,Calangute Beach")
                                .build());

                Destination manali = save(Destination.builder()
                                .name("Manali").state("Himachal Pradesh")
                                .baseCostPerDay(700.0)
                                .description("A high-altitude Himalayan resort town known for adventure and breathtaking landscapes.")
                                .imageUrl("https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800")
                                .bestSeason("October to June")
                                .popularFor("Snow, Trekking, Adventure Sports, Rivers")
                                .peakMonths("12,1,2,5,6")
                                .offMonths("7,8,9")
                                .transportInfo("flight:KUU|Bhuntar Airport (Kullu),IXD|Allahabad,ATQ|Amritsar Intl;bus:Manali HRTC Bus Stand,Volvo Bus Stand Mall Road,Bhuntar Bus Stand;cab:Manali City Center,Bhuntar Airport,Solang Valley")
                                .build());

                Destination jaipur = save(Destination.builder()
                                .name("Jaipur").state("Rajasthan")
                                .baseCostPerDay(600.0)
                                .description("The Pink City — a royal blend of palaces, forts, and vibrant bazaars.")
                                .imageUrl("https://images.unsplash.com/photo-1477587458883-47145ed94245?w=800")
                                .bestSeason("October to March")
                                .popularFor("Palaces, Forts, Heritage, Cuisine")
                                .peakMonths("10,11,12,1,2")
                                .offMonths("5,6,7")
                                .transportInfo("flight:JAI|Jaipur Intl Airport,DEL|Delhi Indira Gandhi Intl,AMD|Ahmedabad Sardar Vallabhbhai;bus:Sindhi Camp Bus Stand,Narayan Singh Bus Stand,Shyam Nagar Bus Stand;cab:Jaipur City Palace,Amber Fort,Jaipur Airport")
                                .build());

                Destination kerala = save(Destination.builder()
                                .name("Kerala").state("Kerala")
                                .baseCostPerDay(750.0)
                                .description("God's Own Country — serene backwaters, lush greenery, and Ayurvedic retreats.")
                                .imageUrl("https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?w=800")
                                .bestSeason("September to March")
                                .popularFor("Backwaters, Ayurveda, Wildlife, Beaches")
                                .peakMonths("12,1,2")
                                .offMonths("6,7,8")
                                .transportInfo("flight:COK|Kochi Intl Airport,TRV|Thiruvananthapuram Intl,IXZ|Port Blair (Andaman);bus:Ernakulam KSRTC Bus Stand,Kozhikode Bus Stand,Thiruvananthapuram Bus Stand;cab:Kochi Marine Drive,Alleppey Backwaters Jetty,Fort Kochi")
                                .build());

                Destination ladakh = save(Destination.builder()
                                .name("Ladakh").state("Ladakh (UT)")
                                .baseCostPerDay(900.0)
                                .description("A high-altitude desert with surreal landscapes, monasteries, and starry skies.")
                                .imageUrl("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800")
                                .bestSeason("June to September")
                                .popularFor("Road Trips, Monasteries, Trekking, Photography")
                                .peakMonths("7,8,9")
                                .offMonths("11,12,1,2")
                                .transportInfo("flight:IXL|Leh Kushok Bakula Airport,SXR|Srinagar Sheikh ul-Alam,ATQ|Amritsar Intl;bus:Leh Main Bus Stand (JKSRTC),Manali–Leh Highway Stop,Srinagar–Leh NH Bus Point;cab:Leh City Center,Leh Airport,Pangong Lake Base")
                                .build());

                Destination shimla = save(Destination.builder()
                                .name("Shimla").state("Himachal Pradesh")
                                .baseCostPerDay(650.0)
                                .description("Colonial charm meets misty hills — the former summer capital of British India.")
                                .imageUrl("https://images.unsplash.com/photo-1598077584552-30a6d18f9d06?w=800")
                                .bestSeason("March to June")
                                .popularFor("Hill Station, Heritage, Snow, Apple Orchards")
                                .peakMonths("3,4,5,6,12,1")
                                .offMonths("7,8")
                                .transportInfo("flight:SLV|Shimla Airport,ATQ|Amritsar Intl,IXD|Allahabad;bus:Shimla ISBT Tutikandi,Lakkar Bazaar Bus Stand,Dharampur Bus Stand;cab:Shimla Mall Road,Shimla Railway Station,Kufri")
                                .build());

                Destination mysore = save(Destination.builder()
                                .name("Mysore").state("Karnataka")
                                .baseCostPerDay(500.0)
                                .description("The City of Palaces — famous for the grand Mysore Palace and Dasara celebrations.")
                                .imageUrl("https://images.unsplash.com/photo-1580674285054-bed31e145f59?w=800")
                                .bestSeason("October to February")
                                .popularFor("Palaces, Silk, Zoo, Chamundi Hills")
                                .peakMonths("10,11,12,1")
                                .offMonths("4,5,6")
                                .transportInfo("flight:MYQ|Mysore Airport,BLR|Bengaluru Kempegowda Intl,MAA|Chennai Intl;bus:Mysore Central Bus Stand (KSRTC),Mysore City Bus Stand,Ashokapuram Bus Stand;cab:Mysore Palace,Mysore Airport,Chamundi Hills")
                                .build());

                Destination andaman = save(Destination.builder()
                                .name("Andaman Islands").state("Andaman & Nicobar (UT)")
                                .baseCostPerDay(1000.0)
                                .description("Crystal clear waters, pristine beaches, and vibrant coral reefs in the Bay of Bengal.")
                                .imageUrl("https://images.unsplash.com/photo-1585409677983-0f6c41ca9c3b?w=800")
                                .bestSeason("October to May")
                                .popularFor("Snorkeling, Scuba Diving, Beaches, Rainforests")
                                .peakMonths("12,1,2,3")
                                .offMonths("6,7,8,9")
                                .transportInfo("flight:IXZ|Port Blair Veer Savarkar Intl,MAA|Chennai Intl,CCU|Kolkata Netaji Subhash Chandra;bus:Port Blair Haddo Wharf Bus Stand,Phoenix Bay Bus Stand,Aberdeen Bus Stand;cab:Port Blair City Center,Corbyn's Cove Beach,Veer Savarkar Airport")
                                .build());

                Destination coorg = save(Destination.builder()
                                .name("Coorg").state("Karnataka")
                                .baseCostPerDay(600.0)
                                .description("Scotland of India — misty hills, coffee plantations, and serene waterfalls.")
                                .imageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=800")
                                .bestSeason("October to March")
                                .popularFor("Coffee, Trekking, Waterfalls, Wildlife")
                                .peakMonths("12,1,2,3")
                                .offMonths("6,7,8")
                                .transportInfo("flight:MYQ|Mysore Airport,BLR|Bengaluru Kempegowda Intl,MAA|Chennai Intl;bus:Madikeri Bus Stand (KSRTC),Kushalnagar Bus Stand,Virajpet Bus Stand;cab:Madikeri Town,Coorg Coffee Estate,Abbey Falls")
                                .build());

                Destination varanasi = save(Destination.builder()
                                .name("Varanasi").state("Uttar Pradesh")
                                .baseCostPerDay(450.0)
                                .description("One of the world's oldest cities — a spiritual journey along the sacred Ganges.")
                                .imageUrl("https://images.unsplash.com/photo-1561361058-c24cecf40e1d?w=800")
                                .bestSeason("October to March")
                                .popularFor("Ghats, Spiritual Rituals, Temples, Cuisine")
                                .peakMonths("10,11,12,1,2")
                                .offMonths("5,6,7")
                                .transportInfo("flight:VNS|Varanasi Lal Bahadur Shastri Intl,LKO|Lucknow Chaudhary Charan Singh,DEL|Delhi Indira Gandhi Intl;bus:Varanasi Cantt Bus Stand,Godowlia Bus Stand,Sarnath Bus Stand;cab:Dashashwamedh Ghat,Varanasi Railway Station,Sarnath")
                                .build());

                // ======================= HOTELS =======================
                // GOA
                saveHotel("Beach Breeze Inn", HotelType.BUDGET, 1200.0, 3.8, goa, "WiFi, AC",
                                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400");
                saveHotel("Goa Sands Hotel", HotelType.BUDGET, 1500.0, 4.0, goa, "WiFi, AC, Pool",
                                "https://images.unsplash.com/photo-1582719508461-905c673771fd?w=400");
                saveHotel("Palm Grove Resort", HotelType.STANDARD, 3500.0, 4.3, goa, "Pool, Spa, Restaurant, WiFi",
                                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=400");
                saveHotel("Sunset Cove Resort", HotelType.STANDARD, 4000.0, 4.5, goa, "Beachfront, Pool, Bar, WiFi",
                                "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=400");
                saveHotel("The Leela Goa", HotelType.LUXURY, 12000.0, 4.8, goa,
                                "Private Beach, Infinity Pool, Spa, Fine Dining",
                                "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=400");
                saveHotel("Grand Hyatt Goa", HotelType.LUXURY, 10500.0, 4.7, goa,
                                "Water Park, 6 Restaurants, Casino, Spa",
                                "https://images.unsplash.com/photo-1551882547-ff40c63fe2a9?w=400");

                // MANALI
                saveHotel("Snow Flake Guest House", HotelType.BUDGET, 800.0, 3.7, manali, "WiFi, Heater",
                                "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=400");
                saveHotel("The Apple Hotel", HotelType.BUDGET, 1100.0, 3.9, manali, "WiFi, Heater, Mountain View",
                                "https://images.unsplash.com/photo-1455587734955-081b22074882?w=400");
                saveHotel("Manali Inn", HotelType.STANDARD, 2800.0, 4.2, manali, "Restaurant, WiFi, Heater, River View",
                                "https://images.unsplash.com/photo-1561501900-3701fa6a0864?w=400");
                saveHotel("Span Resort", HotelType.STANDARD, 3200.0, 4.4, manali, "River Facing, Spa, Restaurant",
                                "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=400");
                saveHotel("Solang Valley Resort", HotelType.LUXURY, 8000.0, 4.7, manali,
                                "Ski Access, Indoor Pool, Spa, Fine Dining",
                                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=400");
                saveHotel("Dharamkot Hilltop Retreat", HotelType.LUXURY, 9500.0, 4.8, manali,
                                "Helipad, Panoramic Views, Gourmet Kitchen",
                                "https://images.unsplash.com/photo-1615460549969-36fa19521a4f?w=400");

                // JAIPUR
                saveHotel("Pink City Lodge", HotelType.BUDGET, 900.0, 3.8, jaipur, "WiFi, AC",
                                "https://images.unsplash.com/photo-1586611292717-f828b167408c?w=400");
                saveHotel("Haveli Stay", HotelType.BUDGET, 1200.0, 4.0, jaipur, "Traditional Decor, WiFi, Rooftop",
                                "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?w=400");
                saveHotel("Jaipur Marriott", HotelType.STANDARD, 4000.0, 4.4, jaipur, "Pool, Spa, Restaurant, Gym",
                                "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400");
                saveHotel("ITC Rajputana", HotelType.STANDARD, 4500.0, 4.5, jaipur,
                                "Heritage Wing, Spa, Multiple Restaurants",
                                "https://images.unsplash.com/photo-1467987506553-8f3916508521?w=400");
                saveHotel("Rambagh Palace", HotelType.LUXURY, 18000.0, 4.9, jaipur,
                                "Royal Heritage, Polo Club, Multi-Cuisine, Spa",
                                "https://images.unsplash.com/photo-1509927083803-4bd519298ac7?w=400");
                saveHotel("Jai Mahal Palace", HotelType.LUXURY, 15000.0, 4.8, jaipur,
                                "Palace Hotel, Mughal Gardens, Pool, Fine Dining",
                                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=400");

                // KERALA
                saveHotel("Backwater Homestay", HotelType.BUDGET, 1000.0, 3.9, kerala, "Home Cooked Meals, WiFi",
                                "https://images.unsplash.com/photo-1586611292717-f828b167408c?w=400");
                saveHotel("Lake View Lodge", HotelType.BUDGET, 1300.0, 4.0, kerala, "Backwater View, WiFi, Fan",
                                "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?w=400");
                saveHotel("Spice Garden Resort", HotelType.STANDARD, 3000.0, 4.3, kerala,
                                "Ayurvedic Spa, Garden, Restaurant",
                                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400");
                saveHotel("Kumarakom Lake Resort", HotelType.STANDARD, 4200.0, 4.6, kerala,
                                "Lakefront, Pool, Ayurveda, Shikara Rides",
                                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=400");
                saveHotel("Taj Bekal Resort", HotelType.LUXURY, 14000.0, 4.8, kerala,
                                "Infinity Pool, Beach, Ayurveda Retreat",
                                "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=400");
                saveHotel("Evolve Back Coorg", HotelType.LUXURY, 16000.0, 4.9, kerala,
                                "Private Pool Villas, Gourmet, Spa",
                                "https://images.unsplash.com/photo-1551882547-ff40c63fe2a9?w=400");

                // LADAKH
                saveHotel("Stok Homestay", HotelType.BUDGET, 700.0, 3.7, ladakh,
                                "Traditional Ladakhi Home, Meals Included",
                                "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=400");
                saveHotel("Leh Garden Hotel", HotelType.BUDGET, 900.0, 3.9, ladakh, "WiFi, Rooftop",
                                "https://images.unsplash.com/photo-1455587734955-081b22074882?w=400");
                saveHotel("Hotel Grand Dragon Ladakh", HotelType.STANDARD, 3500.0, 4.4, ladakh,
                                "Mountain View, Restaurant, WiFi",
                                "https://images.unsplash.com/photo-1561501900-3701fa6a0864?w=400");
                saveHotel("The Chamba Camp Thiksey", HotelType.STANDARD, 5000.0, 4.6, ladakh,
                                "Luxury Camping, Monastery View, Adventure Desk",
                                "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=400");
                saveHotel("The Indus Valley", HotelType.LUXURY, 9000.0, 4.7, ladakh,
                                "River View, Spa, Butler Service, Jeep Safaris",
                                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=400");
                saveHotel("Chamba Camp Diskit", HotelType.LUXURY, 11000.0, 4.8, ladakh,
                                "Desert Glamping, Nubra Valley, Private Dining",
                                "https://images.unsplash.com/photo-1615460549969-36fa19521a4f?w=400");

                // SHIMLA
                saveHotel("Ridge View Inn", HotelType.BUDGET, 800.0, 3.6, shimla, "WiFi, Mountain View",
                                "https://images.unsplash.com/photo-1586611292717-f828b167408c?w=400");
                saveHotel("Himachal Guesthouse", HotelType.BUDGET, 1000.0, 3.8, shimla, "WiFi, Heater, Parking",
                                "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?w=400");
                saveHotel("Wildflower Hall", HotelType.STANDARD, 5500.0, 4.5, shimla, "Cedar Forest, Heated Pool, Spa",
                                "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400");
                saveHotel("Woodville Palace", HotelType.STANDARD, 4000.0, 4.3, shimla,
                                "Heritage Building, Antiques, Garden",
                                "https://images.unsplash.com/photo-1467987506553-8f3916508521?w=400");
                saveHotel("Oberoi Cecil", HotelType.LUXURY, 13000.0, 4.8, shimla,
                                "Colonial Heritage, Spa, Fine Dining, Pool",
                                "https://images.unsplash.com/photo-1509927083803-4bd519298ac7?w=400");
                saveHotel("Radisson Jass Shimla", HotelType.LUXURY, 10000.0, 4.6, shimla,
                                "City View, Pool, Multiple Restaurants",
                                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=400");

                // MYSORE
                saveHotel("City Heart Hostel", HotelType.BUDGET, 600.0, 3.5, mysore, "WiFi, Common Kitchen",
                                "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?w=400");
                saveHotel("Palace View Lodge", HotelType.BUDGET, 900.0, 3.8, mysore, "WiFi, AC, Palace View",
                                "https://images.unsplash.com/photo-1586611292717-f828b167408c?w=400");
                saveHotel("Fortune JP Palace", HotelType.STANDARD, 3200.0, 4.3, mysore,
                                "Pool, Spa, Restaurant, Conference",
                                "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400");
                saveHotel("Hotel Lalitha Mahal", HotelType.STANDARD, 3800.0, 4.4, mysore,
                                "Heritage Palazzo, Pool, Fine Dining",
                                "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?w=400");
                saveHotel("The Windflower Prakruthi", HotelType.LUXURY, 7500.0, 4.7, mysore,
                                "Resort, Pool, Spa, Nature Trails",
                                "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?w=400");
                saveHotel("Radisson Blu Mysore", HotelType.LUXURY, 8500.0, 4.8, mysore,
                                "Rooftop Pool, Sky Bar, Multiple Outlets",
                                "https://images.unsplash.com/photo-1551882547-ff40c63fe2a9?w=400");

                // ANDAMAN
                saveHotel("Sea Shell Beach Inn", HotelType.BUDGET, 1200.0, 3.7, andaman, "WiFi, AC, Near Beach",
                                "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=400");
                saveHotel("Barefoot Scuba Lodge", HotelType.BUDGET, 1500.0, 4.0, andaman, "WiFi, Diving Desk, Sea View",
                                "https://images.unsplash.com/photo-1455587734955-081b22074882?w=400");
                saveHotel("Sinclairs Bayview", HotelType.STANDARD, 4500.0, 4.3, andaman,
                                "Beachfront, Pool, Restaurant, Water Sports",
                                "https://images.unsplash.com/photo-1561501900-3701fa6a0864?w=400");
                saveHotel("Munjoh Ocean Resort", HotelType.STANDARD, 5500.0, 4.6, andaman,
                                "Private Beach, Snorkeling, Restaurant",
                                "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=400");
                saveHotel("Taj Exotica Andaman", HotelType.LUXURY, 20000.0, 4.9, andaman,
                                "Private Beach Villa, Lagoon View, Butler, Spa",
                                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=400");
                saveHotel("Barefoot at Havelock", HotelType.LUXURY, 15000.0, 4.8, andaman,
                                "Eco Luxury, Private Pool Cottages, The Beach",
                                "https://images.unsplash.com/photo-1615460549969-36fa19521a4f?w=400");

                // COORG
                saveHotel("Coffee Country Hostel", HotelType.BUDGET, 700.0, 3.6, coorg, "WiFi, Coffee Plantation View",
                                "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?w=400");
                saveHotel("Misty Valley Homestay", HotelType.BUDGET, 900.0, 4.0, coorg,
                                "WiFi, Homemade Food, Farm Stay",
                                "https://images.unsplash.com/photo-1586611292717-f828b167408c?w=400");
                saveHotel("Vivanta Madikeri", HotelType.STANDARD, 4000.0, 4.4, coorg, "Hilltop, Pool, Spa, Trek Desk",
                                "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400");
                saveHotel("Alath-Cad Estate Bungalow", HotelType.STANDARD, 3500.0, 4.3, coorg,
                                "Coffee Estate, Pool, Fireplace",
                                "https://images.unsplash.com/photo-1467987506553-8f3916508521?w=400");
                saveHotel("Orange County Coorg", HotelType.LUXURY, 12000.0, 4.8, coorg,
                                "Private Pool Cottages, Spa, Coffee Estate Tours",
                                "https://images.unsplash.com/photo-1509927083803-4bd519298ac7?w=400");
                saveHotel("Evolve Back Kabini", HotelType.LUXURY, 14000.0, 4.9, coorg,
                                "Wildlife Resort, Private Pool, Jungle Safari",
                                "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=400");

                // VARANASI
                saveHotel("Ganga View Hostel", HotelType.BUDGET, 500.0, 3.5, varanasi, "WiFi, Ghat View",
                                "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=400");
                saveHotel("Scindia Ghat Guesthouse", HotelType.BUDGET, 700.0, 3.8, varanasi,
                                "WiFi, River View, Traditional Meals",
                                "https://images.unsplash.com/photo-1455587734955-081b22074882?w=400");
                saveHotel("Radisson Hotel Varanasi", HotelType.STANDARD, 3500.0, 4.4, varanasi,
                                "Pool, Spa, Restaurant, City View",
                                "https://images.unsplash.com/photo-1561501900-3701fa6a0864?w=400");
                saveHotel("BrijRama Palace", HotelType.STANDARD, 5000.0, 4.6, varanasi,
                                "Heritage Haveli, Ganga Aarti View, Fine Dining",
                                "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=400");
                saveHotel("Taj Nadesar Palace", HotelType.LUXURY, 16000.0, 4.9, varanasi,
                                "Private Estate, Royal Tents, Personalised Rituals",
                                "https://images.unsplash.com/photo-1564501049412-61c2a3083791?w=400");
                saveHotel("Bhadaini Muse", HotelType.LUXURY, 12000.0, 4.8, varanasi,
                                "Art Hotel, Gourmet, Ganga View, Guided Walks",
                                "https://images.unsplash.com/photo-1615460549969-36fa19521a4f?w=400");

                // ======================= ACTIVITIES =======================
                // GOA
                saveActivity("Scuba Diving at Grande Island",
                                "Explore vibrant coral reefs with professional instructors.",
                                2500.0, 4.9, "Adventure", goa);
                saveActivity("Baga Beach Water Sports", "Jet skiing, parasailing, and banana boat rides.", 1500.0, 4.6,
                                "Adventure", goa);
                saveActivity("Old Goa Heritage Walk", "Explore UNESCO-listed churches and Portuguese history.", 500.0,
                                4.4,
                                "Cultural", goa);
                saveActivity("Dudhsagar Falls Day Trip", "Journey to India's second-highest waterfall.", 1200.0, 4.8,
                                "Sightseeing", goa);
                saveActivity("Goa Nightlife Pub Crawl", "Experience Goa's legendary beach party scene.", 800.0, 4.3,
                                "Entertainment", goa);
                saveActivity("Spice Plantation Tour", "Visit a traditional spice farm with lunch included.", 700.0, 4.5,
                                "Nature", goa);

                // MANALI
                saveActivity("Rohtang Pass Snow Excursion", "Snow activities at the Himalayan snow point.", 1500.0, 4.8,
                                "Adventure", manali);
                saveActivity("Solang Valley Skiing", "Learn to ski with certified instructors on the slopes.", 2000.0,
                                4.7,
                                "Adventure", manali);
                saveActivity("Hadimba Temple Visit", "Wooden temple in the middle of a cedar forest.", 100.0, 4.5,
                                "Cultural",
                                manali);
                saveActivity("Beas River Rafting", "Grade 3-4 white water rafting in the Beas.", 800.0, 4.6,
                                "Adventure",
                                manali);
                saveActivity("Old Manali Village Walk", "Explore the hippie cafes and local culture.", 200.0, 4.2,
                                "Cultural",
                                manali);
                saveActivity("Paragliding at Dobhi", "Tandem paragliding over the Kullu Valley.", 2500.0, 4.9,
                                "Adventure",
                                manali);

                // JAIPUR
                saveActivity("Amber Fort Elephant Ride", "Traditional experience at the iconic hilltop fort.", 800.0,
                                4.5,
                                "Cultural", jaipur);
                saveActivity("City Palace & Hawa Mahal Tour", "Explore royal heritage with a guided walking tour.",
                                600.0, 4.7,
                                "Cultural", jaipur);
                saveActivity("Hot Air Balloon Safari", "Sunrise balloon ride over Jaipur's palaces and forts.", 8000.0,
                                4.9,
                                "Adventure", jaipur);
                saveActivity("Jantar Mantar Astronomy Tour", "UNESCO World Heritage astronomical observatory.", 300.0,
                                4.4,
                                "Sightseeing", jaipur);
                saveActivity("Jaipur Bazaar Shopping Tour", "Explore the colorful textile and gem markets.", 200.0, 4.3,
                                "Shopping", jaipur);
                saveActivity("Rajasthani Cooking Class", "Learn authentic Rajasthani dishes with a local family.",
                                1200.0, 4.6,
                                "Cultural", jaipur);

                // KERALA
                saveActivity("Alleppey Houseboat Stay", "Overnight cruise through the serene backwaters.", 5000.0, 4.9,
                                "Nature", kerala);
                saveActivity("Munnar Tea Estate Walk", "Tour the rolling tea gardens at sunrise.", 500.0, 4.7, "Nature",
                                kerala);
                saveActivity("Periyar Wildlife Safari", "Boat safari to spot elephants, bison, and deer.", 800.0, 4.6,
                                "Adventure", kerala);
                saveActivity("Ayurvedic Massage Therapy", "Traditional Panchakarma session at an Ayurveda center.",
                                1500.0, 4.8,
                                "Wellness", kerala);
                saveActivity("Kathakali Performance", "Classical dance-drama evening show.", 600.0, 4.5, "Cultural",
                                kerala);
                saveActivity("Varkala Cliff Beach Visit", "Stunning red laterite cliffs overlooking the sea.", 200.0,
                                4.4,
                                "Sightseeing", kerala);

                // LADAKH
                saveActivity("Pangong Lake Day Trip", "Visit the surreal blue lake at 4,350m altitude.", 2000.0, 4.9,
                                "Sightseeing", ladakh);
                saveActivity("Khardungla Pass Biker Tour", "Visit the world's highest motorable mountain pass.", 1500.0,
                                4.8,
                                "Adventure", ladakh);
                saveActivity("Monastery Circuit Tour", "Explore Thiksey, Hemis, and Diskit Monasteries.", 1200.0, 4.7,
                                "Cultural", ladakh);
                saveActivity("River Rafting on Zanskar", "Thrilling rapids through dramatic gorges.", 2500.0, 4.8,
                                "Adventure",
                                ladakh);
                saveActivity("Stargazing at Nubra Valley", "Guided night-sky observation in pristine darkness.", 800.0,
                                4.9,
                                "Nature", ladakh);
                saveActivity("Camel Safari in Nubra Desert", "Bactrian camel ride in the high-altitude desert.", 1000.0,
                                4.6,
                                "Adventure", ladakh);

                // SHIMLA
                saveActivity("Mall Road Heritage Walk", "Stroll along colonial-era shops and viewpoints.", 100.0, 4.3,
                                "Sightseeing", shimla);
                saveActivity("Kufri Skiing & Snow Activities", "Snow sports at Shimla's premier ski resort.", 1200.0,
                                4.6,
                                "Adventure", shimla);
                saveActivity("Jakhu Temple Monkey Visit", "Trek to hilltop temple with panoramic views.", 300.0, 4.4,
                                "Cultural", shimla);
                saveActivity("Shimla Toy Train Ride", "UNESCO-listed narrow-gauge heritage rail journey.", 500.0, 4.7,
                                "Sightseeing", shimla);
                saveActivity("Indian Institute of Advanced Study Tour", "Visit the stunning Viceregal Lodge.", 200.0,
                                4.2,
                                "Cultural", shimla);
                saveActivity("Green Valley Nature Walk", "Guided trek through deodar forests to waterfalls.", 400.0,
                                4.5,
                                "Nature", shimla);

                // MYSORE
                saveActivity("Mysore Palace Sound & Light Show", "Evening spectacle at the illuminated palace.", 400.0,
                                4.8,
                                "Cultural", mysore);
                saveActivity("Chamundi Hills Temple Visit", "Climb 1,000 steps to the Chamundeshwari Shrine.", 200.0,
                                4.5,
                                "Cultural", mysore);
                saveActivity("Brindavan Gardens at Night", "Musical fountain show in the spectacular gardens.", 300.0,
                                4.6,
                                "Sightseeing", mysore);
                saveActivity("Nagarhole Wildlife Safari", "Tiger Reserve jeep safari — spot leopards & elephants.",
                                1500.0, 4.7,
                                "Adventure", mysore);
                saveActivity("Mysore Silk Weaving Factory Tour", "Watch artisans create world-famous Mysore silk.",
                                200.0, 4.3,
                                "Cultural", mysore);
                saveActivity("Yoga & Wellness Retreat", "Morning yoga overlooking the palace grounds.", 800.0, 4.6,
                                "Wellness",
                                mysore);

                // ANDAMAN
                saveActivity("Radhanagar Beach Sunset", "World's best beach — sunset swimming and relaxing.", 200.0,
                                4.9,
                                "Nature", andaman);
                saveActivity("Scuba Diving at Neil Island", "Dive into vibrant coral gardens teeming with life.",
                                3500.0, 4.9,
                                "Adventure", andaman);
                saveActivity("Cellular Jail Historic Tour", "Powerful visit to the infamous colonial prison.", 300.0,
                                4.7,
                                "Cultural", andaman);
                saveActivity("Glass Bottom Boat Coral Viewing", "Spot corals and marine life without getting wet.",
                                800.0, 4.5,
                                "Nature", andaman);
                saveActivity("Sea Walking at North Bay Island", "Walk on the ocean floor with a dive helmet.", 2500.0,
                                4.8,
                                "Adventure", andaman);
                saveActivity("Kayaking in Mangroves", "Guided kayak tour through exotic mangrove forests.", 1200.0, 4.6,
                                "Adventure", andaman);

                // COORG
                saveActivity("Abbey Falls Trek", "Guided trek to one of Coorg's most scenic waterfalls.", 400.0, 4.7,
                                "Nature",
                                coorg);
                saveActivity("Coffee Plantation Walk & Tasting", "Walk through coffee and spice plantations.", 600.0,
                                4.8,
                                "Nature", coorg);
                saveActivity("Tadiandamol Peak Trek", "Summit Coorg's highest peak with guide.", 1000.0, 4.7,
                                "Adventure",
                                coorg);
                saveActivity("Namdroling Monastery Visit", "Visit the spectacular Golden Temple of the Nyingma.", 100.0,
                                4.6,
                                "Cultural", coorg);
                saveActivity("Iruppu Falls Day Trip", "Visit the scenic falls near Brahmagiri Wildlife Sanctuary.",
                                500.0, 4.5,
                                "Sightseeing", coorg);
                saveActivity("River Cauvery Fishing Experience", "Catch mahseer fish in the Cauvery with a guide.",
                                800.0, 4.4,
                                "Nature", coorg);

                // VARANASI
                saveActivity("Ganga Aarti Ceremony",
                                "Witness the spectacular river prayer ritual at Dashashwamedh Ghat.",
                                200.0, 4.9, "Cultural", varanasi);
                saveActivity("Sunrise Boat Ride on Ganges", "Row boat at dawn along the ancient ghats.", 500.0, 4.8,
                                "Sightseeing", varanasi);
                saveActivity("Sarnath Buddhist Pilgrimage", "Visit the site of Buddha's first sermon.", 400.0, 4.7,
                                "Cultural",
                                varanasi);
                saveActivity("Varanasi Street Food Walk", "Taste kachori, lassi, and chaat on the winding lanes.",
                                300.0, 4.6,
                                "Cultural", varanasi);
                saveActivity("Silk Weaving Benaras Tour", "Visit master weavers creating Banarasi silk saris.", 300.0,
                                4.5,
                                "Cultural", varanasi);
                saveActivity("Meditation & Yoga on Ganges Banks", "Guided sunrise yoga session by the holy river.",
                                600.0, 4.7,
                                "Wellness", varanasi);

                // ======================= COUPONS =======================
                couponRepository.saveAll(List.of(
                                Coupon.builder().code("SAVE10").discountPercent(10.0).active(true)
                                                .description("10% off on any package")
                                                .build(),
                                Coupon.builder().code("SUMMER20").discountPercent(20.0).active(true)
                                                .description("20% Summer Special Discount").build(),
                                Coupon.builder().code("FIRSTTRIP").discountPercent(15.0).active(true)
                                                .description("15% off for first-time users").build(),
                                Coupon.builder().code("LUXURY25").discountPercent(25.0).active(true)
                                                .description("25% off on Luxury packages").build(),
                                Coupon.builder().code("BUDGET5").discountPercent(5.0).active(true)
                                                .description("5% extra off on Budget packages").build()));

                System.out.println(
                                "=== DataLoader: Successfully seeded 10 destinations, 60 hotels, 60 activities, 5 coupons ===");
        }

        private Destination save(Destination d) {
                return destinationRepository.save(d);
        }

        private void saveHotel(String name, HotelType type, double price, double rating,
                        Destination dest, String amenities, String imageUrl) {
                hotelRepository.save(Hotel.builder()
                                .name(name).type(type).pricePerNight(price).rating(rating)
                                .destination(dest).amenities(amenities).imageUrl(imageUrl)
                                .build());
        }

        private void saveActivity(String name, String description, double cost, double rating,
                        String category, Destination dest) {
                activityRepository.save(Activity.builder()
                                .name(name).description(description).cost(cost).rating(rating)
                                .category(category).destination(dest)
                                .build());
        }
}
