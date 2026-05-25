package ra.edu.ex4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ex4.model.ApplyPromoRequest;
import ra.edu.ex4.model.PromoRequest;
import ra.edu.ex4.model.Promotion;
import ra.edu.ex4.model.Order;
import ra.edu.ex4.service.PromotionService;

@RestController
@RequestMapping("/api/promo")
public class PromoController {

    private final PromotionService promotionService;

    public PromoController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody PromoRequest req) {
        Promotion saved = promotionService.createPromotion(req);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(@RequestBody ApplyPromoRequest req) {
        Order updated = promotionService.applyPromotion(req);
        return ResponseEntity.ok(updated);
    }

}

