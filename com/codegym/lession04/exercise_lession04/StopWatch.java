package com.codegym.lession04.exercise_lession04;

import java.time.Instant;
import java.time.Duration;
import java.util.Scanner;

public class StopWatch {
    private Instant startTime;
    private Instant endTime;

    // Constructor không tham số: khởi tạo startTime = thời điểm hiện tại
    public StopWatch() {
        this.startTime = Instant.now();
    }

    public Instant getStartTime() { return startTime; }
    public Instant getEndTime()   { return endTime; }

    // start(): reset startTime, xóa endTime
    public void start() {
        this.startTime = Instant.now();
        this.endTime = null;
    }

    // stop(): thiết đặt endTime
    public void stop() {
        this.endTime = Instant.now();
    }

    // getElapsedTime(): trả về mili-giây giữa start và end (hoặc đến hiện tại nếu chưa stop)
    public long getElapsedTime() {
        Instant end = (endTime != null) ? endTime : Instant.now();
        return Duration.between(startTime, end).toMillis();
    }

    // main để kiểm tra: nhấn Enter để bắt đầu, nhấn Enter để dừng
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StopWatch sw = new StopWatch(); // constructor đã đặt startTime ban đầu

        System.out.println("Nhấn Enter để bắt đầu...");
        sc.nextLine();
        sw.start();
        System.out.println("Bắt đầu: " + sw.getStartTime());

        System.out.println("Nhấn Enter để dừng...");
        sc.nextLine();
        sw.stop();
        System.out.println("Kết thúc: " + sw.getEndTime());

        System.out.println("Thời gian đã trôi qua: " + sw.getElapsedTime() + " ms");

        sc.close();
    }
}

