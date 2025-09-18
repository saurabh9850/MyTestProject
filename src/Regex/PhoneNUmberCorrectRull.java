package Regex;

public class PhoneNUmberCorrectRull {
    public static void main(String[] args) {
        String regex = "^[6-9]\\d{9}$";
        String phone1 = "9876543210";
        String phone2 = "1234567890";

        System.out.println(phone1.matches(regex));
        System.out.println(phone2.matches(regex));
    }
}
