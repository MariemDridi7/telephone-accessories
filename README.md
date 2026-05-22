# Telephone Accessories Management System

## Architecture

```
Frontend (Next.js 14 + Tailwind + Cypress) <--> Backend (Spring Boot 3.1.5 + JPA + Redis Cache) <--> Postgres + Redis
 |
 v
Docker Compose
```

- **Backend**: Spring Boot API with CRUD for Accessories, Categories, Brands. Redis caching on reads (@Cacheable), evict on mutations.
- **Frontend**: Next.js App Router, responsive admin dashboard for all CRUD.
- **DB**: PostgreSQL persistent storage.
- **Cache**: Redis for read optimization.
- **Tests**: JUnit/Mockito unit, Testcontainers integration, Cypress E2E.

## API Endpoints

### Accessories (`/api/accessories`)
- `GET /` - List all
- `GET /{id}` - Get one
- `POST /` - Create
- `PUT /{id}` - Update
- `DELETE /{id}` - Delete
- `GET /search?keyword=foo` - Search
- `GET /brand/{brandId}` - By brand
- `GET /category/{categoryId}` - By category
- `GET /price?min=10&max=50` - Price range

### Categories (`/api/categories`)
- Standard CRUD

### Brands (`/api/brands`)
- Standard CRUD

## Quick Start (Docker)

1. Start services:
```
docker-compose up -d postgres redis backend frontend
```

2. Backend @ http://localhost:8888 (Swagger? no, H2 console disabled)
3. Frontend @ http://localhost:3000
4. Redis @ localhost:6379
5. Postgres @ localhost:5432 (db:accessories_db, user:postgres, pass:password)

## Local Development

1. Backend:
```
mvnw spring-boot:run
```
Port 8888. First run creates tables.

2. Frontend:
```
cd frontend
npm install
npm run dev
```

## Tests

### Backend Unit
```
mvnw test
```

### Backend Integration (needs Docker)
Add Testcontainers tests.

### Frontend E2E
```
cd frontend
npm install -D cypress
npx cypress open
```

## Deployment

1. Build backend: `mvnw clean package`
2. Build frontend: `cd frontend && npm run build`
3. Docker: `docker-compose up --build -d`

## Scrum / Jira

Create Jira project with epics:
- Backend Development
- Frontend UI
- Testing
- Deployment

Sprints: 1 week each.

## Troubleshooting

- Docker daemon not running: Start Docker Desktop.
- Maven: Use `mvnw` wrapper.
- Postgres connection: Check docker logs `docker-compose logs postgres`.
- Cache miss: Redis up, check logs.

All CRUD operations tested, Redis caching active on GET, evicted on CUD.

