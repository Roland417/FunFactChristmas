import java.util.Scanner;

public class FunFactChristmas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter day (1-12) to see the verse of Christmas:");
        int day = scanner.nextInt();

        String verse = getVerse(day);

        if (verse != null) {
            System.out.println(verse);
        } else {
            System.out.println("Invalid number. Please enter between 1 and 12.");
        }

        scanner.close();
    }

    public static String getVerse(int day) {
        String verse;

        switch (day) {
case 1:
    verse = "On the first day of Christmas, my true love sent to me: A partridge in a pear tree.";
    break;
case 2:
    verse = "On the second day of Christmas, my true love sent to me: Two turtle doves and a partridge in a pear tree.";
    break;
case 3:
    verse = "On the third day of Christmas, my true love sent to me. Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 4:
    verse = "On the fourth day of Christmas, my true love sent to me, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 5:
    verse = "On the fifth day of Christmas, my true love sent to me, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 6:
    verse = "On the sixth day of Christmas, my true love sent to me, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 7:
    verse = "On the seventh day of Christmas, my true love sent to me, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 8:
    verse = "On the eighth day of Christmas, my true love sent to me, Eight maids a-milking, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 9:
    verse = "On the ninth day of Christmas, my true love sent to me, Nine ladies dancing, Eight maids a-milking, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 10:
    verse = " On the tenth day of Christmas, my true love sent to me, Ten lords a-leaping, Nine ladies dancing, Eight maids a-milking, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 11:
    verse = "On the eleventh day of Christmas, my true love sent to me, Eleven pipers piping, Ten lords a-leaping, Nine ladies dancing, Eight maids a-milking, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;
case 12:
    verse = "On the twelfth day of Christmas, my true love sent to me, Twelve drummers drumming, Eleven pipers piping, Ten lords a-leaping, Nine ladies dancing, Eight maids a-milking, Seven swans a-swimming, Six geese a-laying, Five golden rings, Four calling birds, Three French hens, Two turtle doves and, A partridge in a pear tree.";
    break;


            default:
                return null;
        }

        return verse;
    }
}

