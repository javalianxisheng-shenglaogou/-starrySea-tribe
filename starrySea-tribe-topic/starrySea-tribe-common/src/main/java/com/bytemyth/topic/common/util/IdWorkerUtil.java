package com.bytemyth.topic.common.util;


/**
 * @Author: OlderHard
 * @CreateTime: 2024-11-19
 * @Description: Snowflake ID 生成器，能够有效避免ID冲突，并确保生成的ID有时间顺序
 * @Version: 1.0
 */

public class IdWorkerUtil {

    private long workerId;
    private long datacenterId;
    private long sequence;
    private long twepoch = 1585644268888L;  // 自定义基准时间戳
    private long workerIdBits = 5L;        // 工作机器 ID 使用 5 位
    private long datacenterIdBits = 5L;    // 数据中心 ID 使用 5 位
    private long sequenceBits = 12L;       // 序列号使用 12 位

    private long maxWorkerId = -1L ^ (-1L << workerIdBits);  // 工作机器 ID 最大值 (31)
    private long maxDatacenterId = -1L ^ (-1L << datacenterIdBits);  // 数据中心 ID 最大值 (31)
    private long workerIdShift = sequenceBits;  // 工作机器 ID 左移位置
    private long datacenterIdShift = sequenceBits + workerIdBits;  // 数据中心 ID 左移位置
    private long timestampLeftShift = sequenceBits + workerIdBits + datacenterIdBits;  // 时间戳左移位置
    private long sequenceMask = -1L ^ (-1L << sequenceBits);  // 序列号掩码 (4095)
    private long lastTimestamp = -1L;  // 上次生成 ID 的时间戳

    public IdWorkerUtil(long workerId, long datacenterId, long sequence) {
        if (workerId > maxWorkerId || workerId < 0) {
            throw new IllegalArgumentException(String.format("worker Id can't be greater than %d or less than 0", maxWorkerId));
        }
        if (datacenterId > maxDatacenterId || datacenterId < 0) {
            throw new IllegalArgumentException(String.format("datacenter Id can't be greater than %d or less than 0", maxDatacenterId));
        }
        this.workerId = workerId;
        this.datacenterId = datacenterId;
        this.sequence = sequence;
    }

    // 生成唯一 ID
    public synchronized long nextId() {
        long timestamp = timeGen();
        if (timestamp < lastTimestamp) {
            System.err.printf("Clock is moving backwards. Rejecting requests until %d.", lastTimestamp);
            throw new RuntimeException(String.format("Clock moved backwards. Refusing to generate id for %d milliseconds", lastTimestamp - timestamp));
        }

        if (lastTimestamp == timestamp) {
            sequence = (sequence + 1) & sequenceMask;
            if (sequence == 0) {
                timestamp = tilNextMillis(lastTimestamp);
            }
        } else {
            sequence = 0;
        }
        lastTimestamp = timestamp;
        return ((timestamp - twepoch) << timestampLeftShift) | (datacenterId << datacenterIdShift) | (workerId << workerIdShift) | sequence;
    }

    private long tilNextMillis(long lastTimestamp) {
        long timestamp = timeGen();
        while (timestamp <= lastTimestamp) {
            timestamp = timeGen();
        }
        return timestamp;
    }

    private long timeGen() {
        return System.currentTimeMillis();
    }
}
