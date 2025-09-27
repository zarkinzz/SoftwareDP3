package org.zarkinzz.client;

public class ImperialService {

    private final org.zarkinzz.target.ConversionService lengthConverter;

    public ImperialService(org.zarkinzz.target.ConversionService lengthConverter) {
        this.lengthConverter = lengthConverter;
    }

    public void demo() {
        double meters = 2.5;
        double feet = lengthConverter.convertMetersToFeet(meters);
        System.out.printf("%.2f meters = %.4f feet%n", meters, feet);

        double backToMeters = lengthConverter.convertFeetToMeters(feet);
        System.out.printf("%.4f feet = %.2f meters%n", feet, backToMeters);
    }

    public static void main(String[] args) {
        org.zarkinzz.adaptee.Converter converter = new org.zarkinzz.adaptee.Converter();
        org.zarkinzz.adapter.UnitAdapter lengthAdapter = new org.zarkinzz.adapter.UnitAdapter(converter);
        ImperialService client = new ImperialService(lengthAdapter);
        client.demo();
    }
}
