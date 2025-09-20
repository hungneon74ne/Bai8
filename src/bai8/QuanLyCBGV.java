/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai8;

import java.util.ArrayList;
import java.util.Scanner;

class QuanLyCBGV {
    private ArrayList<CBGV> dsCBGV_313 = new ArrayList<>();

    // Nhap danh sach
    public void nhapDS_313(Scanner sc) {
        System.out.print("Nhap so can bo giao vien: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin CBGV thu " + (i + 1) + ":");
            System.out.print("Ho ten: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngay sinh (dd/MM/yyyy): ");
            String ngaySinh = sc.nextLine();
            System.out.print("Que quan: ");
            String queQuan = sc.nextLine();
            Nguoi ng_313 = new Nguoi(hoTen, ngaySinh, queQuan);

            System.out.print("Luong cung: ");
            double luongCung = Double.parseDouble(sc.nextLine());
            System.out.print("Thuong: ");
            double thuong = Double.parseDouble(sc.nextLine());
            System.out.print("Phat: ");
            double phat = Double.parseDouble(sc.nextLine());

            CBGV gv_313 = new CBGV(ng_313, luongCung, thuong, phat);
            dsCBGV_313.add(gv_313);
        }
    }

    // Hien thi tat ca
    public void hienThiTatCa_313() {
        System.out.println("\nDanh sach CBGV:");
        for (CBGV gv : dsCBGV_313) {
            gv.hienThi();
            System.out.println("-----------------");
        }
    }

    // Hien thi gv luong >= 8tr
    public void hienThiLuongTren8tr_313() {
        System.out.println("\nDanh sach CBGV co luong thuc linh >= 8,000,000:");
        boolean found = false;
        for (CBGV gv : dsCBGV_313) {
            if (gv.getLuongThucLinh() >= 8000000) {
                gv.hienThi();
                System.out.println("-----------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co giao vien nao luong >= 8,000,000");
        }
    }
}