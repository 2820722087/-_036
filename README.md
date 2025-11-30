# 房产项目_036
开源文化期末项目
Springboot房产项目是一个提供给用户购买房产的平台
采用了SpringBoot SpringMVC Mybatis redis gava druid nginx等技术
功能：
     1.用户的登录与注册：用户注册后存入数据建库但未激活，需要用户点击springmail发送的验证码邮件进行激活
如果超过15分钟，gava cache本地缓存进行移除。登陆时使用HttpServletRequest接受参数，并对密码进行md5加密处理验证是否匹配后存入用户对象session中
     2.房产列表：通过自定义的PageParams和Pagedata实现分页的逻辑，其中热门房产是通过Jedis客户端操作Redis，用有序集合ZSET储存热门房产，热门推荐使用redis的zincrby实现点击量递增并返回前10位，在空值的处理上使用guava的使用Guava的Strings.isNullOrEmpty()进行字符串判空
     3.房产详情：首先查询房屋基本信息，并关联用户，记录热门点击，并判断是否是经纪人房源，如果是查询经纪人详情并且可以留言，其中房屋图片展示使用动态拼接图片url前缀，使用Stream API高效处理集合。
     4.房屋的添加：首先通过toAdd预加载城市与社区后设置为上架状态，调用事务性添加服务，图片使用guava.joiner实现多文件路劲拼接，通过onInsert动态设置属性，sql语句里用 useGeneratedKeys="true"实现主键自增
     5.房屋的评分：算法上首次评分直接采用新评分，后续评分取新旧评分的平均值，使用Math.min确保不超过5分上限，onUpdate方法自动设置更新时间戳
     6.房屋的收藏：收藏：检查是否已存在收藏关系，不存在则创建BOOKMARK类型关联，收藏列表：设置查询条件: 当前用户 + 收藏状态，复用分页查询逻辑。
