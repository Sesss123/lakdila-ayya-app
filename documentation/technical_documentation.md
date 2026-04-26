# PrintXpress Technical Documentation

## Architecture
- Pattern: Simple layered architecture (UI -> Repository -> Room DAO).
- UI uses Activities + Fragments + RecyclerView adapters.

## Activities and Fragments
- Authentication: SplashActivity, LoginActivity, RegisterActivity, ProfileActivity.
- Main navigation: MainActivity with BottomNavigationView.
- Fragments: Home, Categories, Orders, Offers, Profile, ProductList, MyOrders.
- Utility activities: GuidelinesActivity, FAQActivity, SupportActivity.

## Room Database Design
- Entities: UserEntity, ProductEntity, OrderEntity, AddressEntity, PromotionEntity.
- DAO interfaces for CRUD operations.
- AppDatabase singleton created using Room.databaseBuilder.

## Validation Logic
- Register screen validates empty input, email format, Sri Lankan phone, password strength, password match.
- Place order validates quantity, size, material, artwork/instructions, address (for delivery), preferred date.

## Notification Logic
- Notification channel created at app launch in Application class.
- Order submission triggers local notification.
- Offers screen includes sample promotion notification button.

## Limitations
- Artwork upload uses Android file picker (GetContent) for selecting image files.
- Rescheduling in order details is basic placeholder action.
- No remote API integration.
