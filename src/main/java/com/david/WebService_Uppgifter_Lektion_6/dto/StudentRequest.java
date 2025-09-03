package com.david.WebService_Uppgifter_Lektion_6.dto;


import jakarta.validation.constraints.NotNull;

public record StudentRequest(

        @NotNull(message = "You must fill in your name") String name,
        @NotNull (message = "You must fill in your password") String password,
        boolean isEnabled
) {}
