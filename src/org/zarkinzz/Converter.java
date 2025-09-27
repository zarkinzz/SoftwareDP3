package org.zarkinzz.adaptee;

public class Converter {

    private static final double METERS_TO_FEET = 3.280839895013123;
    private static final double FEET_TO_METERS = 1.0 / METERS_TO_FEET;

    public double metersToFeet(double meters) {
        return meters * METERS_TO_FEET;
    }

    public double feetToMeters(double feet) {
        return feet * FEET_TO_METERS;
    }
}
