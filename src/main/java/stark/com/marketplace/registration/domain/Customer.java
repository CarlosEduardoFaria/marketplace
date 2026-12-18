package stark.com.marketplace.registration.domain;

import lombok.Getter;
import lombok.Setter;
import org.springframework.util.Assert;

@Getter
@Setter
public class Customer {
    private CustomerId id;
    private String name;
    private String email;

    public Customer (CustomerId id, String name, String email) {
        Assert.hasText(name, "Customer name must not be empty");
        Assert.hasText(email, "Customer email must not be empty");

        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Customer (String name, String email) {
        this(new CustomerId(), name, email);
    }
}
