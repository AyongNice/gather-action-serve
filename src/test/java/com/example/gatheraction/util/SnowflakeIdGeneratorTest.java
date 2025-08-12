package com.example.gatheraction.util;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 雪花算法ID生成器测试类
 */
@SpringBootTest
public class SnowflakeIdGeneratorTest {

    @Test
    public void testGenerateId() {
        SnowflakeIdGenerator generator = new SnowflakeIdGenerator(1L);
        
        // 生成10个ID
        for (int i = 0; i < 10; i++) {
            long id = generator.nextId();
            System.out.println("Generated ID: " + id);
            assertTrue(id > 0, "ID应该大于0");
        }
    }

    @Test
    public void testUniqueIds() {
        SnowflakeIdGenerator generator = new SnowflakeIdGenerator(1L);
        Set<Long> ids = new HashSet<>();
        
        // 生成1000个ID，检查唯一性
        for (int i = 0; i < 1000; i++) {
            long id = generator.nextId();
            assertFalse(ids.contains(id), "ID应该是唯一的: " + id);
            ids.add(id);
        }
        
        assertEquals(1000, ids.size(), "应该生成1000个唯一ID");
    }

    @Test
    public void testConcurrentGeneration() throws InterruptedException {
        SnowflakeIdGenerator generator = new SnowflakeIdGenerator(1L);
        int threadCount = 10;
        int idsPerThread = 100;
        Set<Long> allIds = new HashSet<>();
        CountDownLatch latch = new CountDownLatch(threadCount);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                try {
                    Set<Long> threadIds = new HashSet<>();
                    for (int j = 0; j < idsPerThread; j++) {
                        long id = generator.nextId();
                        threadIds.add(id);
                    }
                    
                    synchronized (allIds) {
                        // 检查是否有重复ID
                        for (Long id : threadIds) {
                            assertFalse(allIds.contains(id), "并发生成的ID应该是唯一的: " + id);
                            allIds.add(id);
                        }
                    }
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();
        
        assertEquals(threadCount * idsPerThread, allIds.size(), 
                "并发生成的所有ID应该都是唯一的");
    }

    @Test
    public void testParseSnowflakeId() {
        SnowflakeIdGenerator generator = new SnowflakeIdGenerator(123L);
        long id = generator.nextId();
        
        SnowflakeIdGenerator.SnowflakeInfo info = SnowflakeIdGenerator.parseSnowflakeId(id);
        
        assertEquals(123L, info.getMachineId(), "机器ID应该匹配");
        assertTrue(info.getTimestamp() > 0, "时间戳应该大于0");
        assertTrue(info.getSequence() >= 0, "序列号应该大于等于0");
        
        System.out.println("解析结果: " + info);
    }

    @Test
    public void testDifferentMachineIds() {
        SnowflakeIdGenerator generator1 = new SnowflakeIdGenerator(1L);
        SnowflakeIdGenerator generator2 = new SnowflakeIdGenerator(2L);
        
        long id1 = generator1.nextId();
        long id2 = generator2.nextId();
        
        assertNotEquals(id1, id2, "不同机器生成的ID应该不同");
        
        SnowflakeIdGenerator.SnowflakeInfo info1 = SnowflakeIdGenerator.parseSnowflakeId(id1);
        SnowflakeIdGenerator.SnowflakeInfo info2 = SnowflakeIdGenerator.parseSnowflakeId(id2);
        
        assertEquals(1L, info1.getMachineId());
        assertEquals(2L, info2.getMachineId());
    }
}
