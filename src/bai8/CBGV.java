/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai8;

class CBGV {
    private Nguoi thongTin_313;
    private double luongCung;
    private double thuong;
    private double phat;
    private double luongThucLinh;

    public CBGV(Nguoi thongTin_313, double luongCung, double thuong, double phat) {
        this.thongTin_313 = thongTin_313;
        this.luongCung = luongCung;
        this.thuong = thuong;
        this.phat = phat;
        this.luongThucLinh = luongCung + thuong - phat;
    }

    public double getLuongThucLinh() {
        return luongThucLinh;
    }

    public void hienThi() {
        thongTin_313.hienThi();
        System.out.println("Luong cung: " + luongCung +
                           ", Thuong: " + thuong +
                           ", Phat: " + phat +
                           ", Luong thuc linh: " + luongThucLinh);
    }
}