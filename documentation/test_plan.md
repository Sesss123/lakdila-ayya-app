# PrintXpress Test Plan

| Test ID | Feature | Test Data | Steps | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|---|
| TC-01 | Register | Empty fields | Open Register, tap submit | Validation error shown | Pending execution | Not Run |
| TC-02 | Register | Invalid email | Enter invalid email format | "Invalid email" shown | Pending execution | Not Run |
| TC-03 | Register | Invalid phone | Enter 07123 | Invalid phone shown | Pending execution | Not Run |
| TC-04 | Register | Weak password | Enter abc | Weak password shown | Pending execution | Not Run |
| TC-05 | Register | Password mismatch | Different passwords | Password mismatch shown | Pending execution | Not Run |
| TC-06 | Register | Valid data | Valid all fields | Account created | Pending execution | Not Run |
| TC-07 | Login | Wrong password | Valid email + wrong pass | Invalid credentials shown | Pending execution | Not Run |
| TC-08 | Login | Valid credentials | Valid login | Navigate to MainActivity | Pending execution | Not Run |
| TC-09 | Product List | Preloaded data | Open categories | 7 products displayed | Pending execution | Not Run |
| TC-10 | Place Order | Quantity = 0 | Fill form with zero qty | Qty validation shown | Pending execution | Not Run |
| TC-11 | Place Order | No artwork + no instruction | Fill without both | Validation shown | Pending execution | Not Run |
| TC-12 | Place Order | Delivery without address | Select delivery, empty address | Address validation shown | Pending execution | Not Run |
| TC-13 | Place Order | Valid order | Fill required fields | Order saved + notification | Pending execution | Not Run |
| TC-14 | Cancel Order | Pending status | Open pending order, tap cancel | Status changes to Cancelled | Pending execution | Not Run |
| TC-15 | Offers Notification | Tap promo button | Offers > notification button | Local promo notification shown | Pending execution | Not Run |
| TC-16 | Logout | Logged-in user | Tap logout | Session cleared, go to login | Pending execution | Not Run |
