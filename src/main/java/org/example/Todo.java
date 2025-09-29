package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Todo {
    private Integer id;
    @JsonProperty("user_id")
    private Integer userId;
    private String title;
    private boolean completed;
    private Address address;

}
