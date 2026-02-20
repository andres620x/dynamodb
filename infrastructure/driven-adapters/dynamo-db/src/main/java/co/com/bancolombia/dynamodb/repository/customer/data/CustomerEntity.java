package co.com.bancolombia.dynamodb.repository.customer.data;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@DynamoDbBean
public class CustomerEntity {

    private String id;
    private String email;

    public CustomerEntity() {
    }

    public CustomerEntity(String id, String email) {
        this.id = id;
        this.email = email;
    }

    @DynamoDbPartitionKey
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    //@DynamoDbSortKey
    @DynamoDbAttribute("email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
