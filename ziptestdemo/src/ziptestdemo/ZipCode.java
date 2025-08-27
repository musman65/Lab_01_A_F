package ziptestdemo;


/**
 *
 * @author 6298674
 */
public class ZipCode {
    public int Zip;
    private String barCode; //without the leading and ending one
    private String[] barcodeDigits = {
        "11000", // 0
        "00011", // 1
        "00101", // 2
        "00110", // 3
        "01001", // 4
        "01010", // 5
        "01100", // 6
        "10001", // 7
        "10010", // 8
        "10100"  // 9
    };
    
    public ZipCode(int zipCode) {
        String stringZipCode = "" + zipCode;
        
        if (stringZipCode.length() > 5) {
            System.out.println("ERROR! : The zip code, " + zipCode +  ",  is a number with a length greater than 5.");
            return;
        }
        
        while (stringZipCode.length() < 5) {
            stringZipCode = "0" + stringZipCode;
        }
        
        this.Zip = Integer.parseInt(stringZipCode);
    }
    
    public ZipCode(String barCode) {
        if (barCode.length() > 27) {
            System.out.println("The bar code is longer than 27 bars");
            return;
        } else if (barCode.length() < 27) {
            System.out.println("The bar code is shorter than 27 bars");
            return;
        } else if (barCode.charAt(0) != '1') {
            System.out.println("The bar code does not start with a long bar");
            return;
        } else if (barCode.charAt(barCode.length() - 1) != '1') {
            System.out.println("The bar code does not end with a long bar");
            return;
        }
        // 10010 10101 00110 10100 01000
        barCode = barCode.substring(1, barCode.length() - 1);
        int onesInsideBarcode = 0;
        
        for (int i = 1; i <= barCode.length(); i++) {
            if (barCode.charAt(i - 1) == '1') {
                onesInsideBarcode += 1;
            }
            if (!(barCode.charAt(i - 1) == '1' || barCode.charAt(i - 1) == '0')) {
                System.out.println("A non 1 or 0 digit is present in the bar code");
                return;
            }
            if (i % 5 == 0 && (onesInsideBarcode != 2)) {
                System.out.println("Invalid bar code, one of the groups of the bars doesnt not contain enough ones or contains too many ones.");
                return;
            }
            
            if (i % 5 == 0) {
                onesInsideBarcode = 0;
            }
        }
        
        this.barCode = barCode;
        this.Zip = parseBarCode();
    }
    
    public String GetBarCode() {
        int updatedNumber = this.Zip;
        String barCode = "";
        for (int i = 0; i < 5; i++) {
            int currentDigit = updatedNumber % 10;
            barCode = this.barcodeDigits[currentDigit] + barCode;
            updatedNumber /= 10;
        } 
        
        return "1" + barCode + "1";
    }
    
    private int parseBarCode() {
        int[] values = {7, 4, 2, 1, 0};
        int sum = 0;
        String zipCodeString = "";
        
        for (int i = 1; i <= barCode.length(); i++) {
            if (i % 5 == 0) {
                if (sum >= 10) {
                    sum = 0;
                }
                zipCodeString = zipCodeString + sum;
                sum = 0;
            }
            if (barCode.charAt(i - 1) == '1') {
                sum += values[(i - 1) % 5];
            }
        }
        
        return Integer.parseInt(zipCodeString);
    }
}