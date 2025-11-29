package com.projeto.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Movie extends BaseEntity {
    private String title;
    private String genre;
    private int durationMinutes;

    // Lista transiente para exibição (não persistida na tabela movie)
    private List<Session> sessions;
}