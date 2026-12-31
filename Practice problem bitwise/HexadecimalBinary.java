class HexadecimalBinary {
    static String convert(String hex) {
        String res = "";
        for (int i = 0; i < hex.length(); i++) {
            char ch = Character.toUpperCase(hex.charAt(i));
            int digit;
            if (ch >= '0' && ch <= '9') {
                digit = ch - '0';
            } else {
                digit = ch - 'A' + 10;
            }
            String binary = "";
            for (int j = 0; j < 4; j++) {
                binary = (digit % 2) + binary;
                digit = digit / 2;
            }
            res = res + binary;
        }
        return res;
    }
    public static void main(String[] args) {
        String hex = "2A";
        System.out.println(convert(hex));
    }
}
