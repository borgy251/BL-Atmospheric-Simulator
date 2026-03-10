package main.util;

public class Vector3 {

    private double x, y, z; // X: LEFT,RIGHT || Y: UP,DOWN || Z: IN,OUT
    private int dirH, dirV; // H: Yaw || V: Pitch
    private double mag;

    public Vector3() {}


    public Vector3(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;

        toSpherical();
        boundDir();
    }

    public Vector3(int directionH, int directionV, double magnitude) {

        dirH = directionH;
        dirV = directionV;
        mag = magnitude;

        boundDir();
        toCartesian();

    }

    private void boundDir() {
        dirH %= 360;
        dirV %= 360;
    }

    private void toCartesian() {
        // Convert degrees to radians
        double radH = Math.toRadians(dirH);
        double radV = Math.toRadians(dirV);

        double horizontalDistance = Math.cos(radV) * mag;

        // x is East/West (Right/Left)
        // z is North/South (In/Out)
        this.x = Math.sin(radH) * horizontalDistance;
        this.z = Math.cos(radH) * horizontalDistance;
        this.y = Math.sin(radV) * mag;
    }

    private void toSpherical() {
        this.mag = Math.sqrt(x * x + y * y + z * z);

        if (this.mag != 0) {

            this.dirV = (int) Math.toDegrees(Math.asin(y / mag));
        } else {
            this.dirV = 0;
        }

        double radH = Math.atan2(x, z);
        this.dirH = (int) Math.toDegrees(radH);

        if (dirH < 0) dirH += 360;
    }

    public double getX() {return x;}
    public double getY() {return y;}
    public double getZ() {return z;}
    public double getDirH() {return dirH;}
    public double getDirV() {return dirV;}
    public double getMag() {return mag;}

    public void setX(double x) {this.x = x;}
    public void setY(double y) {this.y = y;}
    public void setZ(double z) {this.z = z;}
    public void setDirH(int dirH) {this.dirH = dirH;}
    public void setDirV(int dirV) {this.dirV = dirV;}
    public void setMag(double mag) {this.mag = mag;}

}
