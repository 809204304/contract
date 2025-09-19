
--
-- Table structure for table `t_category`
--

DROP TABLE IF EXISTS `t_category`;

CREATE TABLE `t_category` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '名称',
  `code` varchar(100) DEFAULT NULL COMMENT '编码',
  `level` int NOT NULL COMMENT '等级',
  `parent_id` int unsigned DEFAULT NULL COMMENT '父级id',
  PRIMARY KEY (`id`)
) COMMENT='品类配置表';

--
-- Dumping data for table `t_category`
--

LOCK TABLES `t_category` WRITE;
/*!40000 ALTER TABLE `t_category` DISABLE KEYS */;
INSERT INTO `t_category` VALUES (1,'煤炭','COAL',1,0),(2,'钢材','STEEL',1,0),(3,'粮食','GRAIN',1,0),(101,'动力煤','STEAM_COAL',2,1),(102,'焦煤','COKING_COAL',2,1),(103,'焦炭','COKE',2,1);
/*!40000 ALTER TABLE `t_category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_category_dynamic_field`
--

DROP TABLE IF EXISTS `t_category_dynamic_field`;

CREATE TABLE `t_category_dynamic_field` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category_id` bigint unsigned NOT NULL COMMENT '品类ID',
  `biz_module` varchar(50) NOT NULL COMMENT '业务模块',
  `field_code` varchar(100) NOT NULL COMMENT '字段编码',
  `field_name` varchar(100) NOT NULL COMMENT '字段名称',
  `field_type` varchar(20) NOT NULL COMMENT '字段类型：text,number,date,select等',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `required` tinyint NOT NULL DEFAULT '0' COMMENT '是否必填：0-否，1-是',
  `default_value` varchar(100) DEFAULT NULL COMMENT '默认值',
  `min_value` decimal(20,6) DEFAULT NULL COMMENT '最小值，适用于数字类型',
  `max_value` decimal(20,6) DEFAULT NULL COMMENT '最大值，适用于数字类型',
  `min_length` int DEFAULT NULL COMMENT '最小长度，适用于文本类型',
  `max_length` int DEFAULT NULL COMMENT '最大长度，适用于文本类型',
  `valid_rule` varchar(200) DEFAULT NULL COMMENT '校验规则，如正则表达式或特定验证标识',
  `valid_message` varchar(200) DEFAULT NULL COMMENT '校验失败提示信息',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
)  COMMENT='品类动态字段表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `t_category_dynamic_field`
--

LOCK TABLES `t_category_dynamic_field` WRITE;
/*!40000 ALTER TABLE `t_category_dynamic_field` DISABLE KEYS */;
INSERT INTO `t_category_dynamic_field` VALUES (1010001,1,'CONTRACT','transport_mode','运输方式','TEXT',1,1,'',NULL,NULL,NULL,NULL,NULL,NULL,1,'2025-09-16 16:27:14','2025-09-18 15:48:54'),(1010002,1,'CONTRACT','origin_place','产地','TEXT',2,0,'郑州',NULL,NULL,0,10,NULL,NULL,1,'2025-09-16 16:30:09','2025-09-18 15:48:54'),(1010003,101,'CONTRACT','deposit_amount','保证金金额','NUMBER',3,0,'0',0.000000,999999.000000,NULL,NULL,NULL,NULL,1,'2025-09-16 16:30:09','2025-09-18 15:48:54'),(1010004,101,'CONTRACT','linkman_mobile','联系人电话','TEXT',4,0,'',NULL,NULL,NULL,NULL,'^1[3-9]\\d{9}$','手机号格式不正确',1,'2025-09-16 16:30:09','2025-09-18 15:48:54');
/*!40000 ALTER TABLE `t_category_dynamic_field` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `t_contract`
--

DROP TABLE IF EXISTS `t_contract`;

CREATE TABLE `t_contract` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键',
  `contract_no` varchar(50) NOT NULL COMMENT '合同编号',
  `contract_type` varchar(10) NOT NULL COMMENT '合同类型：ONLINE-在线合同，OFFLINE-线下补录',
  `first_category_id` bigint unsigned NOT NULL COMMENT '一级品类(煤炭，钢材、农产品的等)',
  `second_category_id` bigint unsigned NOT NULL COMMENT '二级品类(例如动力煤，焦炭等)',
  `status` varchar(30) NOT NULL COMMENT '合同状态',
  `buyer_uscc` varchar(50) NOT NULL COMMENT '买方企业统一社会编码',
  `buyer_name` varchar(200) NOT NULL COMMENT '买方企业名称',
  `seller_uscc` varchar(50) NOT NULL COMMENT '卖方企业统一社会编码',
  `seller_name` varchar(200) NOT NULL COMMENT '卖方企业名称',
  `sign_date` date DEFAULT NULL COMMENT '签订日期',
  `unit_price` decimal(12,2) unsigned DEFAULT NULL COMMENT '基准价格',
  `quantity` decimal(12,3) NOT NULL COMMENT '数量',
  `start_date` date DEFAULT NULL COMMENT '执行开始日期',
  `end_date` date DEFAULT NULL COMMENT '执行截止日期',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) COMMENT='合同表（单表多品类）';

--
-- Table structure for table `t_contract_extend`
--

DROP TABLE IF EXISTS `t_contract_extend`;

CREATE TABLE `t_contract_extend` (
  `id` bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '合同主表ID',
  `dynamic_fields` json DEFAULT NULL COMMENT '合同动态字段',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) COMMENT='合同扩展表';
