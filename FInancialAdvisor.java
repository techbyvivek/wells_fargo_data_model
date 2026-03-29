import jakarta.persistence.*;
import java.util.List;

@Entity
public class FinancialAdvisor{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long advisorId;

    private String name;
    private String email;

    @OneToMany(mappedBy = "advisor")
    private List<Client> clients;

    public FinancialAdvisor(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public FinancialAdvisor() {}

    public Long getAdvisorId() {
        return advisorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}