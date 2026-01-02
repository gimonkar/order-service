package com.microservices.order_service.repository;

import com.microservices.order_service.model.Order;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class OrderRepository {

    private final DynamoDbClient dynamoDbClient;

    private static final String TABLE_NAME = "Orders";

    public OrderRepository(DynamoDbClient dynamoDbClient) {
        this.dynamoDbClient = dynamoDbClient;
    }

    public void save(Order order) {
        Map<String, AttributeValue> map = new HashMap<>();
        map.put("id", AttributeValue.fromS(order.getId()));
        map.put("productId", AttributeValue.fromS(order.getProductId()));
        map.put("quantity", AttributeValue.fromN(order.getQuantity().toString()));

        dynamoDbClient.putItem(PutItemRequest.builder()
                .tableName(TABLE_NAME)
                .item(map)
                .build());
    }

    public List<Order> findAll() {
        ScanResponse response = dynamoDbClient.scan(
                ScanRequest.builder().tableName(TABLE_NAME).build()
        );

        return response.items().stream().map(item ->
                new Order(
                        item.get("id").s(),
                        item.get("productId").s(),
                        Integer.parseInt(item.get("quantity").n())
                )
        ).toList();
    }
}
