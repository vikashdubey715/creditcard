package org.npci.creditcard.controller;


import org.npci.creditcard.entity.CreditCard;
import org.npci.creditcard.service.CreditCardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CreditCardController {

    private final CreditCardService service;

    public CreditCardController(CreditCardService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public CreditCard create(@RequestBody CreditCard card) {
        return service.createCard(card);
    }

    // READ by ID
    @GetMapping("/{id}")
    public CreditCard getById(@PathVariable Long id) {
        return service.getCardById(id);
    }

    // READ by Card Number
    @GetMapping("/by-number/{cardNumber}")
    public CreditCard getByCardNumber(@PathVariable String cardNumber) {
        return service.getByCardNumber(cardNumber);
    }

    // READ ALL
    @GetMapping
    public List<CreditCard> getAll() {
        return service.getAllCards();
    }

    // UPDATE
    @PutMapping("/{id}")
    public CreditCard update(@PathVariable Long id, @RequestBody CreditCard card) {
        return service.updateCard(id, card);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteCard(id);
        return "Credit card deleted successfully";
    }
}

