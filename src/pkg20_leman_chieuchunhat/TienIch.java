/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg20_leman_chieuchunhat;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class TienIch {
    
    private Scanner sc = new Scanner(System.in);
    
    public void xuat(String s) {
        System.out.print(s);
    }
    
    public <T> T nhap(Class<T> type, String s) {
        xuat(s);
        if (type == Integer.class) {
            return type.cast(sc.nextInt());
        } else if (type == Double.class) {
            return type.cast(sc.nextDouble());
        } else if (type == String.class) {
            sc.nextLine();
            return type.cast(sc.nextLine());
        }
        return null;
    }
}
