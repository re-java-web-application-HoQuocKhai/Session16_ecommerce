package com.re.ecommerce.controller;

import com.re.ecommerce.dto.CheckoutDTO;
import com.re.ecommerce.dto.ShoppingCart;
import com.re.ecommerce.entity.Order;
import com.re.ecommerce.entity.User;
import com.re.ecommerce.service.CartService;
import com.re.ecommerce.service.OrderService;
import com.re.ecommerce.service.ProductService;
import com.re.ecommerce.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final ProductService productService;
    private final OrderService orderService;
    private final UserRepository userRepository;

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        model.addAttribute("cart", cartService.getCart(session));
        return "cart/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId,
                           @RequestParam(defaultValue = "1") int quantity,
                           HttpSession session,
                           RedirectAttributes redirectAttributes) {
        cartService.addToCart(session, productService.findById(productId), quantity);
        redirectAttributes.addFlashAttribute("success", "Đã thêm vào giỏ hàng!");
        return "redirect:/products";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long productId,
                                 @RequestParam int quantity,
                                 HttpSession session) {
        cartService.updateQuantity(session, productId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId, HttpSession session) {
        cartService.removeFromCart(session, productId);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String checkoutForm(HttpSession session, Model model) {
        ShoppingCart cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("cart", cart);
        model.addAttribute("checkoutDTO", new CheckoutDTO());
        return "cart/checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@ModelAttribute CheckoutDTO checkoutDTO,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        ShoppingCart cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }

        try {
            User user = userRepository.findById(1L).orElse(null);
            if (user == null) {
                user = User.builder().fullName("Khách hàng").email("guest@example.com").build();
                user = userRepository.save(user);
            }
            Order order = orderService.placeOrder(user, cart, checkoutDTO);
            cartService.clearCart(session);
            redirectAttributes.addFlashAttribute("orderId", order.getId());
            return "redirect:/order/confirmation";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        }
    }
}
