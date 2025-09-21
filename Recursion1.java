
public class Recursion1 {

  //  public static int tilingProblem(int n) {
     //   if (n == 0 || n == 1) {
     //       return 1

     //////   }
        // vertical 
       /// int fnm1 = tilingProblem(n-1);

        // horigontally 
       ////// int fnm2 = tilingProblem(n-2);

       /// int totways = fnm1 + fnm2 ; 
      ///  return  totways;

   /// }

    ///public static void main(String[] args) {
   ///     System.out.println(tilingProblem(5));
   /// }
   


 // public static void removeDuplicate(String str, int idx, StringBuilder newstr, boolean map[]) {

      // if(idx == str.length()) {
          // System.out.println(newstr);
           // return;
       // }

        // kam 
      //  char currchar = str.charAt(idx);
      // if(map[currchar- 'a'] = true){
        //    removeDuplicate(str, idx+1, newstr, map);
     // } else {
         //  if(map[currchar- 'a'] = true);
          //  removeDuplicate(str, idx+1, newstr.append(currchar), map);
       //     }
//}

    // public static void main(String args[]) {
       //  String str = "appnncollege";
       //  removeDuplicate( str, 0, new StringBuilder(""), new boolean[26]);
  //   }



  public static void printBinstring(int n, int lastplace, String str) {

    // base case 
    if (n == 0) {
        System.out.println(str);
        return;
        
    }

     printBinstring(n-1, 0, str+ "0");

     if(lastplace == 0){
        printBinstring(n-1, 1, str+ "1");
     }
      
  }
   
  public static void main(String[] args) {
      printBinstring(4, 0 , "");
  }
}
