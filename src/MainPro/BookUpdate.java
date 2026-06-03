package MainPro;

import PublicModule.DbOp;
import PublicModule.BookSelect;
import PublicModule.Book;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class BookUpdate extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3, jl4, jl5, jl6, jl7, jl8;
    JTextField jtf1, jtf2, jtf4, jtf5, jtf6, jtf7, jtf8, jtf9;
    JComboBox<String> jcb3;
    JButton jb1, jb2, jb3;
    JPanel jp1, jp2, jp3, jp4, jp5, jp6;
    
    // 构造方法
    public BookUpdate() {
        // 创建组件
        jl1 = new JLabel("图书编号");
        jl2 = new JLabel("图书编号");
        jl3 = new JLabel("图书名称");
        JLabel jl4_1 = new JLabel("图书类别");
        jl4 = new JLabel("作者");
        jl5 = new JLabel("译者");
        jl6 = new JLabel("出版社");
        jl7 = new JLabel("出版时间");
        jl8 = new JLabel("定价");
        JLabel jl9 = new JLabel("库存数量");
        
        // 查询区域
        jtf1 = new JTextField(10);
        jb1 = new JButton("查询");
        
        // 信息展示区域
        JTextField jtf2_1 = new JTextField(10);
        jtf2 = new JTextField(15);
        // 图书类别使用下拉菜单
        String[] bookTypes = {"科技", "社科", "文学", "艺术", "教育", "少儿", "经管", "生活", "医学", "其他"};
        jcb3 = new JComboBox<>(bookTypes);
        jtf4 = new JTextField(15);
        jtf5 = new JTextField(15);
        jtf6 = new JTextField(15);
        jtf7 = new JTextField(10);
        jtf8 = new JTextField(10);
        jtf9 = new JTextField(10);
        
        jb2 = new JButton("保存");
        jb3 = new JButton("关闭");
        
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
        
        // 设置面板布局
        jp1.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp2.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp3.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp4.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp5.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        jp6.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        // 添加组件到面板
        // 查询区域
        jp1.add(jl1);
        jp1.add(jtf1);
        jp1.add(jb1);
        
        // 信息展示区域
        jp2.add(jl2);
        jp2.add(jtf2_1);
        jp2.add(jl3);
        jp2.add(jtf2);
        
        jp3.add(jl4_1);
        jp3.add(jcb3);
        jp3.add(jl4);
        jp3.add(jtf4);
        
        jp4.add(jl5);
        jp4.add(jtf5);
        jp4.add(jl6);
        jp4.add(jtf6);
        
        jp5.add(jl7);
        jp5.add(jtf7);
        jp5.add(jl8);
        jp5.add(jtf8);
        jp5.add(jl9);
        jp5.add(jtf9);
        
        // 按钮区域
        jp6.add(jb2);
        jp6.add(jb3);
        
        // 设置布局，添加面板到窗口
        this.setLayout(new GridLayout(6, 1, 5, 5));
        this.add(jp1);
        this.add(jp2);
        this.add(jp3);
        this.add(jp4);
        this.add(jp5);
        this.add(jp6);
        
        // 设置窗口属性
        this.setTitle("修改图书");
        this.setSize(600, 300);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
        
        // 初始禁用修改功能
        setEditEnabled(false);
    }
    
    // 设置编辑功能是否可用
    private void setEditEnabled(boolean enabled) {
        jtf2.setEditable(enabled);
        jcb3.setEnabled(enabled);
        jtf4.setEditable(enabled);
        jtf5.setEditable(enabled);
        jtf6.setEditable(enabled);
        jtf7.setEditable(enabled);
        jtf8.setEditable(enabled);
        jtf9.setEditable(enabled);
        jb2.setEnabled(enabled);
    }
    
    // 事件处理方法
    @Override
    public void actionPerformed(ActionEvent e) {
        // 如果是查询按钮
        if (e.getSource() == jb1) {
            String id = jtf1.getText().trim();
            if (id.equals("")) {
                JOptionPane.showMessageDialog(this, "书籍编号不能为空！");
                return;
            }
            
            // 查询书籍信息
            BookSelect bookSelect = new BookSelect();
            Book book = bookSelect.selectByBookId(id);
            
            if (book != null) {
                // 填充数据到文本框
                // 获取第二个面板中的图书编号文本框
                JTextField jtf2_1 = (JTextField) jp2.getComponent(1);
                jtf2_1.setText(id);
                jtf2.setText(book.getBookname());
                // 设置下拉菜单选中项
                jcb3.setSelectedItem(book.getBooktype());
                jtf4.setText(book.getAuthor());
                jtf5.setText(book.getTranslator());
                jtf6.setText(book.getPublisher());
                
                // 格式化日期
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
                if (book.getPublish_time() != null) {
                    jtf7.setText(sdf.format(book.getPublish_time()));
                } else {
                    jtf7.setText("");
                }
                
                jtf8.setText(String.valueOf(book.getPrice()));
                jtf9.setText(String.valueOf(book.getStock()));
                
                // 启用修改功能
                setEditEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "未找到该书籍信息！");
                // 清空文本框
                clearTextFields();
                setEditEnabled(false);
            }
        }
        // 如果是保存按钮
        else if (e.getSource() == jb2) {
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
                // 构建SQL语句
                String sql = "UPDATE book SET ";
                sql += "bookname = '" + bookname + "',";
                sql += "booktype = '" + booktype + "',";
                sql += "author = '" + author + "',";
                sql += "translator = '" + translator + "',";
                sql += "publisher = '" + publisher + "',";
                
                // 处理出版时间，确保格式正确
                String publishTimeSql = "NULL,";
                if (!publish_time.equals("")) {
                    // 将yyyy-MM格式转换为yyyy-MM-dd格式
                    publishTimeSql = "'" + publish_time + "-01',";
                }
                sql += "publish_time = " + publishTimeSql;
                
                sql += "price = " + (price.equals("") ? "28" : price) + ",";
                sql += "stock = " + (stock.equals("") ? "1" : stock);
                sql += " WHERE id = '" + id + "'";
                
                System.out.println("执行的SQL语句：" + sql);
                int result = db.update(sql);
                
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "修改成功！");
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "修改失败！未找到该图书或没有进行任何修改。");
                }
            } catch (SQLException ex) {
                System.err.println("SQL执行失败：" + ex.getMessage());
                JOptionPane.showMessageDialog(this, "修改失败！错误信息：" + ex.getMessage());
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
        // 清空信息展示区域的图书编号文本框
        JTextField jtf2_1 = (JTextField) jp2.getComponent(1);
        jtf2_1.setText("");
        jtf2.setText("");
        jcb3.setSelectedIndex(0);
        jtf4.setText("");
        jtf5.setText("");
        jtf6.setText("");
        jtf7.setText("");
        jtf8.setText("");
        jtf9.setText("");
    }
    
    // 主方法，用于测试
    public static void main(String[] args) {
        new BookUpdate();
    }
}