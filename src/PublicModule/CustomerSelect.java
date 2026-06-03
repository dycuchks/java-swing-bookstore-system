package PublicModule;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerSelect {
    // 按顾客编号查询顾客信息
    public Customer selectByCustomerId(String customerId) {
        Customer customer = null;
        DbOp db = new DbOp();
        
        try {
            String sql = "SELECT * FROM customer WHERE id = '" + customerId + "'";
            ResultSet rs = db.query(sql);
            
            if (rs.next()) {
                customer = new Customer();
                customer.setId(rs.getString("id"));
                customer.setBuyername(rs.getString("buyername"));
                customer.setBuyertype(rs.getString("buyertype"));
                customer.setSex(rs.getString("sex"));
                customer.setMax_num(rs.getInt("max_num"));
            }
        } catch (SQLException e) {
            System.out.println("查询顾客信息失败: " + e.getMessage());
        } finally {
            db.close();
        }
        
        return customer;
    }
}