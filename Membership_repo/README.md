# FirstClub — Microservices Membership Platform

Four Spring Boot services:

| Service | Port | Responsibility |
|---------|------|----------------|
| **catalog-service** | 8081 | Product/style catalog (base prices, categories) |
| **membership-service** | 8082 | Plans, tiers, subscribe, upgrade/downgrade, cancel |
| **discount-service** | 8083 | Apply membership discounts to a style |
| **pricing-client** | 8080 | Orchestrator: parallel catalog + membership, then discount |

## Architecture

```mermaid
sequenceDiagram
    participant Client as pricing-client
    participant Cat as catalog-service
    participant Mem as membership-service
    participant Disc as discount-service

    Client->>Cat: GET /styles/{id}
    Client->>Mem: GET /pricing-context (parallel)
    Cat-->>Client: style details
    Mem-->>Client: tier + benefits
    Client->>Disc: POST /discounts/apply
    Disc-->>Client: final price
```

## Postman

Import into Postman:

- **Collection:** `postman/FirstClub-Microservices.postman_collection.json`
- **Environment (recommended):** `postman/FirstClub-Local.postman_environment.json`

Full API reference: **`APIS.md`**

Collection variables: `userId`, `styleId`, `planId`, `tierLevel`, `admin_api_key`, and base URLs per service. Secured discount APIs use header `X-Admin-Api-Key`.

## Build

Maven is bundled via the wrapper — no global `mvn` install required:

```bash
./mvnw clean install
```

If you prefer a system install: `brew install maven`, then use `mvn` instead of `./mvnw`.

## Run

**All services (one script):**

```bash
./scripts/run-all.sh    # stops any old instances, rebuilds, then starts
./scripts/stop-all.sh   # stop everything on ports 8080–8083
```

**Or four terminals:**

```bash
./mvnw -pl catalog-service spring-boot:run      # :8081
./mvnw -pl membership-service spring-boot:run   # :8082
./mvnw -pl discount-service spring-boot:run     # :8083
./mvnw -pl pricing-client spring-boot:run       # :8080  (start last)
```

## Demo: member price for a style

```bash
# 1. Set user activity & subscribe (membership-service)
curl -s -X PUT http://localhost:8082/api/v1/users/alice/activity \
  -H 'Content-Type: application/json' \
  -d '{"userId":"alice","totalOrderCount":15,"monthlyOrderValue":6000,"cohorts":[]}'

curl -s -X POST http://localhost:8082/api/v1/memberships/subscribe \
  -H 'Content-Type: application/json' \
  -d '{"userId":"alice","planId":"plan-yearly","tierLevel":"GOLD"}'

# 2. Get price via orchestrator (catalog + membership in parallel → discount)
curl -s http://localhost:8080/api/v1/pricing/styles/style-001/users/alice | jq
```

## Key APIs

**Catalog** (`8081`)
- `GET /api/v1/catalog` — all styles
- `GET /api/v1/styles/{styleId}` — style details

**Membership** (`8082`)
- `GET /api/v1/memberships/catalog` — plans & tiers
- `POST /api/v1/memberships/subscribe`
- `GET /api/v1/memberships/users/{userId}/pricing-context` — used by orchestrator

**Discount** (`8083`)
- `POST /api/v1/discounts/apply`
- `PUT/GET/DELETE /api/v1/secured/membership-discounts/{tierLevel}` (admin API key required)

**Pricing client** (`8080`)
- `GET /api/v1/pricing/styles/{styleId}/users/{userId}`
