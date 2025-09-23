import java.io.PrintStream;

public class TVector
{
    protected Double[] arCoords;

    public TVector(Double x, Double y, Double z)
    {
        this.arCoords = new Double[] {x, y, z};
    }

    public TVector(int x, int y, int z)
    {
        this((double)x, (double)y, (double)z);
    }

    public Double getCoord(CoordinateTypeEnum coordinateTypeEnum)
    {
        return switch (coordinateTypeEnum) {
            case COORD_X -> this.arCoords[0];
            case COORD_Y -> this.arCoords[1];
            case COORD_Z -> this.arCoords[2];
        };
    }

    public Double length()
    {
        return Math.sqrt(
                this.arCoords[0] * this.arCoords[0]
                        + this.arCoords[1] * this.arCoords[1]
                        + this.arCoords[2] * this.arCoords[2]
        );
    }

    public Double scalarProduct(TVector obSecond)
    {
        return this.arCoords[0] * obSecond.getCoord(CoordinateTypeEnum.COORD_X)
                + this.arCoords[1] * obSecond.getCoord(CoordinateTypeEnum.COORD_Y)
                + this.arCoords[2] * obSecond.getCoord(CoordinateTypeEnum.COORD_Z);
    }

    public TVector vectorProduct(TVector obSecond)
    {
        Double x = this.arCoords[1] * obSecond.getCoord(CoordinateTypeEnum.COORD_Z)
                - this.arCoords[2] * obSecond.getCoord(CoordinateTypeEnum.COORD_Y);
        Double y = -1 * (this.arCoords[0] * obSecond.getCoord(CoordinateTypeEnum.COORD_Z)
                - this.arCoords[2] * obSecond.getCoord(CoordinateTypeEnum.COORD_X));
        Double z = this.arCoords[0] * obSecond.getCoord(CoordinateTypeEnum.COORD_Y)
                - this.arCoords[1] * obSecond.getCoord(CoordinateTypeEnum.COORD_X);
        return new TVector(x, y, z);
    }

    public TVector println(PrintStream out)
    {
        out.println(
                "(" + this.arCoords[0] + ", " + this.arCoords[1] + ", " + this.arCoords[2] + ")"
        );
        return this;
    }

    public Double angleBetween(TVector obSecond)
    {
        double angleCos = this.scalarProduct(obSecond) / this.length() / obSecond.length();
        return Math.toDegrees(Math.acos(angleCos));
    }

    public TVector plus(TVector obSecond)
    {
        return new TVector(
                this.arCoords[0] + obSecond.getCoord(CoordinateTypeEnum.COORD_X),
                this.arCoords[1] + obSecond.getCoord(CoordinateTypeEnum.COORD_Y),
                this.arCoords[2] + obSecond.getCoord(CoordinateTypeEnum.COORD_Z)
        );
    }

    public TVector minus(TVector obSecond)
    {
        return new TVector(
                this.arCoords[0] - obSecond.getCoord(CoordinateTypeEnum.COORD_X),
                this.arCoords[1] - obSecond.getCoord(CoordinateTypeEnum.COORD_Y),
                this.arCoords[2] - obSecond.getCoord(CoordinateTypeEnum.COORD_Z)
        );
    }

    public static TVector[] generateVectors(int count) throws Exception {
        if (count < 0) {
            throw new Exception("При создании массива векторов count должно быть положительным целым числом.");
        }

        TVector[] arVectors = new TVector[count];
        for (int i = 0; i < count; ++i) {
            arVectors[i] = new TVector(
                    TVector.getRandomNumber(-100., 100.),
                    TVector.getRandomNumber(-100., 100.),
                    TVector.getRandomNumber(-100., 100.)
            );
        }

        return arVectors;
    }

    protected static Double getRandomNumber(Double from, Double to)
    {
        if (from > to) {
            var tmp = to;
            to = from;
            from = tmp;
        }
        double lenInterval = to - from + 1;
        return from + (Math.random() * lenInterval);
    }
}
