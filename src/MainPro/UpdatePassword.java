package MainPro;

import PublicModule.GlobalVar;
import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class UpdatePassword extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3;
    JPasswordField jpf1, jpf2, jpf3;
    JButton jb1, jb2;
    JPanel jp1, jp2, jp3, jp4;
    
    // 构造方法
    public UpdatePassword() {
        // 创建组件
        jl1 = new JLabel("原密码");
        jl2 = new JLabel("新密码");
        jl3 = new JLabel("确认新密码");
        jpf1 = new JPasswordField(15);
        jpf2 = new JPasswordField(15);
        jpf3 = new JPasswordField(15);
        jb1 = new JButton("确定");
        jb2 = new JButton("取消");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 设置密码框可以显示明文
        jpf1.setEchoChar('*');
        jpf2.setEchoChar('*');
        jpf3.setEchoChar('*');
        
        // 创建面板
        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();
        jp4 = new JPanel();
        
        // 添加组件到面板
        jp1.add(jl1);
        jp1.add(jpf1);
        jp2.add(jl2);
        jp2.add(jpf2);
        jp3.add(jl3);
        jp3.add(jpf3);
        jp4.add(jb1);
        jp4.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(4, 1));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        this.add(jp4);
        
        // 设置窗口属性
        this.setTitle("修改密码");
        this.setSize(350, 250);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是确定按钮
        if (e.getSource() == jb1) {
            String oldPwd = new String(jpf1.getPassword()).trim();
            String newPwd = new String(jpf2.getPassword()).trim();
            String confirmPwd = new String(jpf3.getPassword()).trim();
            
            // 非空验证
            if (oldPwd.equals("") || newPwd.equals("") || confirmPwd.equals("")) {
                JOptionPane.showMessageDialog(this, "密码不能为空！");
                return;
            }
            
            // 验证新密码和确认密码是否一致
            if (!newPwd.equals(confirmPwd)) {
                JOptionPane.showMessageDialog(this, "两次输入的新密码不一致！");
                return;
            }
            
            // 数据库操作
            DbOp db = new DbOp();
            try {
                // 验证原密码是否正确
                String sql1 = "SELECT * FROM sell WHERE usemname = '" + GlobalVar.currentUserName + "' AND password = '" + oldPwd + "'";
                ResultSet rs = db.query(sql1);
                
                if (rs.next()) {
                    // 原密码正确，修改密码
                    String sql2 = "UPDATE sell SET password = '" + newPwd + "' WHERE usemname = '" + GlobalVar.currentUserName + "'";
                    int result = db.update(sql2);
                    
                    if (result > 0) {
                        JOptionPane.showMessageDialog(this, "密码修改成功！");
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "密码修改失败！");
                    }
                } else {
                    // 原密码错误
                    JOptionPane.showMessageDialog(this, "原密码错误！");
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
        // 测试时使用
        GlobalVar.currentUserName = "admin";
        new UpdatePassword();
    }
}