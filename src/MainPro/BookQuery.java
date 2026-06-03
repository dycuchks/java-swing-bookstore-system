package MainPro;

import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BookQuery extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3;
    JTextField jtf1, jtf2, jtf3;
    JButton jb1, jb2;
    JTable jt;
    DefaultTableModel dtm;
    JScrollPane jsp;
    JPanel jp1, jp2, jp3;
    
    // 构造方法
    public BookQuery() {
        // 创建组件
        jl1 = new JLabel("书籍名称");
        jl2 = new JLabel("作者");
        jl3 = new JLabel("出版社");
        
        jtf1 = new JTextField(15);
        jtf2 = new JTextField(15);
        jtf3 = new JTextField(15);
        
        jb1 = new JButton("查询");
        jb2 = new JButton("重置");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 创建表格模型
        String[] columnNames = {"书籍编号", "书籍名称", "书籍类别", "作者", "译者", "出版社", "出版时间", "定价", "库存数量"};
        dtm = new DefaultTableModel(null, columnNames);
        
        // 创建表格
        jt = new JTable(dtm);
        jsp = new JScrollPane(jt);
        
        // 创建面板
        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();
        
        // 添加组件到面板
        jp1.add(jl1);
        jp1.add(jtf1);
        jp1.add(jl2);
        jp1.add(jtf2);
        jp1.add(jl3);
        jp1.add(jtf3);
        
        jp2.add(jb1);
        jp2.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new BorderLayout());
        this.add(jp1, BorderLayout.NORTH);
        this.add(jsp, BorderLayout.CENTER);
        this.add(jp2, BorderLayout.SOUTH);
        
        // 设置窗口属性
        this.setTitle("查询书籍信息");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(true);
        this.setVisible(true);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是查询按钮
        if (e.getSource() == jb1) {
            // 获取查询条件
            String bookname = jtf1.getText().trim();
            String author = jtf2.getText().trim();
            String publisher = jtf3.getText().trim();
            
            // 构建SQL语句
            String sql = "SELECT * FROM book WHERE 1=1";
            
            if (!bookname.equals("")) {
                sql += " AND bookname LIKE '%" + bookname + "%'";
            }
            
            if (!author.equals("")) {
                sql += " AND author LIKE '%" + author + "%'";
            }
            
            if (!publisher.equals("")) {
                sql += " AND publisher LIKE '%" + publisher + "%'";
            }
            
            // 执行查询
            DbOp db = new DbOp();
            try {
                ResultSet rs = db.query(sql);
                
                // 清空表格
                dtm.setRowCount(0);
                
                // 填充数据到表格
                while (rs.next()) {
                    String[] rowData = new String[9];
                    rowData[0] = rs.getString("id");
                    rowData[1] = rs.getString("bookname");
                    rowData[2] = rs.getString("booktype");
                    rowData[3] = rs.getString("author");
                    rowData[4] = rs.getString("translator");
                    rowData[5] = rs.getString("publisher");
                    rowData[6] = rs.getString("publish_time");
                    rowData[7] = String.valueOf(rs.getFloat("price"));
                    rowData[8] = String.valueOf(rs.getInt("stock"));
                    
                    dtm.addRow(rowData);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                db.close();
            }
        }
        // 如果是重置按钮
        else if (e.getSource() == jb2) {
            // 清空文本框
            jtf1.setText("");
            jtf2.setText("");
            jtf3.setText("");
            
            // 清空表格
            dtm.setRowCount(0);
        }
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new BookQuery();
    }
}