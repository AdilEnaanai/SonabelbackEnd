package venus.ventes.sonabelbackend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserResponse {
    Long id;
    String nom;
    String prenom;
    String email;
}
