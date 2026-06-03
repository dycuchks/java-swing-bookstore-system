package MainPro;

import PublicModule.GlobalVar;
import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

/**
 * 登录模块
 * 实现用户登录功能，验证用户名和密码，区分管理员和普通用户
 */
public class Login extends JFrame implements ActionListener {
    // 定义界面组件
    JLabel jl1, jl2; // 用户名和密码标签
    JTextField jtf1; // 用户名输入框
    JPasswordField jpf1; // 密码输入框
    JButton jb1, jb2; // 登录和取消按钮
    JPanel jp1, jp2, jp3; // 面板，用于布局
    
    /**
     * 构造方法，初始化登录界面
     */
    public Login() {
        // 创建组件
        jl1 = new JLabel("用户名");
        jl2 = new JLabel("密码");
        jtf1 = new JTextField(15);
        jpf1 = new JPasswordField(15);
        jb1 = new JButton("登录");
        jb2 = new JButton("取消");
        
        // 注册监听
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 设置密码框可以显示明文
        jpf1.setEchoChar('*');
        
        // 创建面板
        jp1 = new JPanel();
        jp2 = new JPanel();
        jp3 = new JPanel();
        
        // 添加组件到面板
        jp1.add(jl1);
        jp1.add(jtf1);
        jp2.add(jl2);
        jp2.add(jpf1);
        jp3.add(jb1);
        jp3.add(jb2);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(3, 1));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        
        // 设置窗口属性
        this.setTitle("书店购物系统 - 登录");
        this.setSize(350, 200);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
    }
    
    /**
     * 事件处理方法
     * @param e 动作事件对象
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是登录按钮
        if (e.getSource() == jb1) {
            String username = jtf1.getText().trim();
            String password = new String(jpf1.getPassword()).trim();
            
            // 非空验证
            if (username.equals("") || password.equals("")) {
                JOptionPane.showMessageDialog(this, "用户名或密码不能为空！");
                return;
            }
            
            // 数据库验证
            DbOp db = new DbOp();
            try {
                // 检查数据库连接是否正常
                if (!db.isConnected()) {
                    JOptionPane.showMessageDialog(this, "数据库连接失败，请检查数据库配置和服务状态！");
                    return;
                }
                
                // 执行查询
                String sql = "SELECT * FROM sell WHERE usemname = '" + username + "' AND password = '" + password + "'";
                ResultSet rs = db.query(sql);
                
                if (rs.next()) {
                    // 登录成功
                    GlobalVar.currentUserName = username;
                    GlobalVar.isAdmin = rs.getString("Is_admin");
                    
                    JOptionPane.showMessageDialog(this, "登录成功！");
                    this.dispose();
                    new ShowMain(); // 打开主界面
                } else {
                    // 登录失败
                    JOptionPane.showMessageDialog(this, "用户名或密码错误！");
                }
            } catch (SQLException ex) {
                System.err.println("登录失败：" + ex.getMessage());
                JOptionPane.showMessageDialog(this, "登录失败：" + ex.getMessage());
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
    
    /**
     * 主方法，程序入口
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        new Login();
    }
}