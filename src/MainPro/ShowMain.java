package MainPro;

import PublicModule.GlobalVar;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ShowMain extends JFrame {
    // 定义菜单组件
    JMenuBar jmb;
    JMenu jm1, jm2, jm3, jm4, jm5;
    JMenuItem jmi1, jmi2, jmi3, jmi4, jmi5, jmi6, jmi7, jmi8, jmi9, jmi10, jmi11, jmi12;
    
    // 构造方法
    public ShowMain() {
        // 创建菜单条
        jmb = new JMenuBar();
        
        // 创建菜单
        jm1 = new JMenu("系统管理");
        jm2 = new JMenu("基础维护");
        jm3 = new JMenu("书籍管理");
        jm4 = new JMenu("顾客管理");
        jm5 = new JMenu("购书管理");
        
        // 创建菜单项
        // 系统管理菜单项
        jmi1 = new JMenuItem("修改密码");
        jmi2 = new JMenuItem("退出系统");
        
        // 书籍管理菜单项
        jmi3 = new JMenuItem("录入书籍信息");
        jmi4 = new JMenuItem("修改书籍信息");
        jmi5 = new JMenuItem("删除书籍信息");
        jmi6 = new JMenuItem("查询书籍信息");
        
        // 顾客管理菜单项
        jmi7 = new JMenuItem("录入顾客信息");
        jmi8 = new JMenuItem("修改顾客信息");
        jmi9 = new JMenuItem("删除顾客信息");
        jmi10 = new JMenuItem("查询顾客信息");
        
        // 购书管理菜单项
        jmi11 = new JMenuItem("购买书籍");
        
        // 添加菜单项到菜单
        jm1.add(jmi1);
        jm1.addSeparator();
        jm1.add(jmi2);
        
        jm3.add(jmi3);
        jm3.add(jmi4);
        jm3.add(jmi5);
        jm3.add(jmi6);
        
        jm4.add(jmi7);
        jm4.add(jmi8);
        jm4.add(jmi9);
        jm4.add(jmi10);
        
        jm5.add(jmi11);
        
        // 添加菜单到菜单条
        jmb.add(jm1);
        jmb.add(jm3);
        jmb.add(jm4);
        jmb.add(jm5);
        
        // 设置菜单条
        this.setJMenuBar(jmb);
        
        // 根据用户权限设置菜单可用性
        if (GlobalVar.isAdmin.equals("0")) {
            // 普通用户，禁用基础维护和部分管理功能
            jmi3.setEnabled(false);
            jmi4.setEnabled(false);
            jmi5.setEnabled(false);
            jmi7.setEnabled(false);
            jmi8.setEnabled(false);
            jmi9.setEnabled(false);
        }
        
        // 设置窗口属性
        this.setTitle("书店购物系统 - 主界面");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        
        // 添加事件监听器
        jmi1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new UpdatePassword();
            }
        });
        
        jmi2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(null, "确定要退出系统吗？", "提示", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        jmi3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookAdd();
            }
        });
        
        jmi4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookUpdate();
            }
        });
        
        jmi5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookDelete();
            }
        });
        
        jmi6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookQuery();
            }
        });
        
        jmi7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CustomerAdd();
            }
        });
        
        jmi8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CustomerUpdate();
            }
        });
        
        jmi9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CustomerDelete();
            }
        });
        
        jmi10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CustomerQuery();
            }
        });
        
        jmi11.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Buy();
            }
        });
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        // 测试时使用，实际运行时从Login类进入
        GlobalVar.currentUserName = "admin";
        GlobalVar.isAdmin = "1";
        new ShowMain();
    }
}