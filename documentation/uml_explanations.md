# UML Explanations

## Use Case Diagram Explanation
Main actor: **Customer**.
Primary use cases:
- Register account
- Login
- Browse products
- View product details
- Place order
- Track order
- Cancel/reschedule order
- View promotions
- Read guidelines and FAQ
- Contact support

## Class Diagram Explanation
Core classes:
- Activities: UI entry points.
- Fragments: Tab content screens.
- Entities: Room table models.
- DAO: Data access operations.
- Repositories: Bridge between UI and DAO.
- Utilities: SessionManager, Validators, NotificationHelper.

## Activity Diagram Explanation
Order flow:
1. Select product
2. Enter order details
3. Validate inputs
4. Save to Room
5. Trigger local notification
6. Show in My Orders list

## ER Diagram Explanation
ER model represents customers placing print orders against available products while receiving promotions.
Address and promotions are separate entities to keep model normalized and scalable.
