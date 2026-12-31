class twosComplement {
    static String convert(String binary) {
        String res = "";
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') {
                res = res + "1";
            } else {
                res = res + "0";
            }
        }
        String result = "";
        int carry = 1;
        for (int i = res.length() - 1; i >= 0; i--) {
            int digit = res.charAt(i) - '0';
            int sum = digit + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        return result;
    }
    public static void main(String[] args) {
        String binary = "00111000";
        System.out.println(convert(binary));
    }
}
