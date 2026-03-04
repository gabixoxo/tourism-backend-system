package org.example;

class Location {
    private final String county;
    private final Integer sirutaCode;
    private final String locality;
    private final String adminUnit;
    private final String address;
    private final Integer latitude;
    private final Integer longitude;

    private Location(LocationBuilder builder) {
        this.county = builder.county;
        this.sirutaCode = builder.sirutaCode;
        this.locality = builder.locality;
        this.adminUnit = builder.adminUnit;
        this.address = builder.address;
        this.latitude = builder.latitude;
        this.longitude = builder.longitude;
    }

    public static class LocationBuilder {
        private final String county;
        private final Integer sirutaCode;

        private String locality;
        private String adminUnit;
        private String address;
        private Integer latitude;
        private Integer longitude;

        public LocationBuilder(String county, Integer sirutaCode) {
            this.county = county;
            this.sirutaCode = sirutaCode;
        }

        public Location build() {
            return new Location(this);
        }
    }

}