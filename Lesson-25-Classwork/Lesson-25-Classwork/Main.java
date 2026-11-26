class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // Challenge1: Read in the file Original.txt and store it in a variable

public static void main(String[] args) {
    String original = new String(Files.readAllBytes(Paths.get("Original.txt")));

    System.out.println(original);
}
    
  }

   // Challenge2: 
  //  Write the function encode that takes in a string
  //  and create a new string that using a caesar cipher 
  // by shifting all ascii values by 3.  Don't worry about
  // wrapping arount the alphabet.

public static String encode(String message) {
    String encoded = "";

    for (int i = 0; i < message.length(); i++) {
        char ch = message.charAt(i);
        int ascii = (int) ch;
        ascii = ascii + 3;
        encoded += (char) ascii;
    }

    return encoded;
}

  // Challenge3: 
  //  Write the function decode that takes in a string
  //  and reverses what the function in chanllenge 2
  //  so that you get the original message.

public static String decode(String message) {
    String decoded = "";

    for (int i = 0; i < message.length(); i++) {
        char ch = message.charAt(i);
        int ascii = (int) ch;
        ascii = ascii - 3;
        decoded += (char) ascii;
    }

    return decoded;
}

  
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}