package MainPro;

import PublicModule.DbOp;
import PublicModule.BookSelect;
import PublicModule.Book;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.*;

public class BookDelete extends JFrame implements ActionListener {
    // 定义组件
    JLabel jl1, jl2, jl3, jl4, jl5, jl6, jl7, jl8;
    JTextField jtf1, jtf2, jtf4, jtf5, jtf6, jtf7, jtf8, jtf9;
    JComboBox<String> jcb3;
    JButton jb1, jb2, jb3;
    JPanel jp1, jp2, jp3, jp4, jp5, jp6;
    
    // 构造方法
    public BookDelete() {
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
        jtf2_1.setEditable(false);
        jtf2 = new JTextField(15);
        jtf2.setEditable(false);
        // 图书类别使用下拉菜单
        String[] bookTypes = {"科技", "社科", "文学", "艺术", "教育", "少儿", "经管", "生活", "医学", "其他"};
        jcb3 = new JComboBox<>(bookTypes);
        jcb3.setEnabled(false);
        jtf4 = new JTextField(15);
        jtf4.setEditable(false);
        jtf5 = new JTextField(15);
        jtf5.setEditable(false);
        jtf6 = new JTextField(15);
        jtf6.setEditable(false);
        jtf7 = new JTextField(10);
        jtf7.setEditable(false);
        jtf8 = new JTextField(10);
        jtf8.setEditable(false);
        jtf9 = new JTextField(10);
        jtf9.setEditable(false);
        
        jb2 = new JButton("删除");
        jb3 = new JButton("关闭");
        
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
        this.setTitle("删除图书");
        this.setSize(600, 300);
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
                JOptionPane.showMessageDialog(this, "图书编号不能为空！");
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
                
                // 启用删除按钮
                jb2.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, "未找到该图书信息！");
                // 清空文本框
                clearTextFields();
                jb2.setEnabled(false);
            }
        }
        // 如果是删除按钮
        else if (e.getSource() == jb2) {
            String id = jtf1.getText().trim();
            
            // 确认删除
            int result = JOptionPane.showConfirmDialog(this, "确定要删除该图书信息吗？", "提示", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                // 数据库操作
                DbOp db = new DbOp();
                try {
                    String sql = "DELETE FROM book WHERE id = '" + id + "'";
                    int count = db.update(sql);
                    
                    if (count > 0) {
                        JOptionPane.showMessageDialog(this, "删除成功！");
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "删除失败！");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                } finally {
                    db.close();
                }
            }
        }
        // 如果是关闭按钮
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
        new BookDelete();
    }
}