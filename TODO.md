# TODO.md - Telephone Accessories Project Completion Plan

## Progress Tracking
- [ ] Step 1: Create TODO.md (Current)
- [x] Step 2: Update application.properties for Postgres + Redis
- [x] Step 3: Update docker-compose.yml and backend Dockerfile for proper Postgres/Redis integration
- [x] Step 4: Fix frontend/app/page.tsx modal with category/brand selects
- [x] Step 6: Implement unit tests (controllers/services with Mockito) for all entities
- [ ] Step 7: Add integration tests with Testcontainers (Postgres/Redis)
- [ ] Step 8: Add E2E Cypress tests
- [ ] Step 9: Update README.md with full documentation
- [ ] Step 10: Test full stack (docker-compose up), verify CRUD/cache
- [x] Completed

**Next Action**: docker-compose up -d postgres redis backend frontend && mvn spring-boot:run -Dspring-boot.run.profiles=dev (if separate).
