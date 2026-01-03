class Bus extends Vehicle {
    private String route;

    public Bus(String id, int capacity, String route) {
        super(id, capacity);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public String toString() {
        return "Bus -> " + super.toString() + ", Route: " + route;
    }
}
