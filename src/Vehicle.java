class Vehicle {
    private String id;
    private int capacity;

    public Vehicle(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Capacity: " + capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle v = (Vehicle) o;
        return id.equals(v.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
