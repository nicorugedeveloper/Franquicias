package co.com.franquicias.model;


import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Branch {

    private String id;

    private String name;

    private String franchiseId;
}
