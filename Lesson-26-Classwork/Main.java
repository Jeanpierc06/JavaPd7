class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }

  void print(Object o) {
    System.out.println(o);
  }

  void init() {

    String[] sub = new String[26];
    String[] sub2 = new String[26];

    for(int x = 0; x < 26; x++) {
      sub[x] = "" + (char)('A' + x);
      sub2[x] = String.format("%02d", x + 1);
    }

    String file = Input.readFile("Original.txt");

    String encodedMsg = subEncryption(file, sub, sub2);
    Input.writeFile("Encode.txt", encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
  }

  String subEncryption(String s, String[] sub, String[] sub2) {

    String bld = "";

    for(int x = 0; x < s.length(); x++) {

      char ch = s.charAt(x);

      if(sub[0].length() == 1) {

        if(Character.isLetter(ch)) {
          boolean lower = Character.isLowerCase(ch);

          int index = indexOf(
            ("" + ch).toUpperCase(), sub
          );

          if(index != -1) {
            if(lower) {
              bld += "l";
            }
            bld += sub2[index] + " ";
          }
        }
        else if(ch == ' ') {
          bld += "SP ";
        }
        else if(ch == '\n') {
          bld += "NL ";
        }
        else {
          bld += ch + " ";
        }
      }
      else {

        String[] parts = s.trim().split("\\s+");

        for(int y = 0; y < parts.length; y++) {
          String token = parts[y];

          if(token.equals("SP")) {
            bld += " ";
          }
          else if(token.equals("NL")) {
            bld += "\n";
          }
          else {
            boolean lower = token.startsWith("l");

            if(lower) {
              token = token.substring(1);
            }

            int index = indexOf(token, sub);

            if(index != -1) {
              char letter = sub2[index].charAt(0);

              if(lower) {
                letter = Character.toLowerCase(letter);
              }

              bld += letter;
            }
          }
        }

        break;
      }
    }

    return bld;
  }

  int indexOf(String ch, String[] arry) {
    for(int x = 0; x < arry.length; x++) {
      if(arry[x].equals(ch)) {
        return x;
      }
    }
    return -1;
  }
}