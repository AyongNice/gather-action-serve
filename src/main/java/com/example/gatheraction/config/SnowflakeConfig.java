package com.example.gatheraction.config;

import com.example.gatheraction.util.SnowflakeIdGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * 雪花算法配置类
 */
@Configuration
public class SnowflakeConfig {

    @Value("${snowflake.machine-id:#{null}}")
    private Long machineId;

    /**
     * 创建雪花ID生成器Bean
     */
    @Bean
    public SnowflakeIdGenerator snowflakeIdGenerator() {
        long finalMachineId;
        
        if (machineId != null) {
            // 如果配置文件中指定了机器ID，直接使用
            finalMachineId = machineId;
        } else {
            // 否则根据IP地址生成机器ID
            finalMachineId = generateMachineIdFromIp();
        }
        
        return new SnowflakeIdGenerator(finalMachineId);
    }

    /**
     * 根据IP地址生成机器ID
     */
    private long generateMachineIdFromIp() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            byte[] ipBytes = ip.getAddress();
            
            // 使用IP地址的后两个字节生成机器ID (0-1023)
            long machineId = ((ipBytes[ipBytes.length - 2] & 0xFF) << 2) 
                           | (ipBytes[ipBytes.length - 1] & 0x03);
            
            // 确保在有效范围内 (0-1023)
            return machineId & 0x3FF;
            
        } catch (UnknownHostException e) {
            // 如果获取IP失败，使用默认值
            System.err.println("无法获取本机IP地址，使用默认机器ID: " + e.getMessage());
            return 1L;
        }
    }
}
