# Task C - UI Design Notes (Screens and Components)

## Color and Theme
- Primary: Deep Blue (`#0D47A1`)
- Accent: Orange (`#FF9800`)
- Background: Light Grey (`#F5F5F5`)
- Text: Dark Navy (`#102A43`)

## Screen Design Summary
1. **Splash**: Logo-centered startup screen.
2. **Login/Register**: Form-first screens with basic validation feedback.
3. **Home**: Welcome text, search bar, promo banner, popular products list, quick action buttons.
4. **Categories/Product List**: RecyclerView list of available print products.
5. **Product Details**: Product specs, pricing, and order CTA.
6. **Place Order**: Structured order form (quantity, size/material, artwork upload, instructions, pickup/delivery, date).
7. **Orders/My Orders**: Order cards and order details screen.
8. **Order Details**: Status timeline using Material chips + cancel/reschedule controls.
9. **Offers**: Promotion cards and test notification button.
10. **Profile/Support/FAQ/Guidelines**: Utility screens for account and customer help.

## Component Usage
- Material buttons and chips.
- RecyclerView for product/order/offer lists.
- CardView-style cards for list rows.
- BottomNavigationView for top-level navigation.
- Rounded background drawables for cards/buttons.

## Beginner-Friendly UI Decisions
- Minimal nested layouts.
- Clear labels and short forms.
- Straightforward navigation with five bottom tabs.
- Readable typography and high contrast colors.
