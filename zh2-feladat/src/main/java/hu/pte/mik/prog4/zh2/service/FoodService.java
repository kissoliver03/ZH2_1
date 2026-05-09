package hu.pte.mik.prog4.zh2.service;

import hu.pte.mik.prog4.zh2.entity.FoodEntity;
import hu.pte.mik.prog4.zh2.repository.FoodRepository;
import hu.pte.mik.prog4.zh2.ws.FoodDataRequest;
import hu.pte.mik.prog4.zh2.ws.FoodDataResponse;
import hu.pte.mik.prog4.zh2.ws.FoodDataService;
import hu.pte.mik.prog4.zh2.ws.FoodDataServiceService;
import java.util.List;

public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService() {
        this.foodRepository = new FoodRepository();
    }

    public List<FoodEntity> findAll() {
        return this.foodRepository.listAll();
    }

    public FoodEntity findById(Long id) {
        return this.foodRepository.findById(id);
    }

    public FoodEntity save(Long id, String restaurantName, String foodName, String price) {
        return this.foodRepository.save(new FoodEntity(id, restaurantName, foodName, price));
    }

    public Long getFoodPortion(String foodId) {
        try{
            FoodDataServiceService service = new FoodDataServiceService();

            FoodDataService port = service.getFoodDataServicePort();

            FoodDataRequest request = new FoodDataRequest();
            request.setFoodId(foodId);

            FoodDataResponse response = port.getFoodData(request);

            return response.getPortion();

        }
        catch (Exception e) {
            System.err.println("Hiba a SOAP hívás közben: " + e.getMessage());
            return null;
        }
    }

}
