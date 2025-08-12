package com.example.gatheraction.util;

import org.springframework.stereotype.Component;

/**
 * 雪花算法ID生成器
 * 64位ID = 1位符号位 + 41位时间戳 + 10位机器ID + 12位序列号
 */
@Component
public class SnowflakeIdGenerator {

    // 起始时间戳 (2023-01-01 00:00:00)
    private static final long START_TIMESTAMP = 1672531200000L;

    // 各部分占用的位数
    private static final long SEQUENCE_BIT = 12; // 序列号占用的位数
    private static final long MACHINE_BIT = 10;  // 机器标识占用的位数

    // 各部分的最大值
    private static final long MAX_SEQUENCE = ~(-1L << SEQUENCE_BIT);
    private static final long MAX_MACHINE_NUM = ~(-1L << MACHINE_BIT);

    // 各部分向左的位移
    private static final long MACHINE_LEFT = SEQUENCE_BIT;
    private static final long TIMESTAMP_LEFT = SEQUENCE_BIT + MACHINE_BIT;

    private final long machineId;    // 机器标识
    private long sequence = 0L;      // 序列号
    private long lastTimestamp = -1L; // 上一次时间戳

    /**
     * 构造函数
     * @param machineId 机器ID (0-1023)
     */
    public SnowflakeIdGenerator(long machineId) {
        if (machineId > MAX_MACHINE_NUM || machineId < 0) {
            throw new IllegalArgumentException("机器ID不能大于" + MAX_MACHINE_NUM + "或小于0");
        }
        this.machineId = machineId;
    }

    /**
     * 默认构造函数，使用默认机器ID
     */
    public SnowflakeIdGenerator() {
        // 可以根据IP地址或其他方式生成机器ID，这里简单使用固定值
        this(1L);
    }

    /**
     * 生成下一个ID
     */
    public synchronized long nextId() {
        long currentTimestamp = getCurrentTimestamp();

        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException("时钟回拨，拒绝生成ID");
        }

        if (currentTimestamp == lastTimestamp) {
            // 相同毫秒内，序列号自增
            sequence = (sequence + 1) & MAX_SEQUENCE;
            if (sequence == 0L) {
                // 同一毫秒的序列数已经达到最大，等待下一毫秒
                currentTimestamp = getNextTimestamp();
            }
        } else {
            // 不同毫秒内，序列号置为0
            sequence = 0L;
        }

        lastTimestamp = currentTimestamp;

        // 组装64位ID
        return ((currentTimestamp - START_TIMESTAMP) << TIMESTAMP_LEFT)
                | (machineId << MACHINE_LEFT)
                | sequence;
    }

    /**
     * 获取下一个时间戳
     */
    private long getNextTimestamp() {
        long timestamp = getCurrentTimestamp();
        while (timestamp <= lastTimestamp) {
            timestamp = getCurrentTimestamp();
        }
        return timestamp;
    }

    /**
     * 获取当前时间戳
     */
    private long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    /**
     * 解析雪花ID
     */
    public static SnowflakeInfo parseSnowflakeId(long snowflakeId) {
        long timestamp = (snowflakeId >> TIMESTAMP_LEFT) + START_TIMESTAMP;
        long machineId = (snowflakeId >> MACHINE_LEFT) & MAX_MACHINE_NUM;
        long sequence = snowflakeId & MAX_SEQUENCE;
        
        return new SnowflakeInfo(timestamp, machineId, sequence);
    }

    /**
     * 雪花ID信息类
     */
    public static class SnowflakeInfo {
        private final long timestamp;
        private final long machineId;
        private final long sequence;

        public SnowflakeInfo(long timestamp, long machineId, long sequence) {
            this.timestamp = timestamp;
            this.machineId = machineId;
            this.sequence = sequence;
        }

        public long getTimestamp() { return timestamp; }
        public long getMachineId() { return machineId; }
        public long getSequence() { return sequence; }

        @Override
        public String toString() {
            return String.format("SnowflakeInfo{timestamp=%d, machineId=%d, sequence=%d}", 
                    timestamp, machineId, sequence);
        }
    }
}
