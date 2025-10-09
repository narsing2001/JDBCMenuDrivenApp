/*write a java programme to show all type of operators using Menu Driven Application sample*/

import java.util.Scanner;
public class allOperations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice1,choice2;
        int num1,num2,shift1,shift2;
        do {
            System.out.println("Enter first number:");
            num1 = sc.nextInt();
            System.out.println("Enter second number:");
            num2 = sc.nextInt();
            System.out.println("=========Menu===========");
            System.out.println("1.Arithmetic operation");
            System.out.println("2.Relational Operation");
            System.out.println("3.Logical operation");
            System.out.println("4.Bitwise operation");
            System.out.println("5.Assignment operation");
            System.out.println("------------------------------------------------------------------------------------------------");

            System.out.print("Enter operation choice1::");
            choice1 = sc.nextInt();

            switch (choice1) {
//main case 1:-------------------------------------------------------------------------------------------------
                case 1:
                    System.out.println("=======Arithmetic operators==========");
                    System.out.println("1.Addition(+)");
                    System.out.println("2.Substraction(-)");
                    System.out.println("3.Multiplications(*)");
                    System.out.println("4.Division(/)");
                    System.out.println("5.Modulus (%)");
                    System.out.println("-----------------------------------------------");
                    System.out.print("Enter subchoice::");
                    choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("Result: " + (num1 + num2));
                            break;
                        case 2:
                            System.out.println("Result: " + (num1 - num2));
                            break;
                        case 3:
                            System.out.println("Result: " + (num1 * num2));
                            break;
                        case 4:
                            try {
                                System.out.println("Result: " + (num1 / num2));
                            } catch (ArithmeticException e) {
                                System.out.println("num2 not equal to zero");
                            }
                            break;
                        case 5:
                            System.out.println("Result: " + (num1 % num2));
                            break;
                        default:
                            System.out.println("Please Enter valid Arithmetic operation..!");
                    }
                    break;

//main case 2:-------------------------------------------------------------------------------------------------
                case 2:
                    System.out.println("====Relational operators====");
                    System.out.println("1.Equal (==)");
                    System.out.println("2.Not Equal (!=)");
                    System.out.println("3.Greater Than (>)");
                    System.out.println("4.Less Than (<)");
                    System.out.println("5.Greater or Equal (>=)");
                    System.out.println("6.Less or Equal (<=)");
                    System.out.println("----------------------------------");
                    System.out.print("Enter the subchoice::");
                    choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("Result :" + (num1 == num2));
                            break;
                        case 2:
                            System.out.println("Result :" + (num1 != num2));
                            break;
                        case 3:
                            System.out.println("Result :" + (num1 > num2));
                            break;
                        case 4:
                            System.out.println("Result :" + (num1 < num2));
                            break;
                        case 5:
                            System.out.println("Result :" + (num1 >= num2));
                            break;
                        case 6:
                            System.out.println("Result :" + (num1 <= num2));
                            break;
                        default:
                            System.out.println("Please Enter Valid relational choice...! ");
                    }
                    break;

//main case 3:-------------------------------------------------------------------------------------------------
                case 3:
                    System.out.println("====Logical operators====");
                    System.out.println("1.AND (&&)");
                    System.out.println("1.OR (||)");
                    System.out.println("1.NOT (!)");
                    System.out.println("------------------------------------------------------");
                    boolean x = num1 > 0;
                    boolean y = num2 > 0;
                    System.out.println("Enter subchoice::");
                    choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("Result: " + (x && y));
                            break;
                        case 2:
                            System.out.println("Result: " + (x || y));
                            break;
                        case 3:
                            System.out.println("===Not operators===");
                            System.out.println("1.Not on num1");
                            System.out.println("2.Not on num2");
                            System.out.print("enter Not operators choice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    if (!x) {
                                        System.out.println("Not of num1: " + true);
                                    } else {
                                        System.out.println("Not of num1: " + false);
                                    }
                                    break;
                                case 2:
                                    if (!y) {
                                        System.out.println("Not of num2: " + true);
                                    } else {
                                        System.out.println("Not of num2: " + false);
                                    }
                                    break;
                                default:
                                    System.out.println("only two variable? invalid choice...!");
                            }
                            break;
                        default:
                            System.out.println("invalid choice for logical operations...!");
                    }
//main case 4:-------------------------------------------------------------------------------------------------
                case 4:
                    System.out.println("==bitwise operators------");
                    System.out.println("1.AND (&)");
                    System.out.println("2.OR (|)");
                    System.out.println("3.XOR (^)");
                    System.out.println("4.Left Shift (<<)");
                    System.out.println("5.Right Shift (>>)");
                    System.out.println("6.Unsigned Right Shift (>>>)");
                    System.out.println("---------------------------------------------------------------");
                    System.out.print("Enter the subchoice::");
                    choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("Result: " + (num1 & num2));
                            break;
                        case 2:
                            System.out.println("Result: " + (num1 | num2));
                            break;
                        case 3:
                            System.out.println("Result: " + (num1 ^ num2));
                            break;
                        case 4:
                            System.out.print("enter how many left bits shift for num1::");
                            shift1 = sc.nextInt();
                            System.out.println("Result: " + (num1 << shift1));
                            System.out.print("enter how many left bits shift for num2::");
                            shift2 = sc.nextInt();
                            System.out.println("Result: " + (num2 << shift2));
                            break;
                        case 5:
                            System.out.print("enter how many Right bits shift for num1::");
                            shift1 = sc.nextInt();
                            System.out.println("Result: " + (num1 >> shift1));
                            System.out.print("enter how many right bits shift for num2::");
                            shift2 = sc.nextInt();
                            System.out.println("Result: " + (num2 >> shift2));
                            break;
                        case 6:
                            System.out.print("Enter Unsigned Right bits shift for num1::");
                            shift1 = sc.nextInt();
                            System.out.println("Result: " + (num1 >>> shift1));
                            System.out.print("Enter Unsigned Right bits shift for num2::");
                            shift2 = sc.nextInt();
                            System.out.println("Result: " + (num2 >>> shift2));
                            break;
                        default:
                            System.out.println("invalid choice for bitwise operatiors..!");
                    }
                    break;
//main case 5:-------------------------------------------------------------------------------------------------
                case 5:
                    System.out.println("===Assignment Operators===");
                    System.out.println("1.(+=)");
                    System.out.println("2.(-=)");
                    System.out.println("3.(*=)");
                    System.out.println("4.(/=)");
                    System.out.println("5.(%=)");
                    System.out.println("6.(==)");
                    System.out.println("---------------------------------------------------------------------------------------");
                    System.out.print("enter value to increment original value by::");
                    int a = sc.nextInt();
                    int result = a;
                    System.out.print("Enter subchoice for assignment operators::");
                    choice2 = sc.nextInt();
                    switch (choice2) {
                        case 1:
                            System.out.println("==menu for increment=====");
                            System.out.println("1.num1 increment::");
                            System.out.println("2.num2 increment::");
                            System.out.println("-----------------------------------------------------");
                            System.out.print("enter sub-subchoice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    result += num1;
                                    System.out.println("increment num1:" + result);
                                    break;
                                case 2:
                                    result += num2;
                                    System.out.println("increment num2:" + result);
                                    break;
                                default:
                                    System.out.println("invalid increment choice.");
                            }
                            break;
                        case 2:
                            System.out.println("==menu for substraction=====");
                            System.out.println("1.num1 substraction::");
                            System.out.println("2.num2 substraction::");
                            System.out.println("-----------------------------------------------------");
                            System.out.print("enter sub-subchoice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    result -= num1;
                                    System.out.println("decrement num1:" + result);
                                    break;
                                case 2:
                                    result -= num2;
                                    System.out.println("decrement num2:" + result);
                                    break;
                                default:
                                    System.out.println("invalid decrement choice.");
                            }
                            break;

                        case 3:
                            System.out.println("==menu for multilication=====");
                            System.out.println("1.num1 multiplication::");
                            System.out.println("2.num2 multiplication::");
                            System.out.println("-----------------------------------------------------");
                            System.out.print("enter sub-subchoice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    result *= num1;
                                    System.out.println("multiple value:: " + result);
                                    break;
                                case 2:
                                    result *= num2;
                                    System.out.println("multiple value:: " + result);
                                    break;
                                default:
                                    System.out.println("invalid multiple choice.");
                            }
                            break;
                        case 4:
                            System.out.println("==menu for divide=====");
                            System.out.println("1.num1 divide::");
                            System.out.println("2.num2 divide::");
                            System.out.println("-----------------------------------------------------");
                            System.out.print("enter sub-subchoice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    result /= num1;
                                    System.out.println("divide by num1:" + result);
                                    break;
                                case 2:
                                    result /= num2;
                                    System.out.println("divide by num2:" + result);
                                    break;
                                default:
                                    System.out.println("invalid choice.");
                            }
                            break;
                        case 5:
                            System.out.println("==menu for modules=====");
                            System.out.println("1.num1 modulus::");
                            System.out.println("2.num2 modules::");
                            System.out.println("-----------------------------------------------------");
                            System.out.print("enter sub-subchoice::");
                            choice2 = sc.nextInt();
                            switch (choice2) {
                                case 1:
                                    result %= num1;
                                    System.out.println("modulus by num1:" + result);
                                    break;
                                case 2:
                                    result %= num2;
                                    System.out.println("modules by num2:" + result);
                                    break;
                                default:
                                    System.out.println("invalid choice.");
                            }
                            break;
                        case 6:
                            System.out.println("num1 and num2 are equal:: " + (num1 == num2));
                            break;
                        default:
                            System.out.println("invalid inner choice.....!");
                    }
                    break;
        //main case default-----------------------------------------------------------------------------------------------------------------------------
                default:
                    System.out.println("invalid outer choice......!");
            }
        }
        while (choice1!=6);
//outer switch end:-------------------------------------------------------------------------------------------------
    }
}
