package ride_sharing_app;

class DistanceCalculator {
    private static final double EARTH_RADIUS_KM = 6371.0;
    
    // Haversine formula to calculate distance between two coordinates
    public static double calculateDistance(Location loc1, Location loc2) {
        double lat1 = Math.toRadians(loc1.getLat());
        double lat2 = Math.toRadians(loc2.getLat());
        double lon1 = Math.toRadians(loc1.getLong());
        double lon2 = Math.toRadians(loc2.getLong());
        
        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;
        
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(lat1) * Math.cos(lat2) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return EARTH_RADIUS_KM * c;
    }
}

