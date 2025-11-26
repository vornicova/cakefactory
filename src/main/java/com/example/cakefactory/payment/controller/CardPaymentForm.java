package com.example.cakefactory.payment.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CardPaymentForm {

    // Номер карты: только цифры, длина от 13 до 19 (для простоты)
    @NotBlank(message = "Номер карты обязателен")
    @Pattern(regexp = "\\d{13,19}", message = "Некорректный номер карты")
    private String cardNumber;

    // Имя держателя карты
    @NotBlank(message = "Имя на карте обязательно")
    @Size(max = 100, message = "Слишком длинное имя")
    private String cardHolder;

    // Месяц окончания (01–12)
    @NotBlank(message = "Месяц окончания обязателен")
    @Pattern(regexp = "0[1-9]|1[0-2]", message = "Некорректный месяц окончания")
    private String expiryMonth; // "01".."12"

    // Год окончания (две цифры, условно 24–99)
    @NotBlank(message = "Год окончания обязателен")
    @Pattern(regexp = "\\d{2}", message = "Некорректный год окончания")
    private String expiryYear;  // "25"

    // CVV: 3–4 цифры
    @NotBlank(message = "CVV обязателен")
    @Pattern(regexp = "\\d{3,4}", message = "Некорректный CVV")
    private String cvv;

    public CardPaymentForm() {
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public void setCardHolder(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public String getExpiryMonth() {
        return expiryMonth;
    }

    public void setExpiryMonth(String expiryMonth) {
        this.expiryMonth = expiryMonth;
    }

    public String getExpiryYear() {
        return expiryYear;
    }

    public void setExpiryYear(String expiryYear) {
        this.expiryYear = expiryYear;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
}
