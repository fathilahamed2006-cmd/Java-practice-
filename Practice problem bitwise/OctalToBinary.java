class OctalToBinary {
    static String convert(String octal) {
        String res = "";
        for (int i = 0; i < octal.length(); i++) {
            int digit = octal.charAt(i) - '0';
            String binary = "";
            for (int j = 0; j < 3; j++) {
                binary = (digit % 2) + binary;
                digit = digit / 2;
            }
            res = res + binary;
        }
        return res;
    }
    public static void main(String[] args) {
        String octal = "53";
        System.out.println(convert(octal));
    }
}