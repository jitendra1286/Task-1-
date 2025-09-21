
public class Arrayfun {

    public static int linearSearch(String menu[] , String table) {

        for(int i=0; i<menu.length; i++) {

         if(menu[i].equals(table)) {

          return i;
         }

        }
        return -1;

    }

      public static void main(String[] args) {
          String menu[] = {"samosa" , "dosa" , "Aalu paratha" , "pav bhaji"};
          String table= "pav bhaji";
          
          int index = linearSearch(menu , table);
          if(index == -1) {
            System.out.println("not found");
          } else {
            System.out.println("key at valide" + index);
          }

       
     }
           

      }


