# PrintXpress Database Design

## ER Diagram Explanation
- **UserEntity (1) -> (M) OrderEntity**: One user can place many orders.
- **ProductEntity (1) -> (M) OrderEntity**: One product can appear in many orders.
- **UserEntity (1) -> (M) AddressEntity**: One user can store multiple addresses.
- **PromotionEntity** stands independently for marketing content.

## Normalized Relational Schemas
1. **users**(id PK, fullName, email UNIQUE, phone, password)
2. **products**(id PK, name, category, description, startingPrice, sizeOptions, materialOptions, imageName)
3. **orders**(id PK, userId FK->users.id, productId FK->products.id, productName, quantity, size, material, artworkPath, customInstructions, deliveryType, deliveryAddress, preferredDate, status, createdAt)
4. **addresses**(id PK, userId FK->users.id, addressLine, city, postalCode)
5. **promotions**(id PK, title, description, validUntil)

## Notes
- `sizeOptions` and `materialOptions` are stored as comma-separated strings for simplicity.
- Schema is assignment-friendly and easy to query for first-year/second-year students.
