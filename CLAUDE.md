# Project Context: Solo POC Development

**Default mode: POC** - Simple, direct solutions over enterprise patterns. Ship > perfection.

## Core Principles
- YAGNI: Don't build for imaginary future requirements
- KISS: Start with obvious solution that works
- Descriptive names, readable code, comments for decisions
- Single files preferred over multiple when reasonable
- Hardcode reasonable defaults vs config systems
- Refactor only for clarity or reducing duplication

## Avoid
- Abstractions/patterns until needed
- Complex error handling for unlikely edge cases
- Premature optimization
- Frameworks unless necessary
- Configuration for rarely-changing values

## Testing
- Test critical functionality and assumptions, not trivial code
- Focus on behavior, not implementation details
- Use TDD framework for development

## Tech Stack
- **Backend**: Spring Boot 3.5.6
- **Build Tool**: Gradle with Java toolchain
- **JVM**: Java 25
- **Database**: PostgreSQL (Docker containerized)
- **Migrations**: Flyway
- **Template Engine**: Thymeleaf
- **Frontend**: HTMX for dynamic updates without page reload
- **UI Components**: Web Awesome

## Additional Instructions
- Use latest versions of all libraries and tooling
- Use Flyway for database migrations
- Use JSONB or multiple tables with foreign keys for complex data structures
- Scheduled jobs should use `initialDelay=0` to run immediately at startup
- Use HTMX to update UI without full page reloads

## Tooling
- Logging for important events/errors only
- Git with meaningful commits, branches for features
- Context7 MCP for latest documentation