public enum GeoPoliticalZone {
    NORTHCENTRAL("Benue, FCT, Kogi, Kwara, Nasarawa, Niger, Plateau"),
    NORTHEAST("Adamawa, Bauchi, Borno, Gombe, Taraba, Yobe"),
    NORTHWEST("Kaduna, Katsina, Kano, Kebbi, Sokoto, Jigawa, Zamfara"),
    SOUTHEAST("Abia, Anambra, Ebonyi, Enugu, Imo"),
    SOUTHSOUTH("Akwa Ibom, Bayelsa, Cross-River, Delta, Edo, Rivers"),
    SOUTHWEST("Ekiti, Lagos, Osun, Ondo, Ogun, Oyo");

    private final String states;

    GeoPoliticalZone(String states) {
        this.states = states;
    }

    public String getState() {
        return states;
    }

    public static GeoPoliticalZone fromState(String input) {
        for (GeoPoliticalZone z : values()) {
            if (z.getState().matches(input)) {
                return z;
            }
        }
        throw new IllegalArgumentException("Unknown state: " + input);
    }

}