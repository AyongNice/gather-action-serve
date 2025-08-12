-- 1. 用户交互事件表 (点击、图片点击等交互行为)
CREATE TABLE user_interaction_events (
                                         id BIGINT PRIMARY KEY COMMENT '主键ID(雪花算法生成)',
                                         event_id VARCHAR(100) NOT NULL COMMENT '事件唯一标识',
                                         project_name VARCHAR(100) NOT NULL COMMENT '项目名称',
                                         user_code VARCHAR(100) COMMENT '用户编码',
                                         user_info JSON COMMENT '用户信息(JSON格式)',

    -- 事件基本信息
                                         action_type VARCHAR(50) NOT NULL COMMENT '采集类型: click, click-img等',
                                         page_url VARCHAR(500) NOT NULL COMMENT '当前页面地址',
                                         element_text VARCHAR(500) COMMENT 'DOM元素文案',
                                         element_event VARCHAR(200) COMMENT 'DOM元素事件类型',
                                         img_src VARCHAR(500) COMMENT '图片地址(图片点击事件)',
                                         business_data VARCHAR(500) COMMENT '业务数据(如图片业务含义)',

    -- 设备信息
                                         avail_width VARCHAR(20) COMMENT '屏幕宽度',
                                         avail_height VARCHAR(20) COMMENT '屏幕高度',
                                         resolution VARCHAR(50) COMMENT '屏幕分辨率',
                                         system_type VARCHAR(50) COMMENT '系统类型',
                                         phone_brand VARCHAR(200) COMMENT '手机品牌',
                                         phone_version VARCHAR(100) COMMENT '手机系统版本',

    -- 位置信息
                                         latitude DECIMAL(10,7) COMMENT '纬度',
                                         longitude DECIMAL(10,7) COMMENT '经度',
                                         position_json JSON COMMENT '位置信息JSON(包含错误信息等)',

    -- 时间戳
                                         event_time BIGINT NOT NULL COMMENT '事件发生时间戳',
                                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',

                                         INDEX idx_project_user (project_name, user_code),
                                         INDEX idx_action_type (action_type),
                                         INDEX idx_page_url (page_url),
                                         INDEX idx_event_time (event_time),
                                         INDEX idx_created_at (created_at),
                                         INDEX idx_element_text (element_text),
                                         INDEX idx_business_data (business_data)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户交互事件埋点数据表';

-- 2. 页面访问事件表 (页面浏览、停留时间、性能数据)
CREATE TABLE page_visit_events (
                                   id BIGINT PRIMARY KEY COMMENT '主键ID(雪花算法生成)',
                                   project_name VARCHAR(100) NOT NULL COMMENT '项目名称',
                                   user_code VARCHAR(100) COMMENT '用户编码',
                                   user_info JSON COMMENT '用户信息(JSON格式)',

    -- 页面基本信息
                                   action_type VARCHAR(50) NOT NULL COMMENT '采集类型: pageLoad, pagejump',
                                   page_url VARCHAR(500) NOT NULL COMMENT '当前页面地址',
                                   old_url VARCHAR(500) COMMENT '跳转前页面地址',

    -- 页面时间信息
                                   enter_time BIGINT NOT NULL COMMENT '页面进入时间戳(entetTim)',
                                   leave_time BIGINT COMMENT '页面离开时间戳',
                                   remain_time BIGINT COMMENT '页面停留时间(毫秒)',

    -- 页面性能数据
                                   dns_time BIGINT COMMENT 'DNS解析时间',
                                   tcp_time BIGINT COMMENT 'TCP连接时间',
                                   white_screen_time BIGINT COMMENT '白屏时间(WhitecrSeend)',
                                   dom_time BIGINT COMMENT 'DOM渲染时间',
                                   load_time BIGINT COMMENT '页面加载时间',

    -- 设备信息
                                   avail_width VARCHAR(20) COMMENT '屏幕宽度',
                                   avail_height VARCHAR(20) COMMENT '屏幕高度',
                                   resolution VARCHAR(50) COMMENT '屏幕分辨率',
                                   system_type VARCHAR(50) COMMENT '系统类型',
                                   phone_brand VARCHAR(200) COMMENT '手机品牌',
                                   phone_version VARCHAR(100) COMMENT '手机系统版本',

    -- 位置信息
                                   latitude DECIMAL(10,7) COMMENT '纬度',
                                   longitude DECIMAL(10,7) COMMENT '经度',
                                   position_json JSON COMMENT '位置信息JSON(包含错误信息等)',

    -- 时间戳
                                   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',

                                   INDEX idx_project_user (project_name, user_code),
                                   INDEX idx_action_type (action_type),
                                   INDEX idx_page_url (page_url),
                                   INDEX idx_enter_time (enter_time),
                                   INDEX idx_remain_time (remain_time),
                                   INDEX idx_created_at (created_at),
                                   INDEX idx_old_url (old_url)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='页面访问事件埋点数据表';

-- 3. 资源加载性能表 (页面资源加载详情)
CREATE TABLE resource_performance (
                                      id BIGINT PRIMARY KEY COMMENT '主键ID(雪花算法生成)',
                                      page_event_id BIGINT NOT NULL COMMENT '关联页面访问事件ID',
                                      project_name VARCHAR(100) NOT NULL COMMENT '项目名称',
                                      user_code VARCHAR(100) COMMENT '用户编码',

    -- 资源信息
                                      resource_name VARCHAR(1000) NOT NULL COMMENT '资源名称/URL',
                                      resource_type VARCHAR(50) COMMENT '资源类型(css,js,image,api等)',
                                      duration DECIMAL(10,2) NOT NULL COMMENT '资源加载耗时(毫秒,支持小数)',

    -- 页面基本信息
                                      page_url VARCHAR(500) COMMENT '页面地址',
                                      enter_time BIGINT COMMENT '页面进入时间戳',

    -- 时间戳
                                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',

                                      INDEX idx_page_event (page_event_id),
                                      INDEX idx_project_user (project_name, user_code),
                                      INDEX idx_duration (duration),
                                      INDEX idx_resource_type (resource_type),
                                      INDEX idx_page_url (page_url),
                                      INDEX idx_enter_time (enter_time),
                                      FOREIGN KEY (page_event_id) REFERENCES page_visit_events(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='资源加载性能数据表';

-- 4. 项目配置表 (可选，用于管理不同项目的埋点配置)
CREATE TABLE project_config (
                                id BIGINT PRIMARY KEY COMMENT '主键ID(雪花算法生成)',
                                project_name VARCHAR(100) NOT NULL UNIQUE COMMENT '项目名称',
                                request_url VARCHAR(500) COMMENT '数据上报地址',
                                request_key VARCHAR(100) DEFAULT 'value' COMMENT '上报数据字段key',
                                max_request_length INT DEFAULT 10 COMMENT '最大批量上报条数',
                                is_position_enabled TINYINT(1) DEFAULT 0 COMMENT '是否启用定位',
                                is_active TINYINT(1) DEFAULT 1 COMMENT '项目是否激活',
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

                                INDEX idx_project_name (project_name),
                                INDEX idx_is_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='项目配置表';

-- 5. 数据统计汇总表 (可选，用于快速查询统计数据)
CREATE TABLE tracking_statistics (
                                     id BIGINT PRIMARY KEY COMMENT '主键ID(雪花算法生成)',
                                     project_name VARCHAR(100) NOT NULL COMMENT '项目名称',
                                     user_code VARCHAR(100) COMMENT '用户编码',
                                     stat_date DATE NOT NULL COMMENT '统计日期',

    -- 页面访问统计
                                     page_view_count INT DEFAULT 0 COMMENT '页面浏览次数',
                                     unique_page_count INT DEFAULT 0 COMMENT '独立页面数',
                                     total_stay_time BIGINT DEFAULT 0 COMMENT '总停留时间(毫秒)',
                                     avg_stay_time DECIMAL(10,2) DEFAULT 0 COMMENT '平均停留时间(毫秒)',

    -- 交互事件统计
                                     click_count INT DEFAULT 0 COMMENT '点击次数',
                                     img_click_count INT DEFAULT 0 COMMENT '图片点击次数',

    -- 性能统计
                                     avg_load_time DECIMAL(10,2) DEFAULT 0 COMMENT '平均加载时间(毫秒)',
                                     avg_dom_time DECIMAL(10,2) DEFAULT 0 COMMENT '平均DOM渲染时间(毫秒)',

                                     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                     updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

                                     UNIQUE KEY uk_project_user_date (project_name, user_code, stat_date),
                                     INDEX idx_project_date (project_name, stat_date),
                                     INDEX idx_user_date (user_code, stat_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='埋点数据统计汇总表';

-- 6. Spring Session 表 (用于会话管理)
CREATE TABLE SPRING_SESSION (
    PRIMARY_ID CHAR(36) NOT NULL,
    SESSION_ID CHAR(36) NOT NULL,
    CREATION_TIME BIGINT NOT NULL,
    LAST_ACCESS_TIME BIGINT NOT NULL,
    MAX_INACTIVE_INTERVAL INT NOT NULL,
    EXPIRY_TIME BIGINT NOT NULL,
    PRINCIPAL_NAME VARCHAR(100),
    CONSTRAINT SPRING_SESSION_PK PRIMARY KEY (PRIMARY_ID)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Spring Session 主表';

CREATE UNIQUE INDEX SPRING_SESSION_IX1 ON SPRING_SESSION (SESSION_ID);
CREATE INDEX SPRING_SESSION_IX2 ON SPRING_SESSION (EXPIRY_TIME);
CREATE INDEX SPRING_SESSION_IX3 ON SPRING_SESSION (PRINCIPAL_NAME);

CREATE TABLE SPRING_SESSION_ATTRIBUTES (
    SESSION_PRIMARY_ID CHAR(36) NOT NULL,
    ATTRIBUTE_NAME VARCHAR(200) NOT NULL,
    ATTRIBUTE_BYTES BLOB NOT NULL,
    CONSTRAINT SPRING_SESSION_ATTRIBUTES_PK PRIMARY KEY (SESSION_PRIMARY_ID, ATTRIBUTE_NAME),
    CONSTRAINT SPRING_SESSION_ATTRIBUTES_FK FOREIGN KEY (SESSION_PRIMARY_ID) REFERENCES SPRING_SESSION(PRIMARY_ID) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Spring Session 属性表';



