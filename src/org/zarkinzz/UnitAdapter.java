package org.zarkinzz.adapter;

public class UnitAdapter implements org.zarkinzz.target.ConversionService {

    private final org.zarkinzz.adaptee.Converter imperialService;

    public UnitAdapter(org.zarkinzz.adaptee.Converter imperialService) {
        this.imperialService = imperialService;
    }

    @Override
    public double convertMetersToFeet(double meters) {
        return imperialService.metersToFeet(meters);
    }

    @Override
    public double convertFeetToMeters(double feet) {
        return imperialService.feetToMeters(feet);
    }
}
