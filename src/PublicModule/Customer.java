package PublicModule;

/**
 * 顾客实体类
 * 用于封装顾客的所有属性和行为
 * 对应数据库中的customer表
 */
public class Customer {
    /**
     * 顾客编号
     * 顾客的唯一标识符，用于区分不同顾客
     */
    private String id;
    
    /**
     * 顾客姓名
     * 顾客的真实姓名
     */
    private String buyername;
    
    /**
     * 顾客类型
     * 顾客的分类，如普通顾客、VIP顾客等
     */
    private String buyertype;
    
    /**
     * 顾客性别
     * 顾客的性别，如男、女
     */
    private String sex;
    
    /**
     * 最大可购买数
     * 顾客一次购买的最大书籍数量，用于控制销售
     */
    private int max_num;
    
    /**
     * 无参构造方法
     * 用于创建空的顾客对象
     */
    public Customer() {
    }
    
    /**
     * 有参构造方法
     * 用于创建完整的顾客对象
     * @param id 顾客编号
     * @param buyername 顾客姓名
     * @param buyertype 顾客类型
     * @param sex 顾客性别
     * @param max_num 最大可购买数
     */
    public Customer(String id, String buyername, String buyertype, 
                   String sex, int max_num) {
        this.id = id;
        this.buyername = buyername;
        this.buyertype = buyertype;
        this.sex = sex;
        this.max_num = max_num;
    }
    
    /**
     * 获取顾客编号
     * @return 顾客编号
     */
    public String getId() {
        return id;
    }
    
    /**
     * 设置顾客编号
     * @param id 顾客编号
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * 获取顾客姓名
     * @return 顾客姓名
     */
    public String getBuyername() {
        return buyername;
    }
    
    /**
     * 设置顾客姓名
     * @param buyername 顾客姓名
     */
    public void setBuyername(String buyername) {
        this.buyername = buyername;
    }
    
    /**
     * 获取顾客类型
     * @return 顾客类型
     */
    public String getBuyertype() {
        return buyertype;
    }
    
    /**
     * 设置顾客类型
     * @param buyertype 顾客类型
     */
    public void setBuyertype(String buyertype) {
        this.buyertype = buyertype;
    }
    
    /**
     * 获取顾客性别
     * @return 顾客性别
     */
    public String getSex() {
        return sex;
    }
    
    /**
     * 设置顾客性别
     * @param sex 顾客性别
     */
    public void setSex(String sex) {
        this.sex = sex;
    }
    
    /**
     * 获取最大可购买数
     * @return 最大可购买数
     */
    public int getMax_num() {
        return max_num;
    }
    
    /**
     * 设置最大可购买数
     * @param max_num 最大可购买数
     */
    public void setMax_num(int max_num) {
        this.max_num = max_num;
    }
}