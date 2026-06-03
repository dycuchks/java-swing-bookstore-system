package MainPro;

import PublicModule.DbOp;
import PublicModule.CustomerSelect;
import PublicModule.Customer;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class CustomerDelete extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3, jl4, jl5;
    JTextField jtf1, jtf2, jtf3, jtf4, jtf5;
    JButton jb1, jb2, jb3;
    JPanel jp1, jp2, jp3, jp4, jp5, jp6;
    
    // 构造方法
    public CustomerDelete() {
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
        
        // 设置只读
        jtf2.setEditable(false);
        jtf3.setEditable(false);
        jtf4.setEditable(false);
        jtf5.setEditable(false);
        
        jb1 = new JButton("查询");
        jb2 = new JButton("删除");
        jb3 = new JButton("取消");
        
        // 初始禁用删除按钮
        jb2.setEnabled(false);
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        jb3.addActionListener(this);
        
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
        jp1.add(jb1);
        jp2.add(jl2);
        jp2.add(jtf2);
        jp3.add(jl3);
        jp3.add(jtf3);
        jp4.add(jl4);
        jp4.add(jtf4);
        jp5.add(jl5);
        jp5.add(jtf5);
        jp6.add(jb2);
        jp6.add(jb3);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(6, 1));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        this.add(jp4);
        this.add(jp5);
        this.add(jp6);
        
        // 设置窗口属性
        this.setTitle("删除顾客信息");
        this.setSize(400, 350);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是查询按钮
        if (e.getSource() == jb1) {
            String id = jtf1.getText().trim();
            if (id.equals("")) {
                JOptionPane.showMessageDialog(this, "顾客编号不能为空！");
                return;
            }
            
            // 查询顾客信息
            CustomerSelect customerSelect = new CustomerSelect();
            Customer customer = customerSelect.selectByCustomerId(id);
            
            if (customer != null) {
                // 填充数据到文本框
                jtf2.setText(customer.getBuyername());
                jtf3.setText(customer.getBuyertype());
                jtf4.setText(customer.getSex());
                jtf5.setText(String.valueOf(customer.getMax_num()));
                
                // 启用删除按钮
                jb2.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "未找到该顾客信息！");
                // 清空文本框
                clearTextFields();
                jb2.setEnabled(false);
            }
        }
        // 如果是删除按钮
        else if (e.getSource() == jb2) {
            String id = jtf1.getText().trim();
            
            // 数据库操作
            DbOp db = new DbOp();
            try {
                // 1. 检查是否有相关的购买记录
                String checkSql = "SELECT COUNT(*) FROM buy WHERE buyer_id = '" + id + "'";
                java.sql.ResultSet rs = db.query(checkSql);
                int buyCount = 0;
                if (rs.next()) {
                    buyCount = rs.getInt(1);
                }
                rs.close();
                
                // 2. 根据是否有购买记录，显示不同的确认对话框
                int confirmResult;
                boolean cascadeDelete = false;
                
                if (buyCount > 0) {
                    // 有购买记录，询问是否级联删除
                    String message = "该顾客有" + buyCount + "条购买记录。\n" +
                                     "选择'是'将同时删除该顾客及其所有购买记录。\n" +
                                     "选择'否'将只删除顾客信息，但保留购买记录（可能导致数据不一致）。\n" +
                                     "选择'取消'将放弃删除操作。";
                    confirmResult = JOptionPane.showConfirmDialog(this, message, "确认删除", 
                                                                 JOptionPane.YES_NO_CANCEL_OPTION, 
                                                                 JOptionPane.WARNING_MESSAGE);
                    
                    if (confirmResult == JOptionPane.CANCEL_OPTION) {
                        return; // 用户取消了删除操作
                    } else if (confirmResult == JOptionPane.YES_OPTION) {
                        cascadeDelete = true; // 用户选择了级联删除
                    }
                    // 否则（NO_OPTION），用户选择了只删除顾客，不删除购买记录
                } else {
                    // 没有购买记录，直接确认删除
                    confirmResult = JOptionPane.showConfirmDialog(this, "确定要删除该顾客信息吗？", "提示", 
                                                                 JOptionPane.YES_NO_OPTION);
                    if (confirmResult != JOptionPane.YES_OPTION) {
                        return; // 用户取消了删除操作
                    }
                }
                
                // 3. 执行删除操作
                if (cascadeDelete) {
                    // 先删除购买记录，再删除顾客
                    String deleteBuySql = "DELETE FROM buy WHERE buyer_id = '" + id + "'";
                    db.update(deleteBuySql);
                }
                
                // 删除顾客信息
                String deleteCustomerSql = "DELETE FROM customer WHERE id = '" + id + "'";
                int count = db.update(deleteCustomerSql);
                
                if (count > 0) {
                    JOptionPane.showMessageDialog(this, "删除成功！");
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败！未找到该顾客信息。");
                }
            } catch (SQLException ex) {
                // 处理外键约束错误
                if (ex.getMessage().contains("foreign key constraint")) {
                    JOptionPane.showMessageDialog(this, "删除失败！该顾客有相关的购买记录，无法直接删除。\n请先处理相关购买记录。");
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败！错误信息：" + ex.getMessage());
                }
                ex.printStackTrace();
            } finally {
                db.close();
            }
        }
        // 如果是取消按钮
        else if (e.getSource() == jb3) {
            this.dispose();
        }
    }
    
    // 清空文本框
    private void clearTextFields() {
        jtf2.setText("");
        jtf3.setText("");
        jtf4.setText("");
        jtf5.setText("");
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new CustomerDelete();
    }
}