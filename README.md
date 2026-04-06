# RideWise - Modular Ride Sharing System

RideWise is an industry-style Java console application that demonstrates OOP, SOLID, Strategy Pattern, and clean layered design for a ride-sharing MVP.

## Learning Goals Covered

- OOP entity modeling (`Rider`, `Driver`, `Ride`, `FareReceipt`)
- SOLID principles with practical service and strategy separation
- Strategy Pattern for matching and fare calculation
- Low-level design focused on maintainability and extension

## Tech Stack

- Java 17
- Gradle

## Project Structure

```text
src/main/java/com/ridewise/
  app/
    Main.java
  model/
    Rider.java
    Driver.java
    Ride.java
    FareReceipt.java
    RideStatus.java
    VehicleType.java
  service/
    RiderService.java
    DriverService.java
    RideService.java
  strategy/
    matching/
      RideMatchingStrategy.java
      NearestDriverStrategy.java
      LeastActiveDriverStrategy.java
    fare/
      FareStrategy.java
      DefaultFareStrategy.java
      PeakHourFareStrategy.java
docs/
  uml.md
```

## Functional Features

- Register riders
- Register drivers
- Show available drivers
- Request ride
- Match ride to driver using strategy
- Calculate fare using strategy
- Track status (`REQUESTED`, `ASSIGNED`, `COMPLETED`, `CANCELLED`)
- Complete ride and generate `FareReceipt`

## SOLID + Design Principles Mapping

- **SRP**: `RiderService`, `DriverService`, `RideService` each have one focused responsibility.
- **OCP**: Add a new matching/fare strategy without changing `RideService`.
- **LSP**: Any implementation of `RideMatchingStrategy` / `FareStrategy` can be swapped safely.
- **ISP**: Small interfaces (`RideMatchingStrategy`, `FareStrategy`) keep contracts focused.
- **DIP**: `RideService` depends on strategy interfaces, injected via constructor.
- **DRY**: Driver assignment logic centralized in one method in `RideService`.
- **KISS**: Simple numeric location model and focused input helper methods.
- **YAGNI**: MVP scope only, without premature complexity.
- **Law of Demeter**: Services talk directly to collaborators through explicit APIs.

## Strategy Pattern

### Ride Matching

- `NearestDriverStrategy`
- `LeastActiveDriverStrategy`

### Fare Calculation

- `DefaultFareStrategy`
- `PeakHourFareStrategy` (decorates base fare strategy with surge window)

## Build and Run

From project root:

```bash
gradle clean build
gradle run
```

If Gradle is not on your PATH, install Gradle and rerun the above commands.

You can also run with compiled classes directly:

```bash
gradle clean classes
java -cp build/classes/java/main com.ridewise.app.Main
```

## UML Diagram

See `docs/uml.md` for class diagram and architecture notes.
See `docs/principles-mapping.md` for explicit "where and why" usage of OOP/SOLID/design principles.

## Industry-Level Improvements Added

- Service contracts introduced: `IRiderService`, `IDriverService`, `IRideService`
- `RideService` now depends on `IDriverService` + strategy interfaces (strong DIP)
- Principle-focused JavaDoc/comments added on critical abstraction points
- Dedicated engineering document with file-level principle mapping

## Future Extensions

- Add multi-city geospatial model
- Add rider/driver ratings
- Add persistence layer (DB)
- Add REST API wrapper on top of service layer
