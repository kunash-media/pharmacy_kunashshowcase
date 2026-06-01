package com.kunash.pharmacy.dto.dashboard;

import java.util.List;

public record ExpirySummaryDto(
        long within30Days,
        long within60Days,
        long within90Days,
        List<ExpiryItemDto> items
) {}
