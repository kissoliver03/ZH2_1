package hu.pte.mik.prog4.zh2.repository;

import hu.pte.mik.prog4.zh2.entity.UserEntity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserRepository extends Repository {

    public UserEntity findByUsername(String username) {
        try(Connection connection = this.getConnection();
            PreparedStatement stmt = connection.prepareStatement(
                    "SELECT id, username, pass FROM user WHERE username = ?")){

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                UserEntity userEntity = new UserEntity();
                userEntity.setId(rs.getLong("id"));
                userEntity.setUsername(rs.getString("username"));
                userEntity.setPassword(rs.getString("pass"));

                return userEntity;
            }
            else{
                return null;
            }

        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

}
