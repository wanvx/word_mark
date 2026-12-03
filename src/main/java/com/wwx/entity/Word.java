package com.wwx.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Word {
    private Integer wordId;
    private String word;
    private String chinese;
    private Integer book_id;
}
