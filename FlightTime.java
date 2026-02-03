import java.time.OffsetDateTime;

public class FlightTime {

    private OffsetDateTime departureTime;
    private OffsetDateTime arrivalTime;

    public FlightTime(OffsetDateTime departureTime, OffsetDateTime arrivalTime)
    {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public OffsetDateTime getDepartureTime() {
        return departureTime;
    }

    public OffsetDateTime getArrivalTime() {
        return arrivalTime;
    }
}