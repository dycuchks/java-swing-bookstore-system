package MainPro;

import PublicModule.DbOp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.swing.*;

/**
 * 添加图书界面
 * 用于录入新的图书信息到系统中
 * 实现了图书信息的添加、验证和保存功能
 */
public class BookAdd extends JFrame implements ActionListener {
    // 定义界面组件
    private JLabel jl1, jl2, jl3, jl4, jl5, jl6, jl7, jl8; // 标签组件
    private JTextField jtf1, jtf2, jtf4, jtf5, jtf6, jtf7, jtf8, jtf9; // 文本输入框
    private JComboBox<String> jcb3; // 图书类别下拉菜单
    private JButton jb1, jb2; // 保存和关闭按钮
    private JPanel jp1, jp2, jp3, jp4, jp5, jp6; // 面板，用于布局
    
    /**
     * 构造方法
     * 初始化添加图书界面的所有组件和布局
     */
    public BookAdd() {
        // 创建界面组件
        jl1 = new JLabel("图书编号"); // 图书编号标签
        jl2 = new JLabel("图书名称"); // 图书名称标签
        jl3 = new JLabel("图书类别"); // 图书类别标签
        jl4 = new JLabel("作者"); // 作者标签
        jl5 = new JLabel("译者"); // 译者标签
        jl6 = new JLabel("出版社"); // 出版社标签
        jl7 = new JLabel("出版时间"); // 出版时间标签
        jl8 = new JLabel("定价"); // 定价标签
        JLabel jl9 = new JLabel("库存数量"); // 库存数量标签
        
        // 创建输入组件
        jtf1 = new JTextField(10); // 图书编号输入框
        jtf2 = new JTextField(15); // 图书名称输入框
        
        // 图书类别使用下拉菜单，提供常用类别选项
        String[] bookTypes = {"科技", "社科", "文学", "艺术", "教育", "少儿", "经管", "生活", "医学", "其他"};
        jcb3 = new JComboBox<>(bookTypes); // 图书类别下拉菜单
        
        jtf4 = new JTextField(15); // 作者输入框
        jtf5 = new JTextField(15); // 译者输入框
        jtf6 = new JTextField(15); // 出版社输入框
        jtf7 = new JTextField(10); // 出版时间输入框
        jtf8 = new JTextField(10); // 定价输入框
        jtf9 = new JTextField(10); // 库存数量输入框
        
        // 创建按钮组件
        jb1 = new JButton("保存"); // 保存按钮
        jb2 = new JButton("关闭"); // 关闭按钮
        
        // 注册事件监听器，处理按钮点击事件
        jb1.addActionListener(this);
        jb2.addActionListener(this);
        
        // 创建面板，用于布局组件
        jp1 = new JPanel(); // 第一行面板：图书编号和名称
        jp2 = new JPanel(); // 第二行面板：图书类别和作者
        jp3 = new JPanel(); // 第三行面板：译者和出版社
        jp4 = new JPanel(); // 第四行面板：出版时间和定价
        jp5 = new JPanel(); // 第五行面板：库存数量
        jp6 = new JPanel(); // 第六行面板：按钮
        
        // 设置面板布局，使用流式布局，方便组件排列
        jp1.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10)); // 左对齐，组件间距20，行间距10
        jp2.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp3.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp4.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp5.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp6.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); // 居中对齐
        
        // 将组件添加到对应的面板中
        // 第一行：图书编号和名称
        jp1.add(jl1);
        jp1.add(jtf1);
        jp1.add(jl2);
        jp1.add(jtf2);
        
        // 第二行：图书类别和作者
        jp2.add(jl3);
        jp2.add(jcb3);
        jp2.add(jl4);
        jp2.add(jtf4);
        
        // 第三行：译者和出版社
        jp3.add(jl5);
        jp3.add(jtf5);
        jp3.add(jl6);
        jp3.add(jtf6);
        
        // 第四行：出版时间和定价
        jp4.add(jl7);
        jp4.add(jtf7);
        jp4.add(jl8);
        jp4.add(jtf8);
        
        // 第五行：库存数量
        jp5.add(jl9);
        jp5.add(jtf9);
        
        // 第六行：按钮
        jp6.add(jb1);
        jp6.add(jb2);
        
        // 设置窗口布局，使用网格布局，将面板垂直排列
        this.setLayout(new GridLayout(6, 1, 5, 5)); // 6行1列，垂直间距5
        this.add(jp1); // 添加第一行面板
        this.add(jp2); // 添加第二行面板
        this.add(jp3); // 添加第三行面板
        this.add(jp4); // 添加第四行面板
        this.add(jp5); // 添加第五行面板
        this.add(jp6); // 添加第六行面板
        
        // 设置窗口基本属性
        this.setTitle("添加图书"); // 设置窗口标题
        this.setSize(600, 300); // 设置窗口大小
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // 设置关闭操作
        this.setLocationRelativeTo(null); // 居中显示
        this.setResizable(false); // 禁止调整大小
        this.setVisible(true); // 显示窗口
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是保存按钮
        if (e.getSource() == jb1) {
            // 获取输入值
            String id = jtf1.getText().trim();
            String bookname = jtf2.getText().trim();
            String booktype = (String) jcb3.getSelectedItem();
            String author = jtf4.getText().trim();
            String translator = jtf5.getText().trim();
            String publisher = jtf6.getText().trim();
            String publish_time = jtf7.getText().trim();
            String price = jtf8.getText().trim();
            String stock = jtf9.getText().trim();
            
            // 非空验证
            if (id.equals("")) {
                JOptionPane.showMessageDialog(this, "书籍编号不能为空！");
                return;
            }
            
            // 验证书籍编号是否唯一
            DbOp db1 = new DbOp();
            try {
                String sql1 = "SELECT * FROM book WHERE id = '" + id + "'";
                ResultSet rs = db1.query(sql1);
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "书籍编号已存在！");
                    return;
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            } finally {
                db1.close();
            }
            
            // 验证出版时间格式
            if (!publish_time.equals("")) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
                try {
                    sdf.parse(publish_time);
                } catch (ParseException ex) {
                    JOptionPane.showMessageDialog(this, "出版时间格式不正确！");
                    return;
                }
            }
            
            // 验证定价和库存数量是否为数字
            if (!price.equals("")) {
                try {
                    Float.parseFloat(price);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "定价必须为有效数字！");
                    return;
                }
            }
            
            if (!stock.equals("")) {
                try {
                    Integer.parseInt(stock);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "库存数量必须为有效数字！");
                    return;
                }
            }
            
            // 数据库操作
            DbOp db = new DbOp();
            try {
                // 处理出版时间，确保格式正确
                String publishTimeSql = "NULL";
                if (!publish_time.equals("")) {
                    // 将yyyy-MM格式转换为yyyy-MM-dd格式
                    publishTimeSql = "'" + publish_time + "-01'";
                }
                
                // 构建SQL语句
                String sql = "INSERT INTO book (id, bookname, booktype, author, translator, publisher, publish_time, price, stock) VALUES (";
                sql += "'" + id + "',";
                sql += "'" + bookname + "',";
                sql += "'" + booktype + "',";
                sql += "'" + author + "',";
                sql += "'" + translator + "',";
                sql += "'" + publisher + "',";
                sql += publishTimeSql + ",";
                sql += (price.equals("") ? "28," : price + ",");
                sql += (stock.equals("") ? "1" : stock) + ")";
                
                System.out.println("执行的SQL语句：" + sql);
                int result = db.update(sql);
                
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "保存成功！");
                    // 清空文本框
                    jtf1.setText("");
                    jtf2.setText("");
                    jcb3.setSelectedIndex(0);
                    jtf4.setText("");
                    jtf5.setText("");
                    jtf6.setText("");
                    jtf7.setText("");
                    jtf8.setText("");
                    jtf9.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "保存失败！");
                }
            } catch (SQLException ex) {
                System.err.println("SQL执行失败：" + ex.getMessage());
                JOptionPane.showMessageDialog(this, "保存失败！错误信息：" + ex.getMessage());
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
        new BookAdd();
    }
}