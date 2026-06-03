package MainPro;

import PublicModule.DbOp;
import PublicModule.IfBuy;
import PublicModule.BookSelect;
import PublicModule.CustomerSelect;
import PublicModule.Book;
import PublicModule.Customer;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import javax.swing.*;

public class Buy extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3;
    JTextField jtf1, jtf2, jtf3;
    JButton jb1, jb2;
    JPanel jp1, jp2, jp3, jp4;
    
    // 构造方法
    public Buy() {
        // 创建组件
        jl1 = new JLabel("书籍编号");
        jl2 = new JLabel("顾客编号");
        jl3 = new JLabel("购买数量");
        
        jtf1 = new JTextField(15);
        jtf2 = new JTextField(15);
        jtf3 = new JTextField(15);
        
        jb1 = new JButton("购买");
        jb2 = new JButton("取消");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 创建面板
        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();
        jp4 = new JPanel();
        
        // 添加组件到面板
        jp1.add(jl1);
        jp1.add(jtf1);
        jp2.add(jl2);
        jp2.add(jtf2);
        jp3.add(jl3);
        jp3.add(jtf3);
        jp4.add(jb1);
        jp4.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(4, 1));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        this.add(jp4);
        
        // 设置窗口属性
        this.setTitle("购买书籍");
        this.setSize(400, 250);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是购买按钮
        if (e.getSource() == jb1) {
            // 获取输入值
            String bookId = jtf1.getText().trim();
            String customerId = jtf2.getText().trim();
            String quantityStr = jtf3.getText().trim();
            
            // 非空验证
            if (bookId.equals("") || customerId.equals("") || quantityStr.equals("")) {
                JOptionPane.showMessageDialog(this, "书籍编号、顾客编号和购买数量不能为空！");
                return;
            }
            
            // 验证购买数量是否为数字
            int quantity;
            try {
                quantity = Integer.parseInt(quantityStr);
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "购买数量必须为正整数！");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "购买数量必须为有效数字！");
                return;
            }
            
            // 检查书籍和顾客是否存在
            BookSelect bookSelect = new BookSelect();
            Book book = bookSelect.selectByBookId(bookId);
            
            if (book == null) {
                JOptionPane.showMessageDialog(this, "未找到该书籍！");
                return;
            }
            
            CustomerSelect customerSelect = new CustomerSelect();
            Customer customer = customerSelect.selectByCustomerId(customerId);
            
            if (customer == null) {
                JOptionPane.showMessageDialog(this, "未找到该顾客！");
                return;
            }
            
            // 检查库存是否足够
            if (book.getStock() < quantity) {
                JOptionPane.showMessageDialog(this, "库存不足！当前库存：" + book.getStock());
                return;
            }
            
            // 检查购买数量是否超过最大可购买数
            if (customer.getMax_num() < quantity) {
                JOptionPane.showMessageDialog(this, "购买数量超过该顾客最大可购买数！");
                return;
            }
            
            // 检查购买条件
            IfBuy ifBuy = new IfBuy();
            boolean canBuy = ifBuy.checkFunds(customerId, bookId, quantity);
            
            if (canBuy) {
                // 执行购买操作
                DbOp db = new DbOp();
                Connection conn = null;
                PreparedStatement pstmt = null;
                
                try {
                    // 获取数据库连接
                    conn = db.getConnection();
                    // 设置事务不自动提交
                    conn.setAutoCommit(false);
                    
                    // 1. 更新书籍库存
                    String sql1 = "UPDATE book SET stock = stock - ? WHERE id = ?";
                    pstmt = conn.prepareStatement(sql1);
                    pstmt.setInt(1, quantity);
                    pstmt.setString(2, bookId);
                    pstmt.executeUpdate();
                    
                    // 2. 插入购买记录
                    String sql2 = "INSERT INTO buy (book_id, buyer_id, buy_date) VALUES (?, ?, ?)";
                    pstmt = conn.prepareStatement(sql2);
                    pstmt.setString(1, bookId);
                    pstmt.setString(2, customerId);
                    pstmt.setTimestamp(3, new Timestamp(new Date().getTime()));
                    pstmt.executeUpdate();
                    
                    // 提交事务
                    conn.commit();
                    
                    JOptionPane.showMessageDialog(this, "购买成功！");
                    this.dispose();
                } catch (SQLException ex) {
                    // 回滚事务
                    try {
                        if (conn != null) {
                            conn.rollback();
                        }
                    } catch (SQLException ex2) {
                        ex2.printStackTrace();
                    }
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "购买失败！");
                } finally {
                    try {
                        if (pstmt != null) {
                            pstmt.close();
                        }
                        if (conn != null) {
                            conn.setAutoCommit(true);
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                    db.close();
                }
            } else {
                JOptionPane.showMessageDialog(this, "购买条件不满足！");
            }
        }
        // 如果是取消按钮
        else if (e.getSource() == jb2) {
            this.dispose();
        }
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new Buy();
    }
}