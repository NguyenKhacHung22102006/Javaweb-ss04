package re.demo1.controller;

import re.demo1.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/orders")
public class LegacyController {

    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping("/{id}/page")
    public String getOrderDetailPage(@PathVariable Long id, Model model) {
        model.addAttribute("orderId", id);
        model.addAttribute("orderDetail", orderService.getOrderById(id));
        return "orderDetail";
    }

    @GetMapping("/bai3/{id}")
    public String getBai3OrderDetailPage(@PathVariable Long id, Model model) {
        model.addAttribute("orderId", id);
        model.addAttribute("orderDetail", orderService.getOrderById(id));
        return "orderDetail";
    }

    @PostMapping
    @ResponseBody
    public String createOrder() {
        return "Created order successfully.";
    }
}
