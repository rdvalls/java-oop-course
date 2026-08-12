package org.example;

public interface Describable {
    void describe(); // sin cuerpo, solo el contrato
    String getSummary(); // cada clase lo implementa a su manera
}