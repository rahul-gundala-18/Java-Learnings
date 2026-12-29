public class Try {
    public static void main(String[] args) {
        // final keyword is used to make a variable const.
        final int a = 20;
        int b = 25;
        float c = 10.75f;
        boolean myBool = false;
        String name = "Rahul";
        int d = 1, e = 2, f = 3;
        byte byteValue = 127;
        short value = 127;
        float Fvalue = 123456789009876.9876543234865456787656f;
        double Dvalue = 456789.98765434567;

        /*
         * Be careful when combining text and numbers in the same line of code.
         * Without parentheses, Java will treat the numbers as text after the first
         * string
         */
        System.out.println("This is the result " + a + a);
        System.out.println("This is another result " + (a + a));
        System.out.println(d + e + f);

        // Create variables of different data types
        int items = 50;
        float costPerItem = 9.99f;
        float totalCost = items * costPerItem;
        char currency = '$';
        items++;

        // Print variables
        System.out.println("Number of items: " + items);
        System.out.println("Cost per item: " + costPerItem + currency);
        System.out.println("Total cost = " + totalCost + currency);
        System.out.println("Divide values " + (costPerItem / items));
        System.out.println(name.equals(a));

        String firstName = "John ";
        String lastName = "Doe";
        System.out.println(firstName.concat(lastName));
        String middleName = "Beaver ";
        System.out.println(firstName.concat(middleName).concat(lastName));

        String specialChars = "This is \n to \'print\' \t the \"special\" \b chars \r for \f \\\\ learning";
        System.out.println(specialChars);

        int countdown = 3;

        while (countdown > 0) {
            System.out.println(countdown);
            --countdown;
        }

        System.out.println("Happy New Year!!");

        int i = 10;

        do {
        System.out.println("i is " + i);
        i++;
        } while (i < 5);

        int[] nums = {1,2,3,4,5};
        System.out.println(nums.length + nums[1]);
        for (int num : nums) {
            System.out.println(num);
        }

    }
}

// byte Stores whole numbers from -128 to 127
// short Stores whole numbers from -32,768 to 32,767
// int Stores whole numbers from -2,147,483,648 to 2,147,483,647
// long Stores whole numbers from -9,223,372,036,854,775,808 to
// 9,223,372,036,854,775,807
// float Stores fractional numbers. Sufficient for storing 6 to 7 decimal digits
// double Stores fractional numbers. Sufficient for storing 15 to 16 decimal
// digits
// boolean Stores true or false values
// char Stores a single character/letter or ASCII values
