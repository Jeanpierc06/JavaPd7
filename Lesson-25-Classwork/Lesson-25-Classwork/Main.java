class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  
void init(){

  // Original message
  String msg = "the big beharry";

  // Encrypt the message using number substitutions
  String encoded = "";

  for(int x=0; x<msg.length(); x++){

    char ch = msg.charAt(x);

    // Convert lowercase letters to uppercase
    ch = Character.toUpperCase(ch);

    if(ch >= 'A' && ch <= 'Z'){

      int num = (int)ch - 64;

      // Add a zero in front of single-digit numbers
      if(num < 10){
        encoded += "[0" + num + "]";
      }
      else{
        encoded += "[" + num + "]";
      }

    }
    else{
      encoded += ch;
    }
  }

  print("Original message:");
  print(msg);

  print("Encrypted message:");
  print(encoded);


  // DECRYPT the message
  String decoded = "";

  for(int x=0; x<encoded.length(); x++){

    char ch = encoded.charAt(x);

    if(ch == '['){

      // Get the number between the brackets
      int end = encoded.indexOf(']', x);

      String number = encoded.substring(x+1, end);

      int num = Integer.parseInt(number);

      // Convert number back into a letter
      decoded += (char)(num + 64);

      x = end;
    }
    else{
      decoded += ch;
    }
  }

  print("Decoded message:");
  print(decoded);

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