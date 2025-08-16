package com.example.PH47495_16_8;

public class TinhTong {
    public static int tinhTongSoLe(int n) {
        if (n <= 0) return 0;
        int sum = 0;
        for (int i = 1; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }
}

