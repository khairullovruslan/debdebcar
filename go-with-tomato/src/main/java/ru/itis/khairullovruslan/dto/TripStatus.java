package ru.itis.khairullovruslan.dto;

public enum TripStatus {
    available,
    completed,
    cancelled;

    public static TripStatus getByName(String status) {
        for (TripStatus tripStatus: TripStatus.values()){
            if (tripStatus.name().toUpperCase().equals(status)){
                return tripStatus;
            }
        }
        return null;
    }



}
