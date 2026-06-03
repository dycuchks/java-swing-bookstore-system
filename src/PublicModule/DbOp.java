package PublicModule;

import java.sql.*;

/**
 * 数据库操作类
 * 封装了JDBC连接MySQL的所有操作，包括连接管理、查询、更新等
 */
public class DbOp {
    private Connection conn = null;
    private Statement stmt = null;
    private PreparedStatement pstmt = null;
    private ResultSet rs = null;
    
    // 数据库连接参数
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/booksql?serverTimezone=UTC&useUnicode=true&characterEncoding=utf-8&useSSL=false";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";
    
    // 构造方法，用于创建数据库连接
    public DbOp() {
        System.out.println("开始初始化数据库连接...");
        
        try {
            // 加载驱动
            System.out.println("正在加载MySQL驱动：" + DRIVER);
            Class.forName(DRIVER);
            System.out.println("MySQL驱动加载成功！");
            
            // 建立连接
            System.out.println("正在连接数据库：" + URL);
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("数据库连接成功！");
            
            // 创建Statement对象
            stmt = conn.createStatement();
            System.out.println("Statement对象创建成功！");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL驱动加载失败：" + e.getMessage());
            System.err.println("请确保已将MySQL驱动JAR包添加到项目构建路径中！");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("数据库连接失败：" + e.getMessage());
            System.err.println("请检查数据库连接参数是否正确，MySQL服务是否已启动！");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("数据库初始化失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 查询数据
    public ResultSet query(String sql) throws SQLException {
        System.out.println("执行查询SQL：" + sql);
        
        // 检查Statement对象是否初始化
        if (stmt == null) {
            System.err.println("Statement对象未初始化！");
            
            // 尝试重新初始化连接
            if (conn == null || conn.isClosed()) {
                System.err.println("数据库连接已关闭，尝试重新连接...");
                // 重新初始化连接
                this.close();
                this.initConnection();
            }
            
            if (stmt == null) {
                throw new SQLException("无法执行SQL，Statement对象未初始化！");
            }
        }
        
        rs = stmt.executeQuery(sql);
        return rs;
    }
    
    // 更新数据（包括插入、更新、删除）
    public int update(String sql) throws SQLException {
        System.out.println("执行更新SQL：" + sql);
        
        // 检查Statement对象是否初始化
        if (stmt == null) {
            System.err.println("Statement对象未初始化！");
            
            // 尝试重新初始化连接
            if (conn == null || conn.isClosed()) {
                System.err.println("数据库连接已关闭，尝试重新连接...");
                // 重新初始化连接
                this.close();
                this.initConnection();
            }
            
            if (stmt == null) {
                throw new SQLException("无法执行SQL，Statement对象未初始化！");
            }
        }
        
        int result = stmt.executeUpdate(sql);
        System.out.println("更新成功，影响行数：" + result);
        return result;
    }
    
    // 关闭数据库连接
    public void close() {
        System.out.println("开始关闭数据库连接...");
        
        try {
            if (rs != null) {
                rs.close();
                System.out.println("结果集已关闭");
            }
            if (stmt != null) {
                stmt.close();
                System.out.println("Statement已关闭");
            }
            if (pstmt != null) {
                pstmt.close();
                System.out.println("PreparedStatement已关闭");
            }
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("数据库连接已关闭");
            }
        } catch (SQLException e) {
            System.err.println("关闭数据库连接失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 获取数据库连接
    public Connection getConnection() {
        return conn;
    }
    
    // 重新初始化数据库连接
    private void initConnection() {
        System.out.println("重新初始化数据库连接...");
        
        try {
            // 加载驱动
            Class.forName(DRIVER);
            // 建立连接
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            // 创建Statement对象
            stmt = conn.createStatement();
            System.out.println("数据库连接重新初始化成功！");
        } catch (Exception e) {
            System.err.println("数据库连接重新初始化失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 检查数据库连接是否正常
    public boolean isConnected() {
        try {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}