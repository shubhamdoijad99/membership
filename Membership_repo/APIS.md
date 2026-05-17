# FirstClub — API Reference

Base URLs (local):

| Service | Port | Base URL |
|---------|------|----------|
| pricing-client | 8080 | `http://localhost:8080` |
| catalog-service | 8081 | `http://localhost:8081` |
| membership-service | 8082 | `http://localhost:8082` |
| discount-service | 8083 | `http://localhost:8083` |

**Postman:** import `postman/FirstClub-Microservices.postman_collection.json` and `postman/FirstClub-Local.postman_environment.json`.

**Secured discount APIs** require header: `X-Admin-Api-Key: dev-admin-key` (see `discount-service` `application.properties`).

---

## Catalog Service (`8081`)

### GET `/api/v1/catalog`

Returns all active product styles.

**Sample response (truncated):**
```json
[
  {
    "id": "style-001",
    "name": "Organic Basmati Rice 5kg",
    "category": "groceries",
    "basePrice": 899,
    "currency": "INR",
    "active": true
  }
]
```

### GET `/api/v1/styles/{styleId}`

| styleId | Name | Category | basePrice |
|---------|------|----------|-----------|
| style-001 | Organic Basmati Rice 5kg | groceries | 899 |
| style-002 | Wireless Noise-Cancelling Headphones | electronics | 4999 |
| style-003 | Cold-Pressed Olive Oil 1L | groceries | 1299 |
| style-004 | Smart Fitness Band | electronics | 2499 |

---

## Membership Service (`8082`)

### GET `/api/v1/memberships/catalog`

Plans: `plan-monthly`, `plan-quarterly`, `plan-yearly`.  
Tiers: `SILVER`, `GOLD`, `PLATINUM` (each with benefits).

### POST `/api/v1/memberships/subscribe`

```json
{
  "userId": "alice",
  "planId": "plan-yearly",
  "tierLevel": "GOLD"
}
```

### GET `/api/v1/memberships/users/{userId}/status`

### GET `/api/v1/memberships/users/{userId}/pricing-context`

Used by pricing-client for tier + benefits.

### PUT `/api/v1/memberships/users/{userId}/upgrade`

```json
{ "tierLevel": "PLATINUM" }
```

### PUT `/api/v1/memberships/users/{userId}/downgrade`

```json
{ "tierLevel": "SILVER" }
```

### POST `/api/v1/memberships/users/{userId}/cancel`

### POST `/api/v1/memberships/users/{userId}/recalculate-tier`

### PUT `/api/v1/users/{userId}/activity`

```json
{
  "userId": "alice",
  "totalOrderCount": 15,
  "monthlyOrderValue": 6000,
  "cohorts": []
}
```

### GET `/api/v1/users/{userId}/activity`

---

## Discount Service (`8083`)

### POST `/api/v1/discounts/apply`

Applies membership benefits to a price. Public (no API key).

**Sample — Gold member, groceries (10% off):**
```json
{
  "userId": "alice",
  "styleId": "style-001",
  "styleName": "Organic Basmati Rice 5kg",
  "category": "groceries",
  "basePrice": 899,
  "currency": "INR",
  "hasActiveMembership": true,
  "tierLevel": "GOLD",
  "tierDisplayName": "Gold",
  "benefits": [
    {
      "type": "EXTRA_DISCOUNT_PERCENT",
      "description": "10% extra on selected categories",
      "config": { "percent": "10" }
    }
  ]
}
```

**Sample — no membership:**
```json
{
  "userId": "bob",
  "styleId": "style-001",
  "styleName": "Organic Basmati Rice 5kg",
  "category": "groceries",
  "basePrice": 899,
  "currency": "INR",
  "hasActiveMembership": false,
  "tierLevel": null,
  "tierDisplayName": null,
  "benefits": []
}
```

### Secured — membership discount config

All require `X-Admin-Api-Key: dev-admin-key`.

On startup, demo configs are loaded for `SILVER`, `GOLD`, `PLATINUM` (see `DemoDiscountConfigLoader`).

| Method | Path | Description |
|--------|------|-------------|
| PUT | `/api/v1/secured/membership-discounts/{tierLevel}` | Create/replace tier discount rules |
| GET | `/api/v1/secured/membership-discounts/{tierLevel}` | Get config for one tier |
| GET | `/api/v1/secured/membership-discounts` | List all tier configs |
| DELETE | `/api/v1/secured/membership-discounts/{tierLevel}` | Remove tier config |

**PUT sample — configure Silver:**
```json
{
  "discounts": [
    {
      "type": "EXTRA_DISCOUNT_PERCENT",
      "description": "5% extra on groceries",
      "config": {
        "percent": "5",
        "categories": "groceries"
      }
    }
  ]
}
```

**Seeded demo configs:**

| Tier | Rules |
|------|--------|
| SILVER | 5% on `groceries` |
| GOLD | 10% on all categories |
| PLATINUM | 15% on `groceries`, 5% on `electronics` |

---

## Pricing Client (`8080`)

### GET `/api/v1/pricing/styles/{styleId}/users/{userId}`

Orchestrates: catalog + membership (parallel) → discount apply.

Example: `GET /api/v1/pricing/styles/style-001/users/alice`

Requires all four services running and user subscribed for member pricing.

---

## Suggested test order (Postman folder “Demo Flow”)

1. Update user activity (`alice`)
2. Subscribe (`plan-yearly`, `GOLD`)
3. List secured membership discounts (optional)
4. Apply discount directly OR get orchestrated price
5. Try other styles: `style-002` (electronics), `style-003` (groceries)
