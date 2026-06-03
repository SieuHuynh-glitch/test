/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dang_oop;

import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double getChieuDai() {
        return this.chieuDai;
    }

    public double getChieuRong() {
        return this.chieuRong;
    }

    public double tinhChuVi() {
        return (this.chieuDai + this.chieuRong) * 2;
    }

    public double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }
}

class HinhTron {
    private double banKinh;

    public HinhTron(double banKinh) {
        this.banKinh = banKinh;
    }

    public double getBanKinh() {
        return this.banKinh;
    }

    public double tinhChuVi() {
        return this.banKinh * 2 * Math.PI;
    }

    public double tinhDienTich() {
        return this.banKinh * this.banKinh * Math.PI;
    }
}

public class DangOOP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.##");
        
        System.out.print("Nhap n=");
        int n = sc.nextInt();
        
        HinhChuNhat[] danhSachHcn = new HinhChuNhat[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("nhap cd hcn " + (i + 1) + ": ");
            double dai = sc.nextDouble();
            System.out.print("nhap cr hcn " + (i + 1) + ": ");
            double rong = sc.nextDouble();
            
            danhSachHcn[i] = new HinhChuNhat(dai, rong);
        }
        
        System.out.print("Nhap m=");
        int m = sc.nextInt();
        
        HinhTron[] danhSachHt = new HinhTron[m];
        
        for (int i = 0; i < m; i++) {
            System.out.print("nhap ban kinh hinh tron " + (i + 1) + ": ");
            double bk = sc.nextDouble();
            
            danhSachHt[i] = new HinhTron(bk);
        }
        
        System.out.println("--");
        
        double tongDienTich = 0;
        double tongChuVi = 0;
        
        for (int i = 0; i < n; i++) {
            HinhChuNhat hcn = danhSachHcn[i];
            
            double dt = hcn.tinhDienTich();
            double cv = hcn.tinhChuVi();
            
            tongDienTich += dt;
            tongChuVi += cv;
            
            System.out.println("hcn" + (i + 1) + "(" + df.format(hcn.getChieuDai()) + "," + df.format(hcn.getChieuRong()) + "), dien tich: " + df.format(dt) + ", chu vi: " + df.format(cv));
        }
        
        for (int i = 0; i < m; i++) {
            HinhTron ht = danhSachHt[i];
            
            double dt = ht.tinhDienTich();
            double cv = ht.tinhChuVi();
            
            tongDienTich += dt;
            tongChuVi += cv;
            
            System.out.println("hinhtron" + (i + 1) + "(" + df.format(ht.getBanKinh()) + "), dien tich: " + df.format(dt) + ", chu vi: " + df.format(cv));
        }
        
        System.out.println("--");
        System.out.println("tong dien tich=" + df.format(tongDienTich));
        System.out.println("tong chu vi=" + df.format(tongChuVi));
    }
}