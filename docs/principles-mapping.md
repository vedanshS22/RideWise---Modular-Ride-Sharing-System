# Design Principles Mapping (Where + Why)

This document explicitly maps OOP/SOLID/design principles to concrete project code locations.

## SOLID

### SRP (Single Responsibility Principle)
- `RiderService`: only rider registration and retrieval.
- `DriverService`: only driver registration/availability operations.
- `RideService`: only ride lifecycle orchestration.
- Why: each service has a single reason to change, reducing ripple effects.

### OCP (Open/Closed Principle)
- `RideService` depends on `RideMatchingStrategy` and `FareStrategy`.
- New strategy classes can be added without modifying `RideService`.
- Why: core use-case logic remains closed to modification but open to extension.

### LSP (Liskov Substitution Principle)
- `NearestDriverStrategy` and `LeastActiveDriverStrategy` are interchangeable through `RideMatchingStrategy`.
- `DefaultFareStrategy` and `PeakHourFareStrategy` are interchangeable through `FareStrategy`.
- Why: callers rely on contracts, not implementation-specific behavior.

### ISP (Interface Segregation Principle)
- Focused contracts:
  - `IRiderService`
  - `IDriverService`
  - `IRideService`
  - `RideMatchingStrategy`
  - `FareStrategy`
- Why: consumers depend only on operations they actually need.

### DIP (Dependency Inversion Principle)
- `RideService` constructor depends on `IDriverService`, `RideMatchingStrategy`, `FareStrategy`.
- `Main` uses service interfaces (`IRiderService`, `IDriverService`, `IRideService`) for flow logic.
- Why: high-level policies are independent from low-level implementation details.

## Additional Design Principles

### DRY
- Driver assignment logic is centralized in `RideService.assignDriverToRide(...)`.
- Input parsing helpers in `Main` remove duplicate validation logic.
- Why: one source of truth for repeated behavior.

### KISS
- Simple location model uses `double` for MVP.
- Console menu and focused helper methods keep flow readable and testable.
- Why: minimal accidental complexity while satisfying requirements.

### YAGNI
- No DB/network/framework dependencies in MVP.
- Only requested features are implemented; future ideas are documented separately.
- Why: keeps delivery fast and aligned with current scope.

### Law of Demeter
- Services interact directly with collaborator APIs (no deep chained calls).
- Why: reduces coupling and hidden dependencies.

## OOP Usage

- **Encapsulation**: entity state hidden via private fields and controlled by methods.
- **Abstraction**: service contracts and strategy interfaces hide implementation details.
- **Polymorphism**: runtime strategy selection for matching and pricing.
- **Composition over inheritance**: `RideService` composes strategy implementations.
