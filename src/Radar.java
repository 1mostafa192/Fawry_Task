class Radar {

    private String plateNumber;
    private String date;
    private String carType;
    private float speed;
    private boolean status;

    public void setter(String plateNumber, String date, String carType, float speed, boolean status) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.status = status;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDate() {
        return date;
    }

    public String getCarType() {
        return carType;
    }

    public float getSpeed() {
        return speed;
    }

    public boolean getStatus() {
        return status;
    }
}