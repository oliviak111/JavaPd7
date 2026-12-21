class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){



    
    // This example we are substituting every other characters
    // with unicode characters
    char[] sub = new char[x];
    sub[x] = (char)(x+2);
    sub[x+2] = (char)(x+2);
    sub[x+4] = (char)(x+2);
    sub[x+6] = (char)(x+2);
    sub[x+8] = (char)(x+2);

    char[] sub2 = new char[x+2];
    sub2[x] = '\u3131';  //
    sub2[x+2] = '\u2020';  //
    sub2[x+4] = '\u2660';  //
    sub2[x+6] = '\u2829';  //
    sub2[x+8] = '\ua23e';  //

    print(indexOf((char)(x+2),sub));
    print(indexOf('\u3131',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

  String caesar(String h, char[] subs, char[] subs2){
    String bld="";

    for(int x=0; x<=h.length()-1; x++){
      ch=h.charAt(x);
      int ascii = (int)ch;
      if(ascii == 97){
        ascii = 99;
      }
      else if(ascii == 98){
        ascii = 100;
      }
      else if(ascii == 99){
        ascii = 101;
      }
      else if(ascii == 100){
        ascii = 102;
      }
      else if(ascii == 101){
        ascii = 103;
      }
      else if(ascii == 102){
        ascii = 104;
      }
      else if(ascii == 103){
        ascii = 105;
      }
      else if(ascii == 104){
        ascii = 106;
      }
      else if(ascii == 105){
        ascii = 107;
      }
      else if(ascii == 106){
        ascii = 108;
      }
      else if(ascii == 107){
        ascii = 109;
      }
      else{
        ascii += 2;
      }
      build += (char)ascii;
    }
    return bld;
  }

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch = s.charAt(x);
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch= s.charAt(x);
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
