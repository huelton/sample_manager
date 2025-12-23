# Sample Manager - Eclipse RCP

Desktop application developed with Eclipse Rich Client Platform (RCP) for managing sample records.

## Requirements

- Java 11 or higher
- Maven 3.6 or higher
- Eclipse IDE 2021-12 or higher (for development)

## Project Structure

```
RCP/
├── src/
│   └── com/sample/rcp/
│       ├── actions/          # Menu and toolbar actions
│       ├── dialogs/          # Add/edit dialogs
│       ├── model/            # Data model (Sample)
│       ├── perspective/      # Perspective configuration
│       ├── service/          # In-memory persistence service
│       └── views/            # Main view with table
├── src/test/java/            # Unit tests (separate package)
│   └── com/sample/rcp/
│       ├── model/
│       │   └── SampleTest.java
│       └── service/
│           └── SampleServiceTest.java
├── META-INF/
│   └── MANIFEST.MF          # OSGi manifest
├── plugin.xml                # Plugin configuration
├── build.properties          # Build properties
└── pom.xml                   # Maven configuration
```

## Features

- **View**: Table displaying all sample records
- **Add**: Create new records through dialog
- **Edit**: Modify existing records
- **Delete**: Remove records with confirmation
- **Persistence**: Data maintained in memory during execution

## Building

### Using Maven Tycho

```bash
mvn clean install
```

The build will generate the plugin in the `target/` directory.

### Using Eclipse IDE

1. Import the project as "Existing Projects into Workspace"
2. Right-click on the project → Run As → Eclipse Application

## Running

### Option 1: Eclipse IDE (Recommended for Development)

**Prerequisites:**
- Eclipse IDE for RCP and RAP Developers (2021-12 or later)
- Java 11 or higher installed

**Steps:**

1. **Import the project:**
   - Open Eclipse IDE
   - Go to `File` → `Import...`
   - Select `General` → `Existing Projects into Workspace`
   - Click `Next`
   - Browse to the project directory (`RCP`)
   - Select the project and click `Finish`

2. **Verify project setup:**
   - Right-click on the project → `Properties`
   - Check `Project Facets` - should show Java 11 and Plugin Development
   - If errors appear, right-click project → `Configure` → `Convert to Plug-in Projects...`

3. **Run the application:**
   - Right-click on the project in Package Explorer
   - Select `Run As` → `Eclipse Application`
   - A new Eclipse instance will launch with your application

**Note:** The first run may take a few moments as Eclipse sets up the runtime environment.

### Option 2: Export as Standalone Product

**Steps:**

1. **Create a Product Configuration:**
   - Right-click on the project
   - Select `New` → `Other...`
   - Choose `Plug-in Development` → `Product Configuration`
   - Name it `sample-manager.product`
   - Select `Create a configuration file with basic settings`
   - Click `Finish`

2. **Configure the Product:**
   - Open the `.product` file
   - Go to `Overview` tab
   - Set `Product Name`: `Sample Manager`
   - Set `Product ID`: `com.sample.rcp.product`
   - Go to `Dependencies` tab
   - Click `Add Required Plug-ins`
   - Go to `Launching` tab
   - Set `Program Arguments`: `-os ${target.os} -ws ${target.ws} -arch ${target.arch} -nl ${target.nl}`
   - Set `VM Arguments`: `-Xms128m -Xmx512m`

3. **Export the Product:**
   - Right-click on the `.product` file
   - Select `Export...`
   - Choose `Eclipse Product export wizard`
   - Select the product configuration
   - Choose export destination
   - Click `Finish`

4. **Run the exported application:**
   - Navigate to the export directory
   - Run the executable (e.g., `SampleManager.exe` on Windows)

### Option 3: Using Maven Tycho (Advanced)

If you have Maven Tycho properly configured:

```bash
mvn clean install
mvn tycho:eclipse-run
```

Or build and run manually:

```bash
mvn clean install
# Then use the generated plugin in target/ directory
```

## Data Structure

Each sample record contains:
- **ID**: Unique identifier (automatically generated)
- **Name**: Sample name (required)
- **Date**: Date in yyyy-MM-dd format (required)
- **Description**: Text description (optional)

## Technical Notes

- The application uses SWT/JFace for the graphical interface
- Data is stored in memory (does not persist after closing)
- The application follows the singleton pattern for the data service
- Basic validation is performed in input dialogs

## Testing

The project includes unit tests using JUnit 5. Tests cover the core business logic and data models.

### Running Tests

#### Using Maven

```bash
mvn test
```

This will run all unit tests and display the results in the console.

#### Using Eclipse IDE

1. Right-click on the project
2. Select `Run As` → `JUnit Test`
3. Or right-click on a specific test class → `Run As` → `JUnit Test`

### Test Coverage

The following components are covered by unit tests:

- **Sample Model** (`SampleTest.java`):
  - Constructor tests (default and parameterized)
  - Getter and setter methods
  - `equals()` and `hashCode()` implementations
  - Null value handling

- **SampleService** (`SampleServiceTest.java`):
  - Singleton pattern verification
  - CRUD operations (Create, Read, Update, Delete)
  - Null safety checks
  - Edge cases (non-existent records, null parameters)

### Test Structure

Tests are located in a separate source directory following Maven conventions:

```
RCP/
├── src/
│   └── com/sample/rcp/        # Main source code
│       ├── model/
│       │   └── Sample.java
│       └── service/
│           └── SampleService.java
└── src/test/java/              # Test source code
    └── com/sample/rcp/
        ├── model/
        │   └── SampleTest.java
        └── service/
            └── SampleServiceTest.java
```

### Writing New Tests

When adding new functionality:

1. Create a test class following the naming convention: `*Test.java`
2. Use JUnit 5 annotations (`@Test`, `@BeforeEach`, etc.)
3. Follow the Arrange-Act-Assert pattern
4. Test both positive and negative cases
5. Include edge cases and null safety checks

Example test structure:

```java
@Test
void testMethodName() {
    // Arrange
    Sample sample = new Sample("Test", LocalDate.now(), "Description");
    
    // Act
    service.addSample(sample);
    
    // Assert
    assertTrue(service.getSampleById(sample.getId()).isPresent());
}
```

## Development

To develop new features:

1. Add new actions in `com.sample.rcp.actions`
2. Register actions in `plugin.xml`
3. Implement new views if needed
4. Update the service for new data operations
5. Write unit tests for new functionality

## Project History

- **CHANGELOG.md** - Complete history of all changes and development activities
- **COMMIT_GUIDE.md** - Step-by-step guide for committing changes to version control

These documents provide detailed information about:
- All commits and their purposes
- File changes for each feature
- Commit message conventions
- Best practices for version control


