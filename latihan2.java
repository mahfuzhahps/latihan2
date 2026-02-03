import java.util.Scanner;
public class latihan2 {
    public static void main(String[] args) {
        //2.1 convert celcius to fahrenheit
        // Scanner input = new Scanner(System.in);
        // System.out.print("Degree in Celcius: ");
        // double celcius = input.nextDouble();
        // double fahrenheit = (9.0 / 5) * celcius + 32;
        // System.out.println(celcius + " celcius is " + fahrenheit + " fahrenheit");

        //2.2 computer the volume of a cyclinder
        // Scanner input = new Scanner (System.in);
        // System.out.print("radius: ");
        // double r = input.nextDouble();
        // System.out.print("length: ");
        // double length = input.nextDouble();
        // double area = r * r * Math.PI;
        // double volume = area * length;
        // System.out.printf("The area is %.2f%n", area);
        // System.out.printf("The volume is %.2f%n", volume);

        //2.3 convert feet into meters
        // Scanner input = new Scanner(System.in);
        // System.out.print("a value for feet: ");
        // double feet = input.nextDouble();
        // double meters = feet * 0.305;
        // System.out.println(feet + " feet is " + meters + " meters");

        // 2.4 convert pounds into kilograms
        // Scanner input = new Scanner(System.in);
        // System.out.print("a number in pounds: ");
        // double pounds = input.nextDouble();
        // double kilo = pounds * 0.454;
        // System.out.println(pounds + " pounds is " + kilo + " kilograms");

        // 2.5 financial aplication
        // Scanner input = new Scanner(System.in);
        // System.out.print("the subtotal: ");
        // double subtotal = input.nextDouble();
        // System.out.print("a gratiuty rate: ");
        // double gratuityRate = input.nextDouble();

        // double gratuity = subtotal * gratuityRate / 100;
        // double total = subtotal + gratuity;

        // System.out.println("The gratuity is $" + gratuity + " and total is $" + total);

        // 2.6 sum the digits in an integer
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a number between 0 and 1000: ");
        // int number = input.nextInt();
        // int sum = 0;
        // while (number > 0) {
        //     sum += number % 10;
        //     number /= 10;
        // }
        // System.out.println("The sum of the digits is " + sum);

        // 2.7 find the number of years
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the number of minutes: ");
        // long minutes = input.nextLong();
        // long minutesPerYear = 365 * 24 * 60;
        // long minutesPerDay = 24 * 60;
        // long years = minutes / minutesPerYear; 
        // long remainingMinutes = minutes % minutesPerYear;
        // long days = remainingMinutes / minutesPerDay;

        // System.out.print(minutes + " minutes is approximately " + years + " years and " + days + " days");        
        
        // 2.8 current time
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the time zone offset to GMT: ");
        // long timeZone = input.nextLong();
        // long totalMilliseconds = System.currentTimeMillis();
        // long totalSeconds = totalMilliseconds / 1000;
        // long currentSecond = totalSeconds % 60;
        // long totalMinutes = totalSeconds / 60;
        // long currentMinute = totalMinutes % 60;
        // long totalHours = totalMinutes / 60;
        // long currentHour = (totalHours + timeZone) % 24;
        // if (currentHour < 0) {
        //     currentHour += 24;
        // }
        // System.out.printf("The current time is %02d:%02d:%02d%n", currentHour, currentMinute, currentSecond );

        // 2.9 physics: acceleration
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter v0, v1, and t: ");
        // double v0 = input.nextDouble();
        // double v1 = input.nextDouble();
        // double t = input.nextDouble();
        // double a = (v1 - v0) / t;
        // System.out.printf("The average acceleration is %.4f%n", a);

        // 2.10 science: calculating energy
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the amount of water in kilograms: ");
        // double water = input.nextDouble();
        // System.out.print("Enter the initial temperature: ");
        // double initialTemperature = input.nextDouble();
        // System.out.print("Enter the final temperature: ");
        // double finalTemperature = input.nextDouble();
        // double energy = water * (finalTemperature - initialTemperature) * 4184;
        // System.out.printf("The energy needed %.1f%n", energy);

        // 2.11 population projection
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the number of years: ");
        // int years = input.nextInt();
        // int population = 312_032_486;
        // int secondsPerYear = 365 * 24 * 60 * 60;
        // double birthsPerYear = secondsPerYear / 7.0;
        // double deathPerYear = secondsPerYear / 13.0;
        // double immigrantPerYear = secondsPerYear / 45.0;

        // double populationChangePerYear = birthsPerYear + immigrantPerYear - deathPerYear;
        // double finalPopulation = population + populationChangePerYear * years;

        // System.out.println("The population in " + years + " years is " + (int)finalPopulation);

        // 2.12 physics: finding runway length
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter speed and accelerration: ");
        // double v = input.nextDouble();
        // double a = input.nextDouble();
        // double length = (v * v) / (2 * a);
        // System.out.printf("The minimum runway length for this airplane is %.3f%n", length);

        // 2.13 financial application: compound value
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter trhe monthly saving amount: ");
        // double save = input.nextDouble();
        // double rate = 1 + 0.00417;
        // double balance = 0;
        // balance = (balance + save) * rate;
        // balance = (balance + save) * rate;
        // balance = (balance + save) * rate;
        // balance = (balance + save) * rate;
        // balance = (balance + save) * rate;
        // balance = (balance + save) * rate;
        // System.out.printf("After the sixth month, the account value is $%.2f%n", balance);

        // 2.14 health application: computing BMI
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter weight in pounds: ");
        // double w = input.nextDouble();
        // System.out.print("Enter height in inches: ");
        // double h = input.nextDouble();
        // double weight = w * 0.45359237;
        // double height = h * 0.0254;
        // double bmi = weight / (height * height);
        // System.out.printf(" BMI is %.4f%n", bmi);

        // 2.15 geometry: distrance of two points
        // Math.pow(a, 0.5)
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter x1 and y1: ");
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // System.out.print("Enter x2 and y2: ");
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double dx = x2 - x1;
        // double dy = y2 - y1;
        // double distance = Math.pow(dx * dx + dy * dy, 0.5);
        // System.out.println(" The distance the two points is " + distance);

        // 2.16 geometry: area of a hexagon
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the side: ");
        // double s = input.nextDouble();
        // double area = (3 * Math.pow(3, 0.5) / 2) * Math.pow(s,2);
        // System.out.printf("The area of the haxagon is %.4f%n", area);

        // 2.17 science: wind-chill temperature
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the temperature in Fahrenheit between -58 ºF and 41ºF: ");
        // double t = input.nextDouble();
        // System.out.print("Enter the wind speed (>=2) in miles per hour: ");
        // double v = input.nextDouble();
        // double wind = 35.74 + (0.6215 * t) - (35.75 * Math.pow(v, 0.16)) + (0.4275 * t * Math.pow(v, 0.16));
        // System.out.printf(" The wind chill index is %.5f%n", wind);

        // 2.18 print a table
        // System.out.println("a   b  pow(a, b)");
        // System.out.println("1   2  "  + (int) Math.pow(1,2));
        // System.out.println("2   3  "  + (int) Math.pow(2,3));
        // System.out.println("3   4  "  + (int) Math.pow(3,4));
        // System.out.println("4   5  "  + (int) Math.pow(4,5));
        // System.out.println("5   6  "  + (int) Math.pow(5,6));
        // System.out.println();

        // 2.19 geometry: area of a triangle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter three oints for a triangle: ");
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double x3 = input.nextDouble();
        // double y3 = input.nextDouble();
        // double side1 = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        // double side2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        // double side3 = Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2));
        // double s = (side1 + side2 + side3) / 2;
        // double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        // System.out.printf("The area of the triangle is %.1f%n", area);

        // 2.20 financial application: calculate interest
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter balance and interest rate (e.g., 3 for 3%): ");
        // double balance = input.nextDouble();
        // double rate = input.nextDouble();
        // double interest = balance * (rate / 1200);
        // System.out.printf("The interest is %.5f%n", interest);

        // 2.21 financial application: calculate future investment value
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter investment amount: ");
        // double invest = input.nextDouble();
        // System.out.print("Enter annual interest rate in percentage: ");
        // double annualRate = input.nextDouble();
        // System.out.print("Enter number of years: ");
        // int years = input.nextInt();
        // double monthlyRate = annualRate / 1200;
        // int months = years * 12;
        // double futureInvesmentValue = invest * (Math.pow((1 + monthlyRate),months));
        // System.out.printf("Accumulated value is $%.2f%n",futureInvesmentValue);

        // 2.22 fnancial application: monetary units
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter an amount in integer: ");
        // int amount = input.nextInt();
        // int dollars = amount / 100;
        // int cents = amount % 100;
        // System.out.println("The input " + amount + " represent " + dollars + " dollars and " + cents + " cents");

        // 2.23 Cost of driving
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the driving distance: ");
        double distance = input.nextDouble();
        System.out.print("Enter miles per gallon: ");
        double miles = input.nextDouble();
        System.out.print("Enter price per gallon: ");
        double price = input.nextDouble();
        double gallons = distance / miles;
        double cost = gallons * price;
        System.out.printf("TRhe cost of driving is $%.2f%n", cost);

        input.close();
    }
}
