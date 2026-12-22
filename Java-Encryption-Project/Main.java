class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  
void init(){

  
  String msg = "the big beharry";

  
  String encoded = "";

  for(int x=0; x<msg.length(); x++){

    char ch = msg.charAt(x);

    // convert lowercase letters to uppercase
    ch = Character.toUpperCase(ch);

    if(ch >= 'A' && ch <= 'Z'){

      int num = (int)ch - 64;

      // add a zero in front of single digit numbers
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


  // decrypt the message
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


  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}