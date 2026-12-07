package edu.j2ee.spring_boot_e3.dto.response;

import org.springframework.data.domain.Page;

import java.util.List;

public record PagedResponseDto<T>(
        List<T> data,
        int page,
        int size,
        double totalElements,
        int totalPages,
        boolean isFirst,
        boolean isLast,
        boolean hasPrevious,
        boolean hasNext
) {
    public static<T> PagedResponseDto<T> of(Page<T> page) {
        return new PagedResponseDto<T>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast(),
                page.hasPrevious(),
                page.hasNext()
        );
    }
}
