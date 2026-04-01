package BitManipulation_6;

public class Basics {
//    bit manipulation means 0 & 1
    //there are 4 operations
    // Get, Set, Clear, Update

    // 1.  Get the 3rd bit of a number n. n = 0101
//    2 Steps ->
//    1. Bit mask : 1 <<i
//    2. operation - AND

    //2. Set the 2nd position of number n. n = 0101
//    2 steps ->
//    1. bit mask : 1 <<i
//    2. operation - or

    // 3. Clear the 3rd position of number n. n = 0101
//    2 steps ->
//    1. bit mask : 1 << i
//    2. operation - AND with NOT

    //4. Update the 2nd bit position of a number n to 1: n = 0101
//    For 0
//    Bit mask : 1 << i
//    operation with AND with Not
//
//    For 1
//    bit mask : 1 << i
//    operation : OR

    //notes ->
//    https://docs.google.com/document/d/13GQILgmIV5EcfcrdIciwrxXG8EVFKRy_DvLpFmsJD9c/edit




    public static void main(String[] args) {

        // Answer 1
        int a = 5; //0101
        int b = 1 <<2;
        int bitMask = a & b;
////        System.out.println(bitMask);
//        // agr answer non-zero h to
//        // iska mtlb yeh h ki vo bit 1 h or agr zero aayi to iska mtlb ki vo bit zero h
//
//        //now check position 3
//        b = 1 << 3;
//        bitMask = a & b;
////        System.out.println(bitMask);
//
//        if(bitMask == 0){
//            System.out.println("Bit was Zero");
//        } else{
//            System.out.println("Bit was one");
//        }

        // Answer 2
        b = 1 << 1;
        int bitMaskOr = a | b;
        System.out.println(bitMaskOr);

        //Answer 3
        b = 1 << 2;
        int notBitMask = ~(b);
        int newNumber = a & notBitMask;
        System.out.println(newNumber);
    }
}

