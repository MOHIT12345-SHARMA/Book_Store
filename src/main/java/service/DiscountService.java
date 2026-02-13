package service;

import entity.Discount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.DiscountRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiscountService {

    private final DiscountRepository discountRepository;

    public Discount create(Discount discount) {
        return discountRepository.save(discount);
    }

    public List<Discount> getAll() {
        return discountRepository.findAll();
    }

    public Discount getById(Integer id) {
        return discountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Discount not found"));
    }

    public Discount update(Integer id, Discount discount) {
        Discount d = getById(id);
        d.setDiscountCode(discount.getDiscountCode());
        d.setDiscountPercentage(discount.getDiscountPercentage());
        d.setStartDate(discount.getStartDate());
        d.setEndDate(discount.getEndDate());
        return discountRepository.save(d);
    }

    public void delete(Integer id) {
        discountRepository.deleteById(id);
    }
}

