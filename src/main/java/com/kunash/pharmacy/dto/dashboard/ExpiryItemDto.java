package com.kunash.pharmacy.dto.dashboard;

import java.time.LocalDate;

public record ExpiryItemDto(
        String productName,
        LocalDate expiryDate,
        String period
) {}
