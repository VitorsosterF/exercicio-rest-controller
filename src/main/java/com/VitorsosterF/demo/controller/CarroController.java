package com.VitorsosterF.demo.controller;

import com.VitorsosterF.demo.model.Carro;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CarroController
{
    private int id = 0;
    private List<Carro> carros = new ArrayList<>();

    @PostMapping("/carros/novo")
    public boolean criarCarro (@RequestBody Carro carro)
    {
        carro.setId(++id);
        carros.add(carro);
        return  true;
    }

    @GetMapping("/carros")
    public List<Carro> getCarros()
    {
        return carros;
    }

    @GetMapping("/carros/{id}")
    public Carro listarCarroPorId (@PathVariable("id") int id)
    {
        for (Carro carro : carros)
        {
            if (carro.getId() == id)
            {
                return carro;
            }
        }

        return null;
    }

    @GetMapping("/carros/filtro")
    public List<Carro> filtrarCarros(@RequestParam(required = false) String marca,
                                     @RequestParam(required = false) String modelo,
                                     @RequestParam(required = false) Integer ano)
    {

        List<Carro> resultado = new ArrayList<>();

        for (Carro carro : carros)
        {

            if (!carro.getMarca().toLowerCase().contains(marca.toLowerCase())) {
                resultado.add(carro);
            }

        }

        return resultado;
    }


    @DeleteMapping("/carros/delete/{id}")
    public boolean deletarCarroPorId (@PathVariable("id") int id)
    {
        boolean deletado = false;
        Carro carroParaRemover = null;

        for (Carro carro : carros)
        {
            if (carro.getId() == id) {
                carroParaRemover = carro;
                break;
            }
        }

        if (carroParaRemover != null)
        {
            carros.remove(carroParaRemover);
            deletado = true;
        }

        return deletado;
    }


}
