package com.codegym.lession04.encapsulation;

public class manageStudent {
    public static void main(String[] args) {
         student sv1 = new student(1, "Dan Truong Kieu", 21, false);

         // Tình huống giả định ở đây là không có encapsulation thì ta người dùng có thể thay đổi thuộc tính.
        //  sv1.age = -22;
        //  System.out.println(sv1);
        /* ở trường hợp trên  rõ ràng ta có thể thấy ở đây người dùng có thể vô tình hày cố ý nhập vào tuổi 
         * âm hoàn toàn sai nhưng hệ thống vẫn cho phép in ra kết quả là 
         * student id = 1, name = Dan Truong Kieu, age = -22, isMarried = false
         * age đã bị thay đổi thành -22;
         * để giải quyết vấn đề này ta sử dụng encapsulation.
         */

         // Không thể truy cập đến thuộc tính để thay đổi được nếu không sử dụng setter or getter.
         sv1.setAge(-22);
         System.out.println(sv1);
    }
}
