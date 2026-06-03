package PublicModule;

import java.util.Date;

/**
 * 书籍实体类
 * 用于封装书籍的所有属性和行为
 * 对应数据库中的book表
 */
public class Book {
    /**
     * 书籍编号
     * 书籍的唯一标识符，用于区分不同书籍
     */
    private String id;
    
    /**
     * 书籍名称
     * 书籍的名称
     */
    private String bookname;
    
    /**
     * 书籍类别
     * 书籍的分类，如科技、社科、文学等
     */
    private String booktype;
    
    /**
     * 书籍作者
     * 书籍的作者
     */
    private String author;
    
    /**
     * 译者
     * 翻译书籍的译者，原版书籍可为空
     */
    private String translator;
    
    /**
     * 出版社
     * 出版书籍的出版社
     */
    private String publisher;
    
    /**
     * 出版时间
     * 书籍的出版日期
     */
    private Date publish_time;
    
    /**
     * 定价
     * 书籍的销售价格
     */
    private float price;
    
    /**
     * 库存数量
     * 书籍的当前库存数量，用于控制销售
     */
    private int stock;
    
    /**
     * 无参构造方法
     * 用于创建空的书籍对象
     */
    public Book() {
    }
    
    /**
     * 有参构造方法
     * 用于创建完整的书籍对象
     * @param id 书籍编号
     * @param bookname 书籍名称
     * @param booktype 书籍类别
     * @param author 书籍作者
     * @param translator 译者
     * @param publisher 出版社
     * @param publish_time 出版时间
     * @param price 定价
     * @param stock 库存数量
     */
    public Book(String id, String bookname, String booktype, String author, 
               String translator, String publisher, Date publish_time, 
               float price, int stock) {
        this.id = id;
        this.bookname = bookname;
        this.booktype = booktype;
        this.author = author;
        this.translator = translator;
        this.publisher = publisher;
        this.publish_time = publish_time;
        this.price = price;
        this.stock = stock;
    }
    
    /**
     * 获取书籍编号
     * @return 书籍编号
     */
    public String getId() {
        return id;
    }
    
    /**
     * 设置书籍编号
     * @param id 书籍编号
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * 获取书籍名称
     * @return 书籍名称
     */
    public String getBookname() {
        return bookname;
    }
    
    /**
     * 设置书籍名称
     * @param bookname 书籍名称
     */
    public void setBookname(String bookname) {
        this.bookname = bookname;
    }
    
    /**
     * 获取书籍类别
     * @return 书籍类别
     */
    public String getBooktype() {
        return booktype;
    }
    
    /**
     * 设置书籍类别
     * @param booktype 书籍类别
     */
    public void setBooktype(String booktype) {
        this.booktype = booktype;
    }
    
    /**
     * 获取书籍作者
     * @return 书籍作者
     */
    public String getAuthor() {
        return author;
    }
    
    /**
     * 设置书籍作者
     * @param author 书籍作者
     */
    public void setAuthor(String author) {
        this.author = author;
    }
    
    /**
     * 获取译者
     * @return 译者
     */
    public String getTranslator() {
        return translator;
    }
    
    /**
     * 设置译者
     * @param translator 译者
     */
    public void setTranslator(String translator) {
        this.translator = translator;
    }
    
    /**
     * 获取出版社
     * @return 出版社
     */
    public String getPublisher() {
        return publisher;
    }
    
    /**
     * 设置出版社
     * @param publisher 出版社
     */
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    /**
     * 获取出版时间
     * @return 出版时间
     */
    public Date getPublish_time() {
        return publish_time;
    }
    
    /**
     * 设置出版时间
     * @param publish_time 出版时间
     */
    public void setPublish_time(Date publish_time) {
        this.publish_time = publish_time;
    }
    
    /**
     * 获取定价
     * @return 定价
     */
    public float getPrice() {
        return price;
    }
    
    /**
     * 设置定价
     * @param price 定价
     */
    public void setPrice(float price) {
        this.price = price;
    }
    
    /**
     * 获取库存数量
     * @return 库存数量
     */
    public int getStock() {
        return stock;
    }
    
    /**
     * 设置库存数量
     * @param stock 库存数量
     */
    public void setStock(int stock) {
        this.stock = stock;
    }
}