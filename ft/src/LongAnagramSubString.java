import java.util.ArrayList;
import java.util.List; 
public class LongAnagramSubString {

   String max = "";
public void longstring(String string){
   //List<String> li = new ArrayList<>();
   String[] str = string.split("");
   for(int i =0 ; i<string.length() ;i++)
   {  
    List<String> li = new ArrayList<>();
    li.add(str[i]);
    for(int j =i+1 ; j<string.length();j++){
        li.add(str[j]);
        //List<String> rev = new ArrayList<>(li);
        //Collections.reverse(rev);
        if(li.equals(li.reversed())){
         if(li.size() > max.length()){
         max = String.join("",li);
        }      
        }
    }
    }
    System.out.println(max);

    
   }
   public static void main(String[] args) {
      LongAnagramSubString ls = new LongAnagramSubString();
      ls.longstring("abaicacecec");
       }


     }
   

