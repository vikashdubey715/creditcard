package org.npci.creditcard.service;



import org.npci.creditcard.dao.CreditCardRepository;
import org.npci.creditcard.entity.CreditCard;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditCardService {

    private final CreditCardRepository repository;

    public CreditCardService(CreditCardRepository repository) {
        this.repository = repository;
    }

    public CreditCard createCard(CreditCard card) {
        card.setAvailableLimit(card.getCreditLimit());
        return repository.save(card);
    }

    public CreditCard getCardById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Credit card not found"));
    }

    public CreditCard getByCardNumber(String cardNumber) {
        return repository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }

    public List<CreditCard> getAllCards() {
        return repository.findAll();
    }

    public CreditCard updateCard(Long id, CreditCard updated) {
        CreditCard existing = getCardById(id);

        existing.setCardHolderName(updated.getCardHolderName());
        existing.setExpiryMonth(updated.getExpiryMonth());
        existing.setExpiryYear(updated.getExpiryYear());
        existing.setActive(updated.isActive());

        return repository.save(existing);
    }

    public void deleteCard(Long id) {
        repository.deleteById(id);
    }
}

