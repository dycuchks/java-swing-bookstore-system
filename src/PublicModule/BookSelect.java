package PublicModule;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookSelect {
    // 按书籍编号查询书籍信息
    public Book selectByBookId(String bookId) {
        Book book = null;
        DbOp db = new DbOp();
        
        try {
            String sql = "SELECT * FROM book WHERE id = '" + bookId + "'";
            ResultSet rs = db.query(sql);
            
            if (rs.next()) {
                book = new Book();
                book.setId(rs.getString("id"));
                book.setBookname(rs.getString("bookname"));
                book.setBooktype(rs.getString("booktype"));
                book.setAuthor(rs.getString("author"));
                book.setTranslator(rs.getString("translator"));
                book.setPublisher(rs.getString("publisher"));
                book.setPublish_time(rs.getDate("publish_time"));
                book.setPrice(rs.getFloat("price"));
                book.setStock(rs.getInt("stock"));
            }
        } catch (SQLException e) {
            System.out.println("查询书籍信息失败: " + e.getMessage());
        } finally {
            db.close();
        }
        
        return book;
    }
}