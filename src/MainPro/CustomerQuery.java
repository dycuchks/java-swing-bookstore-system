package MainPro;

import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CustomerQuery extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2;
    JTextField jtf1, jtf2;
    JButton jb1, jb2;
    JTable jt;
    DefaultTableModel dtm;
    JScrollPane jsp;
    JPanel jp1, jp2, jp3;
    
    // 构造方法
    public CustomerQuery() {
        // 创建组件
        jl1 = new JLabel("顾客姓名");
        jl2 = new JLabel("顾客类型");
        
        jtf1 = new JTextField(15);
        jtf2 = new JTextField(15);
        
        jb1 = new JButton("查询");
        jb2 = new JButton("重置");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 创建表格模型
        String[] columnNames = {"顾客编号", "顾客姓名", "顾客类型", "性别", "最大可购买数"};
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
        
        jp2.add(jb1);
        jp2.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new BorderLayout());
        this.add(jp1, BorderLayout.NORTH);
        this.add(jsp, BorderLayout.CENTER);
        this.add(jp2, BorderLayout.SOUTH);
        
        // 设置窗口属性
        this.setTitle("查询顾客信息");
        this.setSize(600, 500);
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
            String buyername = jtf1.getText().trim();
            String buyertype = jtf2.getText().trim();
            
            // 构建SQL语句
            String sql = "SELECT * FROM customer WHERE 1=1";
            
            if (!buyername.equals("")) {
                sql += " AND buyername LIKE '%" + buyername + "%'";
            }
            
            if (!buyertype.equals("")) {
                sql += " AND buyertype LIKE '%" + buyertype + "%'";
            }
            
            // 执行查询
            DbOp db = new DbOp();
            try {
                ResultSet rs = db.query(sql);
                
                // 清空表格
                dtm.setRowCount(0);
                
                // 填充数据到表格
                while (rs.next()) {
                    String[] rowData = new String[5];
                    rowData[0] = rs.getString("id");
                    rowData[1] = rs.getString("buyername");
                    rowData[2] = rs.getString("buyertype");
                    rowData[3] = rs.getString("sex");
                    rowData[4] = String.valueOf(rs.getInt("max_num"));
                    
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
            
            // 清空表格
            dtm.setRowCount(0);
        }
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new CustomerQuery();
    }
}