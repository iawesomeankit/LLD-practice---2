package Builder;

public class home {
    private final int door;
    private final int window;
    private final boolean hasGarage;
    private final boolean hasSwimmingPool;
    private home(homeBuilder hB) {
        this.door = hB.door;
        this.window = hB.window;
        this.hasGarage = hB.hasGarage;
        this.hasSwimmingPool = hB.hasSwimmingPool;
    }
    // Getters
    public int getWindows() {
        return window;
    }

    public int getDoors() {
        return door;
    }

    public boolean hasGarage() {
        return hasGarage;
    }

    public boolean hasSwimmingPool() {
        return hasSwimmingPool;
    }
    @Override
    public String toString() {
        return "House{" +
                "windows=" + window +
                ", doors=" + door +
                ", hasGarage=" + hasGarage +
                ", hasSwimmingPool=" + hasSwimmingPool +
                '}';
    }
    public static class homeBuilder {
        private int door;
        private int window;
        private boolean hasGarage;
        private boolean hasSwimmingPool;

        public homeBuilder setDoor(int door){
            this.door = door;
            return this;
        }

        public homeBuilder setWindow(int window){
            this.window = window;
            return this;
        }

        public homeBuilder setHasGarage(boolean hasGarage){
            this.hasGarage = hasGarage;
            return this;
        }

        public homeBuilder setHasSwimmingPool(boolean hasSwimmingPool){
            this.hasSwimmingPool = hasSwimmingPool;
            return this;
        }

        public home build(){
            return new home(this);
        }
    }





}
