package hu.pte.mik.prog4.zh2.repository;

import hu.pte.mik.prog4.zh2.entity.FoodEntity;
import org.apache.log4j.Logger;

import javax.naming.NamingException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodRepository extends Repository {

    private static final Logger LOGGER = Logger.getLogger( FoodRepository.class );

    public FoodEntity save(FoodEntity food) {
        if (food.getId() == null){
            return this.create(food);
        }
        else{
            return this.update( food );
        }
    }

    public FoodEntity create(FoodEntity food) {
        try (Connection connection = this.getConnection();
        PreparedStatement stmt = connection.prepareStatement(
                "INSERT INTO food (restaurant_name, food_name, price) VALUES (?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, food.getRestaurantName());
            stmt.setString(2, food.getFoodName());
            stmt.setString(3, food.getPrice());

            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();

            return generatedKeys.next() ? this.findById(generatedKeys.getLong(1)) : null;

        } catch (SQLException e) {
            LOGGER.error("Error while querying!"+ e.getMessage() + e);
            throw new RuntimeException(e);
        } catch (NamingException e) {
            LOGGER.error("Error occured!" + e.getMessage() + e);
            throw new RuntimeException(e);
        }
    }

    public FoodEntity update(FoodEntity food) {
        try (Connection connection = this.getConnection();
        PreparedStatement stmt = connection.prepareStatement(
                "UPDATE food SET restaurant_name = ?, food_name = ?, price = ? WHERE id = ?")){

            stmt.setString(1, food.getRestaurantName());
            stmt.setString(2, food.getFoodName());
            stmt.setString(3, food.getPrice());
            stmt.setLong(4, food.getId());

            stmt.executeUpdate();

            return this.findById( food.getId() );

        } catch (SQLException e) {
            LOGGER.error("Error while querying!"+ e.getMessage() + e);
            throw new RuntimeException(e);
        } catch (NamingException e) {
            LOGGER.error("Error occured!" + e.getMessage() + e);
            throw new RuntimeException(e);
        }
    }

    public FoodEntity findById(Long id) {
        try(Connection connection = this.getConnection();
        PreparedStatement stmt = connection.prepareStatement(
                "SELECT id, restaurant_name, food_name, price FROM food WHERE id = ?")) {

            stmt.setLong( 1, id );
            ResultSet rs = stmt.executeQuery();

            return rs.next() ? this.mapFood(rs) : null;

        } catch (SQLException e) {
            LOGGER.error("Error while querying!"+ e.getMessage() + e);
            throw new RuntimeException(e);
        } catch (NamingException e) {
            LOGGER.error("Error occured!" + e.getMessage() + e);
            throw new RuntimeException(e);
        }
    }


    public List<FoodEntity> listAll() {
        try (Connection connection = this.getConnection();
             Statement stmt = connection.createStatement()) {

            ResultSet rs = stmt.executeQuery("SELECT id, restaurant_name, food_name, price FROM food");

            List<FoodEntity> foods = new ArrayList<>();
            while(rs.next()) {
                foods.add(this.mapFood(rs));
            }

            return foods;

        } catch (SQLException e) {
            LOGGER.error("Error while querying!"+ e.getMessage() + e);
            throw new RuntimeException(e);
        } catch (NamingException e) {
            LOGGER.error("Error occured!" + e.getMessage() + e);
            throw new RuntimeException(e);
        }
    }

    private FoodEntity mapFood (ResultSet rs) throws SQLException {
        FoodEntity food = new FoodEntity();

        food.setId(rs.getLong("id"));
        food.setRestaurantName(rs.getString("restaurant_name"));
        food.setFoodName(rs.getString("food_name"));
        food.setPrice(rs.getString("price"));

        return food;
    }

}
