# RideWise UML (Class Diagram)

```mermaid
classDiagram
    class Rider {
        -String id
        -String name
        -double location
    }

    class Driver {
        -String id
        -String name
        -double currentLocation
        -boolean available
        -VehicleType vehicleType
        -int assignedRideCount
    }

    class Ride {
        -String id
        -Rider rider
        -Driver driver
        -double distance
        -RideStatus status
    }

    class FareReceipt {
        -String rideId
        -double amount
        -LocalDateTime generatedAt
    }

    class RiderService
    class DriverService
    class RideService {
        -RideMatchingStrategy matchingStrategy
        -FareStrategy fareStrategy
    }
    class IRiderService {
        <<interface>>
    }
    class IDriverService {
        <<interface>>
    }
    class IRideService {
        <<interface>>
    }

    class RideMatchingStrategy {
        <<interface>>
        +findDriver(Rider, List~Driver~) Driver
    }
    class NearestDriverStrategy
    class LeastActiveDriverStrategy

    class FareStrategy {
        <<interface>>
        +calculateFare(Ride) double
    }
    class DefaultFareStrategy
    class PeakHourFareStrategy

    RiderService ..> Rider
    DriverService ..> Driver
    RideService ..> Ride
    RideService ..> FareReceipt
    RiderService ..|> IRiderService
    DriverService ..|> IDriverService
    RideService ..|> IRideService
    RideService --> IDriverService
    RideService --> RideMatchingStrategy
    RideService --> FareStrategy

    Ride --> Rider
    Ride --> Driver
    NearestDriverStrategy ..|> RideMatchingStrategy
    LeastActiveDriverStrategy ..|> RideMatchingStrategy
    DefaultFareStrategy ..|> FareStrategy
    PeakHourFareStrategy ..|> FareStrategy
    PeakHourFareStrategy --> FareStrategy : wraps
```

## Architecture Notes

- `app` layer handles user interaction only.
- `service` layer owns business use-cases.
- `model` layer stores domain objects and enums.
- `strategy` layer enables extension points for matching and pricing.

This layering keeps coupling low and supports easy strategy swapping.
