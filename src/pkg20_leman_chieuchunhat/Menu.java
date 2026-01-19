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
public class Menu {

    TienIch tienIch = new TienIch();

    void luaChonCap1() {
        String menu = "\n        BAI TAP JAVA        \n"
                + "0. Thoat\n"
                + "1. Bai tap chuong 1\n"
                + "2. Bai tap chuong 2\n";

        tienIch.xuat(menu);
        ThucThiLuaChonCap1();
    }

    void ThucThiLuaChonCap1() {
        int luaChon = tienIch.nhap(Integer.class, "Lua chon cua ban: ");

        switch (luaChon) {
            case 0:
                break;
            case 1:
                luaChonCap2_Chuong1();
                break;
        }
    }

    void luaChonCap2_Chuong1() {
        String menu = "\n\n        BAI TAP CHUONG 1        \n"
                + "0. Thoat\n"
                + "1. 1.1: hiển thị ra màn hình câu “Hello Java”.\n"
                + "2. 1.3: Nhập vào 2 số nguyên, in ra màn hình số nhỏ hơn và số lớn hơn.\n"
                + "3. 1.4. Nhập vào 3 số nguyên, in ra màn hình số nhỏ nhất và số lớn nhất.\n"
                + "4. 1.5. Giải và biện luận phương trình bậc 2 (ax2 + bx + c =0).\n"
                + "5. 1.6. Nhập vào một số nguyên là năm, cho biết năm đó có là năm nhuần hay không. Biết rằng: năm nhuần là năm chia hết cho 400 hoặc chia hết cho 4 nhưng không chia hết cho 100.\n"
                + "6. 1.7. Nhập vào một số nguyên là tháng, cho biết tháng đó có bao nhiêu ngày (nếu là tháng 2 thì yêu cầu nhập thêm năm).\n"
                + "7. 1.8. Nhập vào một số thực là điểm ở thang điểm 10, cho biết giá trị ở thang điểm chữ ABCDF. Biết rằng: 8.5  10: A, 7.0  8.4: B, 5.5  6.9: C, 4.0  5.4: D, dưới 4: F.\n"
                + "8. 1.9. Nhập vào chỉ số điện cũ và chỉ số điện mới. Tính tiền điện phải trả trong tháng, dữ liệu nhập phải đảm bảo chỉ số điện cũ <= chỉ số điện mới.\n"
                + "9. 1.10. Kiểm tra xem ngày (gồm 3 thành phần là ngày, tháng, năm) cho trước có phải là một ngày hợp lệ.\n"
                + "10. 1.11. Nhập vào ngày, tháng, năm. Cho biết ngày kế tiếp và ngày kế trước của ngày đó.\n"
                + "11. 1.12. Nhập số nguyên dương n. Đếm số lượng các ước số của số n.\n"
                + "12. 1.13. Nhập số nguyên dương n. Liệt kê các ước số lẻ của n.\n"
                + "13. 1.14. Nhập vào số nguyên dương n. Cho biết n có phải là số nguyên tố hay không?\n"
                + "14. 1.15. Nhập vào các số thực khác 0 từ bàn phím. Tính tổng các số đã nhập và in ra màn hình. Giả sử quá trình nhập sẽ dừng khi người dùng nhập số 0.\n"
                + "15. 1.16. Nhập số nguyên dương n. Đếm số lượng các chữ số lẻ của n.\n"
                + "16. 1.17. Nhập số nguyên dương n. Tính tổng số lượng các chữ số chẵn của n.\n"
                + "17. 1.18. Nhập 2 số nguyên dương m, n. Xuất ra hình chữ nhật đặc có kích thước mxn dấu *.\n"
                + "18. 1.19. Nhập 2 số nguyên dương m, n. Xuất ra hình chữ nhật rỗng có kích thước mxn dấu *.\n"
                + "19. 1.20. Nhập số nguyên dương h là chiều cao. Xuất ra màn hình tam giác cân đặc có chiều cao h.\n"
                + "20. 1.21. Nhập số nguyên dương h là chiều cao. Xuất ra màn hình tam giác cân rỗng có chiều cao h.\n";

        tienIch.xuat(menu);
        ThucThiLuaChonCap2_Chuong1();
    }

    void ThucThiLuaChonCap2_Chuong1() {
        int luaChon = tienIch.nhap(Integer.class, "Lua chon cua ban: ");
        Chuong1 chuong1 = new Chuong1();

        switch (luaChon) {

            case 0:
                luaChonCap1();
                break;
            case 1:
                chuong1.HelloJava();
                luaChonCap2_Chuong1();
                break;
            case 2: {
                int a = tienIch.nhap(Integer.class, "Nhap so thu nhat: ");
                int b = tienIch.nhap(Integer.class, "Nhap so thu hai: ");

                chuong1.hienThiSoNhoVaLon(a, b);
                luaChonCap2_Chuong1();
                break;
            }
            case 3: {
                int a = tienIch.nhap(Integer.class, "Nhap so thu nhat: ");
                int b = tienIch.nhap(Integer.class, "Nhap so thu hai: ");
                int c = tienIch.nhap(Integer.class, "Nhap so thu ba: ");

                chuong1.inSoNhoNhatVaLonNhat(a, b, c);
                luaChonCap2_Chuong1();
                break;
            }
        }
    }
}
