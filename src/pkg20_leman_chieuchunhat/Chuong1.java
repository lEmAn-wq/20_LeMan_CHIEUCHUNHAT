/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg20_leman_chieuchunhat;

/**
 *
 * @author Administrator
 */
public class Chuong1 {

    TienIch tienIch = new TienIch();

    public void HelloJava() {
        tienIch.xuat("Hello Java");
    }

    public void hienThiSoNhoVaLon(int a, int b) {
        if (a < b) {
            tienIch.xuat("So nho hon: " + a);
            tienIch.xuat("\nSo lon hon: " + b);
        } else {
            tienIch.xuat("So nho hon: " + b);
            tienIch.xuat("\nSo lon hon: " + a);
        }
    }

    public void inSoNhoNhatVaLonNhat(int a, int b, int c) {
        int min = a;
        int max = a;

        if (b < min) {
            min = b;
        }
        if (c < min) {
            min = c;
        }

        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        tienIch.xuat("So nho nhat: " + min);
        tienIch.xuat("\nSo lon nhat: " + max);
    }

}
