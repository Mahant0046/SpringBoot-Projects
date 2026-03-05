package com.Mahant.SpringEcom.Service;

import com.Mahant.SpringEcom.Model.Order;
import com.Mahant.SpringEcom.Model.OrderItem;
import com.Mahant.SpringEcom.Model.Product;
import com.Mahant.SpringEcom.Model.dto.OrderItemRequest;
import com.Mahant.SpringEcom.Model.dto.OrderItemResponse;
import com.Mahant.SpringEcom.Model.dto.OrderRequest;
import com.Mahant.SpringEcom.Model.dto.OrderResponse;
import com.Mahant.SpringEcom.Repo.OrderRepo;
import com.Mahant.SpringEcom.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest request) {

        List<OrderItem> items=new ArrayList<>();

        Order order=new Order();
        String orderId="ORD"+ UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(request.customerName());
        order.setEmail(request.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        for (OrderItemRequest itemReq:request.items()){

            Product product=productRepo.findById(itemReq.productId()).
                    orElseThrow(()-> new RuntimeException("Product Not Found"));
            product.setStockQuantity(product.getStockQuantity()-itemReq.quantity());
            productRepo.save(product);

//            OrderItem orderItem=OrderItem.builder()
//                    .product(product)
//                    .quantity(itemReq.quantity())
//                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
//                    .order(order)
//                    .build();

            OrderItem orderItem=new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemReq.quantity());
            orderItem.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())));
            orderItem.setOrder(order);


            items.add(orderItem);
        }
        order.setOrderItems(items);
        Order savedOrder=orderRepo.save(order);

        List<OrderItemResponse> itemResponses=new ArrayList<>();

        for (OrderItem item:order.getOrderItems())
        {

            OrderItemResponse orderItemResponse=new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()
            );
            itemResponses.add(orderItemResponse);
        }
        OrderResponse orderResponse=new OrderResponse(
               savedOrder.getOrderId(),
               savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses
        );

        return  orderResponse;
    }

    public List<OrderResponse> getAllOrderResponses(OrderRequest orderRequest) {

        List<Order> orders=orderRepo.findAll();

        List<OrderResponse> responses=new ArrayList<>();

        for (Order order:orders){

            List<OrderItemResponse> itemResponses=new ArrayList<>();
            for (OrderItem item:order.getOrderItems())
            {
                OrderItemResponse orderItemResponse=new OrderItemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );
                itemResponses.add(orderItemResponse);
            }
            OrderResponse orderResponse=new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    itemResponses
            );
            responses.add(orderResponse);
        }

        return  responses;
    }
}
