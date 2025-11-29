void main() {
    /*
     * Finra Pattern
     Write a program that generates the Finra pattern from 1 to a given number using a while loop.
     The Finra pattern is a sequence of numbers where certain numbers are replaced with specific words.
     The pattern follows these rules:
     - If a number is a multiple of 3 but not a multiple of 5, write "Fin"
     - If a number is a multiple of 5 but not a multiple of 3, write "Ra"
     - If a number is a multiple of both 3 and 5, write "Finra"
     - All other numbers remain unchanged
     */
    int number = 1;
    while (number <= 20) {
        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println("FINRA");
        } else if (number % 3 == 0 ) {
            System.out.println("FIN");
        } else if (number % 5 == 0) {
            System.out.println("RA");
        } else {
            System.out.println(number);
        }
        number++;
    }

}
