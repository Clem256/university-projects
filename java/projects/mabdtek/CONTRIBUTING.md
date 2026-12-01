# Contributing to MaBDTek

## Naming Conventions
- **Classes**: PascalCase (e.g., `ComicsController`)
- **Methods/Variables**: camelCase (e.g., `getById`, `seriesTitle`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_RETRY`)
- **Packages**: lowercase (e.g., `com.mabdtek.service`)

## Coding Rules
- **Language**: Java 21
- **Framework**: Spring Boot 3
- **Tests**: JUnit 5, Mockito. Coverage > 60%.
- **Documentation**: Javadoc for public methods, OpenAPI annotations for Controllers.
- **Formatting**: Standard Java conventions (indentation 4 spaces).

## Commit Messages
Format: `[type] description`
Types:
- `[feature]`: New feature
- `[fix]`: Bug fix
- `[refactor]`: Code restructuring without behavior change
- `[docs]`: Documentation updates
- `[chore]`: Build, dependencies, etc.

Example: `[feature] Add ComicsService and update Controller`

## CI/CD
- All merge requests must pass the CI pipeline (Build, Test).
