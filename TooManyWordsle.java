//Name - Len Athitsos
//Date - 23 March 2026
//Class - AP Computer Science A, Period 1
//Lab - Palabradle
import java.util.*;
import java.io.*;
public class TooManyWordsle {
    private static ArrayList<String> possible_words = new ArrayList<String>();
    private static String sorushon;
    private static final int MAX_GUESSES = 8;
    private static int guesses = MAX_GUESSES;
    private static boolean solved = false;
    public static void main(String [] args) throws IOException {
        Scanner rd = new Scanner(new File("wordle_possibles.txt"));
        while (rd.hasNextLine()) {
            possible_words.add(rd.nextLine().toUpperCase());
        }
        pln("");
        //# pln("possible words length = " + possible_words.size());
        // for(int i = 0; i < 20; i++) {
            // pln(possible_words.get((int)(Math.random() * possible_words.size())));
        // }
        puzzle(possible_words);
    }
    
    public static void puzzle(ArrayList<String> jj) {
        guesses = MAX_GUESSES;
        solved = false;
        Scanner rd = new Scanner(System.in);
        sorushon = jj.get((int)(Math.random() * jj.size()));
        //pln(sorushon);
        while (guesses > 0) {
            pln("Enter a guess (guesses remaining: " + guesses + ")");
            String user_guess = rd.nextLine().toUpperCase();
            while (user_guess.length() != sorushon.length()) {
                pln("Guess does not have 5 letters. Enter another");
                user_guess = rd.nextLine().toUpperCase();
            }
            String feedback = "";
            String altered = sorushon;
            
            char[] alt = new char[altered.length()];
            String [] fb = new String[sorushon.length()];
            for (int i = 0; i < altered.length(); i++) {
                alt[i] = altered.charAt(i);
            }
            for (int i = 0; i < sorushon.length(); i++) {
                if (user_guess.charAt(i) == sorushon.charAt(i)) {
                    fb[i] = sorushon.substring(i, i + 1);
                    alt[i] = '*';
                    altered = "";
                    for (int j = 0; j < sorushon.length(); j ++) {
                        altered += String.valueOf(alt[j]);
                    }
                }
            }
            for (int i = 0; i < sorushon.length(); i++) {
                boolean in_solution = false;
                for (int x = 0; x < sorushon.length(); x++) {
                    if (altered.charAt(x) == user_guess.charAt(i)) {
                        alt[x] = '*';
                        in_solution = true;
                    }
                }
                if (in_solution) {
                    altered = "";
                    for (int j = 0; j < sorushon.length(); j ++) {
                        altered += String.valueOf(alt[j]);
                    }
                    fb[i] = String.valueOf(Character.toLowerCase(user_guess.charAt(i)));
                }
            }
            for (int i = 0; i < sorushon.length(); i++) {
                if (fb[i] == null) {
                    fb[i] = "*";
                }
            }

            // for (int i = 0; i < sorushon.length(); i++) {
                // boolean in_solution = false;
                // for (int x = 0; x < sorushon.length(); x++) {
                    // if (altered.charAt(x) == user_guess.charAt(i)) {
                        // alt[x] = '*';
                        // in_solution = true;
                    // }
                // }
                // if (user_guess.charAt(i) == sorushon.charAt(i)) {
                    // feedback += sorushon.charAt(i);
                    // alt[i] = '*';
                    // altered = "";
                    // for (int j = 0; j < sorushon.length(); j ++) {
                        // altered += String.valueOf(alt[j]);
                    // }
                    // pln("altered = " + altered);
                // }
                
                // else if (in_solution) {
                    // altered = "";
                    // for (int j = 0; j < sorushon.length(); j ++) {
                        // altered += String.valueOf(alt[j]);
                    // }
                    // pln("altered = " + altered);
                    // feedback += Character.toLowerCase(user_guess.charAt(i));
                // }
                // else {
                    // feedback += "*";
                // }
            // }
            if (user_guess.equals(sorushon)) {
                solved = true;
            }
            if (solved) {
                break;
            }
            for (int i = 0; i < fb.length; i ++) {
                feedback += fb[i];
            }
            pln(feedback);
            guesses--;
        }
        if (solved) {
            pln("YOU WON! Type\"yes\" to play again. Type \"no\" to quit.");
        }
        else {
            pln("YOU LOST. Word was \"" + sorushon + "\". Type\"yes\" to play again. Type \"no\" to quit.");
        }
        String response = rd.nextLine();
        if (response.toUpperCase().equals("YES")) {
            puzzle(possible_words);
        }
        else {
            pln("Thank you for playing.");
        }
    }
    public static void pln(String s) {
        System.out.println(s);
    }
}
