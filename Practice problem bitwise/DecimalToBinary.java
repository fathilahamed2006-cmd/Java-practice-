class DecimalToBinary {
    static String convert(int decimal) {
        String res = "";
        if (decimal == 0) {
            return "0";
        }
        while (decimal > 0) {
            int rem = decimal % 2;
            res = rem + res;
            decimal = decimal / 2;
        }
        return res;
    }
    public static void main(String[] args) {
        int decimal = 13;
        System.out.println(convert(decimal));
    }
}
