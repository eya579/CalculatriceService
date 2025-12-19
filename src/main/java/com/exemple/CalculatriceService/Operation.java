package com.exemple.CalculatriceService;

public class Operation {
    private String typeOperation;
    private double op1;
    private double op2;
    private double resultat;

    // Constructeur vide (OBLIGATOIRE pour que le JSON fonctionne)
    public Operation() {
    }

    // Constructeur avec paramètres (pour faciliter la création dans le code)
    public Operation(String typeOperation, double op1, double op2, double resultat) {
        this.typeOperation = typeOperation;
        this.op1 = op1;
        this.op2 = op2;
        this.resultat = resultat;
    }

    // Getters et Setters (OBLIGATOIRES)
    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public double getOp1() {
        return op1;
    }

    public void setOp1(double op1) {
        this.op1 = op1;
    }

    public double getOp2() {
        return op2;
    }

    public void setOp2(double op2) {
        this.op2 = op2;
    }

    public double getResultat() {
        return resultat;
    }

    public void setResultat(double resultat) {
        this.resultat = resultat;
    }
}
