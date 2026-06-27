package com.retail.pos;

public record Order(
        int id,
        String status,
        double total
) {
}
