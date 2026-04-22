package com.mert.interview.section05_streams.case01_order_analytics;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

// TODO: Stream API ile siparis analitiklerini implement edin.
public class OrderAnalytics {

    public Map<String, BigDecimal> totalRevenueByCategory(List<Order> orders) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public Map<OrderStatus, Long> countByStatus(List<Order> orders) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public List<String> topNCustomersByRevenue(List<Order> orders, int n) {
        throw new UnsupportedOperationException("TODO: implement");
    }

    public BigDecimal averageOrderValue(List<Order> orders) {
        throw new UnsupportedOperationException("TODO: implement");
    }
}
