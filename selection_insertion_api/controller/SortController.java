package com.example.selection_insertion_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.selection_insertion_api.dto.RequestCadena;
import com.example.selection_insertion_api.service.SortService;

@RestController
@RequestMapping("/api/sort")
public class SortController {

    @Autowired
    SortService service;

    @PostMapping("/burbuja")
    public int[] bubbleSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int[] numeros = new int[partes.length]; // Declaracion de el arreglo de los numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero

            numeros[i] = Integer.parseInt(partes[i]); //los guarda en la posicion de los numeros
        }
        return service.sort(numeros);
    }

    @PostMapping("/selection")
    public int[] SelectionSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int[] numeros = new int[partes.length]; // Declaracion de el arreglo de numeros
        for (int i = 0; i < partes.length; i++) { // Cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //Los guarda en la posicion que estaban los numeros
        }
        return service.selectionSort(numeros);
    }

    @PostMapping("/insertion")
    public int[] insertionSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");//Recibimos el String y lo convertimos en un arreglo de String
        int[] numeros = new int[partes.length]; //declaracion de los numeros
        for (int i = 0; i < partes.length; i++) { // en cada numero recibido se convierte en un numero entero

            numeros[i] = Integer.parseInt(partes[i]); //guarda en la posicion que estaban los numeros
        }
        return service.insertionSort(numeros);
    }

}