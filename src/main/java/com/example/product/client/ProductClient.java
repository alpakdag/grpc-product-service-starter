package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductRequest;
import com.example.product.ProductServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 - TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 - Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 - server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub blockingStub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // TODO: Test GetProduct and GetAvailableProducts.
            System.out.println("=== GetProduct (Unary) ===");
            int[] productIds = {101, 104, 106};
            for (int id : productIds) {
                Product product = blockingStub.getProduct(
                        ProductRequest.newBuilder().setProductId(id).build()
                );
                System.out.printf("ID: %d | Name: %s | Category: %s | Price: $%.2f | Available: %b | Rating: %.1f%n",
                        product.getProductId(),
                        product.getName(),
                        product.getCategory(),
                        product.getPrice(),
                        product.getAvailable(),
                        product.getRating());
            }

            System.out.println("\n=== GetAvailableProducts (Unary) ===");
            ProductListResponse availableResponse = blockingStub.getAvailableProducts(
                    ProductListRequest.getDefaultInstance()
            );
            for (Product product : availableResponse.getProductsList()) {
                System.out.printf("ID: %d | Name: %s | Category: %s | Price: $%.2f | Available: %b | Rating: %.1f%n",
                        product.getProductId(),
                        product.getName(),
                        product.getCategory(),
                        product.getPrice(),
                        product.getAvailable(),
                        product.getRating());
            }

            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            System.out.println("\n=== NOT_FOUND Error Handling ===");
            try {
                blockingStub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("Expected NOT_FOUND status received: " + e.getStatus().getDescription());
                } else {
                    System.out.println("Unexpected status: " + e.getStatus());
                }
            }

            System.out.println("\n=== 2-Second Deadline Test ===");
            try {
                Product deadlineProduct = blockingStub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(102).build());
                System.out.println("Call succeeded within deadline: " + deadlineProduct.getName());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Expected DEADLINE_EXCEEDED status received: " + e.getStatus().getDescription());
                } else {
                    System.out.println("RPC failed with status: " + e.getStatus());
                }
            }

            // TODO: Consume StreamProducts and display products as they arrive.
            System.out.println("\n=== StreamProducts (Server Streaming) ===");
            Iterator<Product> productStream = blockingStub.streamProducts(
                    ProductListRequest.getDefaultInstance()
            );
            while (productStream.hasNext()) {
                Product streamedProduct = productStream.next();
                System.out.printf("[Streamed] ID: %d | Name: %s | Price: $%.2f | Rating: %.1f%n",
                        streamedProduct.getProductId(),
                        streamedProduct.getName(),
                        streamedProduct.getPrice(),
                        streamedProduct.getRating());
            }


            System.out.println("\n=== Protobuf Serialization & Deserialization ===");
            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();
            byte[] data = request.toByteArray();
            System.out.print("Serialized hex: ");
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();

            ProductRequest decoded = ProductRequest.parseFrom(data);
            System.out.println("Deserialized productId: " + decoded.getProductId());

        } finally {
            // TODO: Shut down the channel in a finally block.
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}