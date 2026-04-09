public class Cone extends Shape {

    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double surface_area() {
        double slant = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + slant);
    }

    public double volume() {
        return (1.0/3.0) * Math.PI * radius * radius * height;
    }

    public String toString() {
        return "Cone:\nSurface Area = " + surface_area() +
                "\nVolume = " + volume();
    }
}
