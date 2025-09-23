public class Main
{
    public static void main(String[] arArgs) throws Exception {
        TVector vector = new TVector( 4, -7, 2);
        System.out.println(vector.length());

        TVector vector2 = new TVector(8, 1, -23);
        System.out.println(vector2.length());

        System.out.println(vector.scalarProduct(vector2));
        vector.vectorProduct(vector2).println(System.out);

        System.out.println(vector.angleBetween(vector2));

        vector.plus(vector2).println(System.out);
        vector.minus(vector2).println(System.out);

        TVector[] arVectors = TVector.generateVectors(3);
        for (var it: arVectors) {
            it.println(System.out);
        }
    }
}
