package PublicModule;

/**
 * 全局变量类
 * 用于存储系统级别的全局变量，主要用于在不同界面之间传递数据
 * 采用静态变量的方式，方便在系统任何地方访问
 */
public class GlobalVar {
    /**
     * 当前登录用户名
     * 存储当前登录系统的用户名，用于显示和权限控制
     * 默认值为空字符串，表示未登录状态
     */
    public static String currentUserName = "";
    
    /**
     * 当前用户是否为管理员
     * 用于控制菜单权限和功能访问
     * 值为"1"表示管理员，拥有所有权限
     * 值为"0"表示普通用户，只能访问部分功能
     * 默认值为"0"，表示普通用户
     */
    public static String isAdmin = "0";
}