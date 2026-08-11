package P2;

public class Pract1 {
    public static void main(String[] args) {
//StringBuilder s=new StringBuilder("java");
//        System.out.println(s);
//        StringBuffer s1=new StringBuffer("python");
//        System.out.println(s1);
//        s1.append("Language");
//        System.out.println(s1);
//        s1.insert(6,"-");
//        System.out.println(s1);
//        s1.replace(0,6,"C");
//        System.out.println(s1);
//        s1.reverse();
//        System.out.println(s1);
//        s1.reverse();
//        s1.delete(2,5);
//        System.out.println(s1);
//
//        String s2="Java";
//        String s3=new String("Python");
//        String str1="NSAM";
//        String str2="NSAM";
//        System.out.println(str1==str2);
//        String str3=new String("NSAM");
//        String str4=new String("NSAM");
//        System.out.println(str3==str4);
//
//        String s5="Krithik";
//        System.out.println(s5.charAt(5));
//        System.out.println(s5.toLowerCase());
//        System.out.println(s5.toUpperCase());
//        System.out.println(s5.indexOf("K"));
//        System.out.println(s5.lastIndexOf("K"));
//        System.out.println(s5.substring(1,5));
//        System.out.println(s5.length());

        String x="Java";
        String y="java";
       // System.out.println(x.equals(y));
        System.out.println(x.equalsIgnoreCase(y));

        String p="Krithik";
//        for(char ch:p.toCharArray()){
//            System.out.println(ch);
//        }
        for (int i=0;i<p.length();i++){
            System.out.println(p.charAt(i));
        }
    }
}
