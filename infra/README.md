# Infrastructure

## PostgreSQL with Docker

### Quick Start

```bash
cd infra
docker-compose up -d
```

### Configuration

Environment variables can be modified in the `.env` file:
- `POSTGRES_DB`: Database name (default: yacrm)
- `POSTGRES_USER`: PostgreSQL user (default: yacrm_user)
- `POSTGRES_PASSWORD`: Password (default: yacrm_password)
- `POSTGRES_PORT`: Access port (default: 5432)

### Useful Commands

```bash
# Start the database
docker-compose up -d

# Stop the database
docker-compose down

# View logs
docker-compose logs -f postgres

# Access PostgreSQL console
docker exec -it yacrm-postgres psql -U yacrm_user -d yacrm

# Delete all data
docker-compose down -v
```

### Initialization Scripts

You can add SQL scripts to `infra/init-scripts/` that will be executed automatically on first database startup.

### Application Connection

```
Host: localhost
Port: 5432
Database: yacrm
User: yacrm_user
Password: yacrm_password
```

JDBC connection URL:
```
jdbc:postgresql://localhost:5432/yacrm
```
