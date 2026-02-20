package co.com.bancolombia.dynamodb.helper;


import co.com.bancolombia.dynamodb.repository.customer.DynamoDBTemplateAdapter;
import co.com.bancolombia.dynamodb.repository.customer.data.CustomerEntity;
import co.com.bancolombia.model.customer.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.reactivecommons.utils.ObjectMapper;
import reactor.test.StepVerifier;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class TemplateAdapterOperationsTest {

    @Mock
    private DynamoDbEnhancedAsyncClient dynamoDbEnhancedAsyncClient;

    @Mock
    private ObjectMapper mapper;

    @Mock
    private DynamoDbAsyncTable<CustomerEntity> customerTable;

    private CustomerEntity modelEntity;

    private Customer model;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(dynamoDbEnhancedAsyncClient.table("user", TableSchema.fromBean(CustomerEntity.class)))
                .thenReturn(customerTable);

        modelEntity = new CustomerEntity();
        modelEntity.setId("id");
        modelEntity.setEmail("atr1");


        model = Customer.builder()
                .id("id")
                .email("atr1")
                .build();
    }

    @Test
    void modelEntityPropertiesMustNotBeNull() {
        CustomerEntity modelEntityUnderTest = new CustomerEntity("id", "atr1");

        assertNotNull(modelEntityUnderTest.getId());
        assertNotNull(modelEntityUnderTest.getEmail());
    }

    @Test
    void testSave() {
        when(customerTable.putItem(modelEntity)).thenReturn(CompletableFuture.runAsync(() -> {
        }));
        when(mapper.map(modelEntity, Customer.class)).thenReturn(model);

        DynamoDBTemplateAdapter dynamoDBTemplateAdapter =
                new DynamoDBTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(dynamoDBTemplateAdapter.save(model))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    void testGetById() {
        String id = "id";

        when(customerTable.getItem(
                Key.builder().partitionValue(AttributeValue.builder().s(id).build()).build()))
                .thenReturn(CompletableFuture.completedFuture(modelEntity));
        when(mapper.map(modelEntity, Customer.class)).thenReturn(model);

        DynamoDBTemplateAdapter dynamoDBTemplateAdapter =
                new DynamoDBTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(dynamoDBTemplateAdapter.getById("id"))
                .expectNext(model)
                .verifyComplete();
    }

    @Test
    void testDelete() {
        when(mapper.map(model, CustomerEntity.class)).thenReturn(modelEntity);


        when(mapper.map(modelEntity, Customer.class)).thenReturn(model);

        when(customerTable.deleteItem(modelEntity))
                .thenReturn(CompletableFuture.completedFuture(modelEntity));

        DynamoDBTemplateAdapter dynamoDBTemplateAdapter =
                new DynamoDBTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(dynamoDBTemplateAdapter.delete(model))
                .expectNext()
                .verifyComplete();
    }
}