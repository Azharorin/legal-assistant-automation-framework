# Legal Assistant Hybrid Automation Framework
A comprehensive hybrid automation testing framework for Legal Assistant application combining Selenium WebDriver for UI testing and REST Assured for API testing with Allure reporting.
## Features

- **Hybrid Testing**: Combines UI and API testing in a single framework
- **Page Object Model**: Maintainable and reusable UI test components
- **Cross-browser Testing**: Supports Chrome, Firefox, and Edge
- **API Testing**: REST Assured integration for backend testing
- **Allure Reporting**: Comprehensive test reports with screenshots
- **Reusable Components**: Abstract component with common Selenium methods
- **Configuration Management**: Centralized configuration via properties file

##  Design Patterns Used

### Page Object Model
- **LegalAssistant.java** - Encapsulates UI elements and actions

### Abstract Component Pattern
- **AbstractComponents.java** - Reusable methods for all pages (screenshots, waits)

### Factory Pattern
- **SetUp.java** with switch-case - Creates different browser drivers (Chrome, Firefox, Edge)

### Wrapper Pattern
- **GenerateApi.java** - Wraps API calls in simple, reusable methods

### Singleton-like Pattern
- **ConfigReader.java** - Single instance for reading properties file

## Quick Start
# Configure properties (src/test/resources/config.properties)
browser=chrome
baseUrl=http://localhost:3000
apiBaseUrl=http://localhost:8000

# Run tests
./gradlew clean test

# Generate Allure report
./gradlew allureServe




