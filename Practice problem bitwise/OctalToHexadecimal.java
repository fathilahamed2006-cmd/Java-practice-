class OctalToHexadecimal{
    static string convert(String octal){
        String res = "";
        for(int i=0;i<octal.length();i++){
            int digit = octal.charAt(i) - '0';
            if(digit<0 || digit>7){
                throw new IllegalArgumentException("Invalid octal digit");
            }
            String temp = "";
            for(int j=0;j<3;j++){
                temp = (digit%2) + temp;
                digit = digit/2; 
            }
            binary = binary + temp;
        }
        while(binary.length()%4!=0){
            binary = "0" + binary;
        }
        String res ="";
        for(int i=0;i<binary.length();i+=4){
            int sum =0;
            for(int j=0;j<4;j++){
                sum = sum*2 + (binary.charAt(i+j)-'0');
            }
            if(sum<10){
                res= res+sum;
            }else{
                res = res + (char)('A' + sum - 10);
            }
            int i=0;
            while(i<res.length()-1 && res.charAt(i)=='0'){
                i++;
            }
            return res.substring(i);
        }
    public static void main(String[] args){
        String octal = "53";
        System.out.println(convert(octal));
    }
}