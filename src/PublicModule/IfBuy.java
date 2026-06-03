package PublicModule;

import java.sql.ResultSet;
import java.sql.SQLException;

public class IfBuy {
    // 查询顾客是否有足够的资金购买书籍
    public boolean checkFunds(String customerId, String bookId, int quantity) {
        boolean canBuy = false;
        DbOp db = new DbOp();
        
        try {
            // 查询书籍信息
            String sqlBook = "SELECT price, stock FROM book WHERE id = '" + bookId + "'";
            ResultSet rsBook = db.query(sqlBook);
            
            if (rsBook.next()) {
                float price = rsBook.getFloat("price");
                int stock = rsBook.getInt("stock");
                
                // 检查库存是否足够
                if (stock >= quantity) {
                    // 计算总价格
                    float totalPrice = price * quantity;
                    
                    // 这里简化处理，假设顾客资金足够，实际项目中应该查询顾客资金信息
                    // 这里直接返回true，表示可以购买
                    canBuy = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("检查购买条件失败: " + e.getMessage());
        } finally {
            db.close();
        }
        
        return canBuy;
    }
}