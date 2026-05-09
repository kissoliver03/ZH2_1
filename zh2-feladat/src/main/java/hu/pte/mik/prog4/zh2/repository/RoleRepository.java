package hu.pte.mik.prog4.zh2.repository;

import hu.pte.mik.prog4.zh2.entity.RoleEntity;
import hu.pte.mik.prog4.zh2.entity.UserEntity;

import javax.naming.NamingException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleRepository extends Repository {

    public List<RoleEntity> findRolesByUser(UserEntity userEntity) {
        try(Connection connection = this.getConnection();
        PreparedStatement stmt = connection.prepareStatement(
                "SELECT r.id, r.code, r.description FROM roles r JOIN user_role ur ON r.id = ur.role_id JOIN user u ON u.id = ur.user_id WHERE r.id = ?"
        )){

            stmt.setLong(1, userEntity.getId());

            ArrayList<RoleEntity> roles = new ArrayList<>();
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                RoleEntity roleEntity = new RoleEntity();
                roleEntity.setId(rs.getLong("id"));
                roleEntity.setCode(rs.getString("code"));
                roleEntity.setDescription(rs.getString("description"));
                roles.add(roleEntity);
            }

            return roles;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (NamingException e) {
            throw new RuntimeException(e);
        }
    }

}
