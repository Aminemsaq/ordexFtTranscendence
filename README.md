**This is just AI draft, changing...**

# ordex - ft_transcendence 🍽️

A tablet-based, no-login restaurant ordering platform.
**Stack:** React (Vite + TypeScript) · Spring Boot · PostgreSQL · Docker · Python RAG service

---

## 1. Team & Ownership

| Feature           | Owner (login) | Description                                                         |
|-------------------|---------------|---------------------------------------------------------------------|
| `menu`            | `@zakariahb`  | Client browsing, cart, order submission/status, AI chat             |
| `stock`           | `@Aminemsaq`  | Stock/inventory management                                          |
| `cashier`         | `@HamzaDazIA` | Table validation, payment/invoice, feedback, contact-staff requests |
| `chef`            | `@MrAmine999` | Order queue by status, meal detail view                             |
| `accounts`, `rag` | `@eyubx`      | Login, staff accounts, roles/permissions, onboarding, Python RAG service (separate repo/service)              |

---

## 2. Branching Model

`main` is **locked** — no direct pushes, no direct merges without review.

```
main                (protected, always deployable)
 ├── zakariahb          (menu feature)
 ├── Aminemsaq          (stock feature)
 ├── HamzaDazIA          (cashier feature)
 ├── MrAmine999          (chef feature)
 └── eyubx          (rag, accounts feature)
```

### Rules
1. Create your branch from `main`, named **exactly your school/GitHub login** (e.g. `login`).
2. Work **only inside your feature's folder/package** (see structure below). Touching another feature's package requires a heads-up in the team channel.
3. Rebase on `main` regularly to avoid painful conflicts:
   ```bash
   git fetch origin
   git rebase origin/main
   ```
4. Open a **Pull Request** into `main` when your slice is working end-to-end (build passes, feature demoable).
5. PRs require **at least 1 review** from another team member before merge.
6. Squash-merge preferred, to keep `main` history clean.
7. No `git push --force` on `main`, ever.

```bash
git checkout main
git pull
git checkout -b <your-login>
# ... work, commit ...
git push -u origin <your-login>
# open PR: <your-login> -> main
```

---

## 3. Backend Structure (Spring Boot)

**Package-per-feature**, with simple, familiar layer names inside each one. Package root: `com.ordex.backend`.

```
src/main/java/com/ordex/backend/
├── menu/
│   ├── entity/          # Menu, MenuItem, Product (JPA @Entity classes)
│   ├── repository/      # MenuRepository, ProductRepository (JPA interfaces)
│   ├── service/          # MenuService (business logic)
│   └── api/              # MenuController, request/response DTOs
│
├── stock/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   └── api/
│
├── cashier/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   └── api/
│
├── chef/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   └── api/
│
├── accounts/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   └── api/
│
└── common/                # shared config, security, exceptions, base classes
    ├── config/
    ├── security/
    └── exception/
```

**Rules of thumb:**
- Full class example: `com.ordex.backend.menu.entity.Menu`, `com.ordex.backend.menu.repository.MenuRepository`, `com.ordex.backend.menu.service.MenuService`, `com.ordex.backend.menu.api.MenuController`.
- A class only imports from its own feature package or from `common`. Never import another feature's `entity`/`repository` directly — go through its `api` (controller) layer, or a shared class in `common` if two features genuinely need the same data (e.g. `Table`).
- Keep it simple: `api` = controllers + DTOs, `service` = business logic, `repository` = JPA interfaces (`extends JpaRepository<...>`), `entity` = `@Entity` classes. No extra sub-layers needed.
- Shared entities used by more than one feature (e.g. `Table`) live in `common/entity` — discuss ownership before adding here.

---

## 4. Frontend Structure (React + Vite + TypeScript)

Mirrors the backend: **feature folders**, not type folders (no global `components/`, `hooks/`, etc. holding everything).

```
src/
├── features/
│   ├── menu/
│   │   ├── components/     # ProductList, ProductDetails, Cart, ChatWidget...
│   │   ├── hooks/          # useCart, useOrderStatus...
│   │   ├── api/            # menu.api.ts (calls to /api/menu/**)
│   │   ├── state/          # cart store, order state
│   │   └── routes.tsx      # feature's own <Route> definitions
│   │
│   ├── cashier/
│   │   ├── components/
│   │   ├── hooks/
│   │   ├── api/
│   │   ├── state/
│   │   └── routes.tsx
│   │
│   ├── chef/
│   │   ├── components/
│   │   ├── hooks/
│   │   ├── api/
│   │   ├── state/
│   │   └── routes.tsx
│   │
│   ├── stock/
│   │   └── ...same shape
│   │
│   └── accounts/
│       └── ...same shape
│
├── shared/
│   ├── components/         # Button, Modal, Layout, TabletShell...
│   ├── hooks/               # useWebSocket, useApi...
│   ├── api/                 # axios instance, base config
│   └── types/                # shared TS types/interfaces
│
├── router/
│   └── index.tsx            # imports each feature's routes.tsx and composes them
│
└── main.tsx
```

**Rules of thumb:**
- Each feature exports its own `routes.tsx`; the root router just composes them — no one edits a giant shared routes file.
- Cross-feature UI reuse goes through `shared/components`, not by importing another feature's internal component directly.
- API calls for a feature live in that feature's `api/` folder and hit its matching backend package (`features/menu/api` ↔ `com.ordex.backend.menu.api`).

---

## 5. Database

Single PostgreSQL instance, **schema-per-feature** where practical:

- `menu` schema → `Menus`, `Menu_Items`, `Products`
- `stock` schema → `Product_Items`
- `cashier` schema → `Orders`, `Order_Lines`, payments/invoices
- `accounts` schema → `Users`, roles, permissions
- `common`/`public` → `Tables`, shared reference data

Coordinate any shared table changes (`Tables`, `Orders` if cross-owned) with the affected feature owners before migrating.

---

## 6. Local Development

```bash
# Backend
./mvnw spring-boot:run

# Frontend
cd frontend
npm install
npm run dev

# Full stack via Docker
docker compose up --build
```

---

## 7. Definition of Done (per feature branch)

- [ ] Builds and runs via `docker compose up`
- [ ] No code added outside your feature package/folder without team agreement
- [ ] Basic tests for services/controllers in your package
- [ ] PR opened against `main` with a short description + screenshot/gif if UI
- [ ] Reviewed and approved by at least one teammate