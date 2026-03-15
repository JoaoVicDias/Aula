package com.aula.AulaZe.controller;

import com.aula.AulaZe.controller.dto.CardDTO;
import com.aula.AulaZe.entity.Card;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/card")
public class CardController {
    private static final List<Card> dataBaseList = new ArrayList<>();

    // CRUD

    // Criar
    @PostMapping
    public Card createCard(@RequestBody CardDTO body) {
        Card newCard = new Card();

        newCard.setId(UUID.randomUUID().toString());
        newCard.setTitle(body.title());
        newCard.setDescription(body.description());

        dataBaseList.add(newCard);

        return newCard;
    }

    // Ler
    @GetMapping("/{id}")
    public Card getCard(@PathVariable String id) {
        Card existingCard = getCardById(id);

        return existingCard;
    }

    @GetMapping("/all")
    public List<Card> getAllCards() {
        return dataBaseList;
    }

    // Atualizar
    @PutMapping("/{id}")
    public Card updateCard(@PathVariable String id, @RequestBody CardDTO body) {
        Card existingCard = getCardById(id);

        existingCard.setDescription(body.description());
        existingCard.setTitle(body.title());

        return existingCard;
    }

     // Deletar
    @DeleteMapping("/{id}")
    public String deleteCard(@PathVariable String id) {
        dataBaseList.removeIf(card -> card.getId().equals(id));

        return "Card deletado com sucesso!";
    }

    private Card getCardById(String id) {
        return dataBaseList
                .stream()
                .filter(card -> card.getId().equals(id))
                .findFirst()
                .get();
    }
}
