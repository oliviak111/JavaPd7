class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    // This example we are substituting every other characters
    // with unicode characters
    char[] sub = new char[26];
    sub[0] = 'a';
    sub[1] = 'b';
    sub[2] = 'c';
    sub[3] = 'd';
    sub[4] = 'e';
    sub[5] = 'f';
    sub[6] = 'g';
    sub[7] = 'h';
    sub[8] = 'i';
    sub[9] = 'j';
    sub[10] = 'k';
    sub[11] = 'l';
    sub[12] = 'm';
    sub[13] = 'n';
    sub[14] = 'o';
    sub[15] = 'p';
    sub[16] = 'q';
    sub[17] = 'r';
    sub[18] = 's';
    sub[19] = 't';
    sub[20] = 'u';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';

    char[] sub2 = new char[26];
    sub2[0] = '\u3131';  //
    sub2[1] = '\u2020';  //
    sub2[2] = '\u2660';  //
    sub2[3] = '\u2829';  //
    sub2[4] = '\ua23e';  //
    sub2[5] = '\u037a';  //
    sub2[6] = '\u03c8';  //
    sub2[7] = '\u090b';  //
    sub2[8] = '\u06fe';  //
    sub2[9] = '\u0730';  //
    sub2[10] = '\u0747';  //
    sub2[11] = '\u0948';  //
    sub2[12] = '\u0981';  //
    sub2[13] = '\u00E0';  //
    sub2[14] = '\ufffd';  //
    sub2[15] = '\uFFCD';  //
    sub2[16] = '\uFE5D';  //
    sub2[17] = '\ufe3c';  //
    sub2[18] = '\ufe3b';  //
    sub2[19] = '\ufdfa';  //
    sub2[20] = '\u2042';  //
    sub2[21] = '\u270d';  //
    sub2[22] = '\u3004';  //
    sub2[23] = '\u1f06';  //
    sub2[24] = '\u10e6';  //
    sub2[25] = '\u0a22';  //

    print(indexOf('a',sub));
    print(indexOf('\u3131',sub2));
    
    String file = Input.readFile("Original.txt");
    String caesarMsg = caesar(file,sub,sub2);
    String encodedMsg = subEncryption(caesarMsg, sub, sub2);
    String bld = "";
    for(int x = 2; x < encodedMsg.length()-1;x+=2){
      bld += encodedMsg.substring(x,x+2);
    }
    bld += encodedMsg.substring(0,2);
    Input.writeFile("Encode.txt",bld);

  
    
    
  }
//caesar cipher by 2
  String caesar(String h, char[] subs, char[] subs2){
    String bld="";

    for(int x=0; x<=h.length()-1; x++){
      char ch = h.charAt(x);
      int ascii = (int)ch;
      if(ascii == 90){
        ascii = 66;
      }
      else if(ascii == 122){
        ascii = 98;
      }
      else if(ascii == 89){
        ascii = 65;
      }
      else if(ascii == 121){
        ascii = 97;
      }
      else{
        ascii += 2;
      }
      bld += (char)ascii;
    }
    return bld;
  }


  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch;
    int index=0;
    
    for(int x=0; x<=s.length()-1; x++){
      ch= s.charAt(x);
      index = indexOf(ch, sub);
      if(index!=-1 && x % 2 != 0){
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
