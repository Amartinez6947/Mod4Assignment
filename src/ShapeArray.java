public class ShapeArray {

    public static void main(String[] args) {

        Sphere sphere = new Sphere(5);
        Cylinder cylinder = new Cylinder(3, 7);
        Cone cone = new Cone(4, 6);

        Shape[] shapeArray = new Shape[3];

        shapeArray[0] = sphere;
        shapeArray[1] = cylinder;
        shapeArray[2] = cone;

        for (int i = 0; i < shapeArray.length; i++) {
            System.out.println(shapeArray[i]);
            System.out.println("------------------");
        }
    }
}