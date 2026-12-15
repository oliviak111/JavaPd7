class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){


    // This example we are substituting every other characters
    // with unicode characters
    char[] sub = new char[x+2];
    sub[0] = (char)(x+2);
    sub[1] = (char)(x+4);
    sub[2] = (char)(x+6);
    sub[3] = (char)(x+8);
    sub[4] = (char)(x+10);

    char[] sub2 = new char[x+2];
    sub2[0] = '\u3131';  //
    sub2[1] = '\u2020';  //
    sub2[2] = '\u2660';  //
    sub2[3] = '\u2829';  //
    sub2[4] = '\ua23e';  //

    print(indexOf((char)(x+2),sub));
    print(indexOf('\u3131',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch = txt.charAt(x);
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
