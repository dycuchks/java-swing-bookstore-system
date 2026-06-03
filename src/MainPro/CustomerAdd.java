package MainPro;

import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class CustomerAdd extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3, jl4, jl5;
    JTextField jtf1, jtf2, jtf3, jtf4, jtf5;
    JButton jb1, jb2;
    JPanel jp1, jp2, jp3, jp4, jp5, jp6;
    
    // 构造方法
    public CustomerAdd() {
        // 创建组件
        jl1 = new JLabel("顾客编号");
        jl2 = new JLabel("顾客姓名");
        jl3 = new JLabel("顾客类型");
        jl4 = new JLabel("性别");
        jl5 = new JLabel("最大可购买数");
        
        jtf1 = new JTextField(15);
        jtf2 = new JTextField(15);
        jtf3 = new JTextField(15);
        jtf4 = new JTextField(15);
        jtf5 = new JTextField(15);
        
        jb1 = new JButton("保存");
        jb2 = new JButton("取消");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 创建面板
        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();
        jp4 = new JPanel();
        jp5 = new JPanel();
        jp6 = new JPanel();
        
        // 添加组件到面板
        jp1.add(jl1);
        jp1.add(jtf1);
        jp2.add(jl2);
        jp2.add(jtf2);
        jp3.add(jl3);
        jp3.add(jtf3);
        jp4.add(jl4);
        jp4.add(jtf4);
        jp5.add(jl5);
        jp5.add(jtf5);
        jp6.add(jb1);
        jp6.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(6, 1));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        this.add(jp4);
        this.add(jp5);
        this.add(jp6);
        
        // 设置窗口属性
        this.setTitle("录入顾客信息");
        this.setSize(400, 350);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是保存按钮
        if (e.getSource() == jb1) {
            // 获取输入值
            String id = jtf1.getText().trim();
            String buyername = jtf2.getText().trim();
            String buyertype = jtf3.getText().trim();
            String sex = jtf4.getText().trim();
            String max_num = jtf5.getText().trim();
            
            // 非空验证
            if (id.equals("")) {
                JOptionPane.showMessageDialog(this, "顾客编号不能为空！");
                return;
            }
            
            // 验证顾客编号是否唯一
            DbOp db1 = new DbOp();
            try {
                String sql1 = "SELECT * FROM customer WHERE id = '" + id + "'";
                ResultSet rs = db1.query(sql1);
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "顾客编号已存在！");
                    return;
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                db1.close();
            }
            
            // 验证最大可购买数是否为数字
            if (!max_num.equals("")) {
                try {
                    Integer.parseInt(max_num);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "最大可购买数必须为有效数字！");
                    return;
                }
            }
            
            // 数据库操作
            DbOp db = new DbOp();
            try {
                // 构建SQL语句
                String sql = "INSERT INTO customer (id, buyername, buyertype, sex, max_num) VALUES (";
                sql += "'" + id + "',";
                sql += "'" + buyername + "',";
                sql += "'" + buyertype + "',";
                sql += "'" + sex + "',";
                sql += (max_num.equals("") ? "NULL" : max_num) + ")";
                
                int result = db.update(sql);
                
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "保存成功！");
                    // 清空文本框
                    jtf1.setText("");
                    jtf2.setText("");
                    jtf3.setText("");
                    jtf4.setText("");
                    jtf5.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "保存失败！");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                db.close();
            }
        }
        // 如果是取消按钮
        else if (e.getSource() == jb2) {
            this.dispose();
        }
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new CustomerAdd();
    }
}