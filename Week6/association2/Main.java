package association2;

import association2.courses;

public class Main {
    public static void main(String[] args)
    {
        student stu = new student();
        courses cc = new courses();

        System.out.println(cc.s1+":"+stu.c1+","+stu.c2);
        System.out.println(cc.s2+":"+stu.c3);
        System.out.println(cc.s3+":"+stu.c1+","+stu.c2+","+stu.c3);
    }
}