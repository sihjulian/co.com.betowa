package com.empresa.qabdd.models;

public enum SesionVariable {

    CRITERIOS_VALIDACION("criteriosValidacionOferta");

    private final String clave;

    SesionVariable(String clave) {
        this.clave = clave;
    }

    @Override
    public String toString() {
        return clave;
    }
}
