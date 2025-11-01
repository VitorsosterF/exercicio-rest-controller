package com.VitorsosterF.demo.model;

public class Carro
{
    private int id;
    private String modelo;
    private int ano;
    private String marca;

    public Carro(String modelo, int ano, String marca)
    {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
    }

    public String getModelo()
    {
        return modelo;
    }

    public void setModelo(String modelo)
    {
        this.modelo = modelo;
    }

    public int getAno()
    {
        return ano;
    }

    public void setAno(int ano)
    {
        this.ano = ano;
    }

    public String getMarca()
    {
        return marca;
    }

    public void setMarca(String marca)
    {
        this.marca = marca;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    @Override
    public String toString()
    {
        return super.toString();
    }
}
