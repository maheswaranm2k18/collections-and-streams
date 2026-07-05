// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;  
class Main {
          private static final String[] units = {
    "",
    " one",
    " two",
    " three",
    " four",
    " five",
    " six",
    " seven",
    " eight",
    " nine"
  }; 
  private static final String[] twoDigits = {
    " ten",
    " eleven",
    " twelve",
    " thirteen",
    " fourteen",
    " fifteen",
    " sixteen",
    " seventeen",
    " eighteen",
    " nineteen"
  };
  private static final String[] tenMultiples = {
    "",
    "",
    " twenty",
    " thirty",
    " forty",
    " fifty",
    " sixty",
    " seventy",
    " eighty",
    " ninety"
  };
  private static final String[] placeValues = {
    "",
    " thousand",
    " lakh",
    " crore",
    " arab",
    " kharab"
  };
        
  private static String convertNumber(long number) {    
    String word = "";    
    int index = 0;
    boolean firstIteration = true;
    int divisor;
    do {
      divisor = firstIteration ? 1000 : 100;
      // take 3 or 2 digits based on iteration
      int num = (int)(number % divisor);          
      if (num != 0){
        String str = ConversionForUptoThreeDigits(num);
        word = str + placeValues[index] + word;
      }
      index++;
      // next batch of digits
      number = number/divisor;
      firstIteration = false;
    } while (number > 0);
    return word;
  }
    
  private static String ConversionForUptoThreeDigits(int number) {
    String word = "";    
    int num = number % 100;
    if(num < 10){
      word = word + units[num];
    }
    else if(num < 20){
      word = word + twoDigits[num%10];
    }else{
      word = tenMultiples[num/10] + units[num%10];
    }
    
    word = (number/100 > 0)? units[number/100] + " hundred" + word : word;
    return word;
  }
    public static void main(String[] args) {
        System.out.println("Hello, World!"); 
        System.out.println("Enter the array size : ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String[] arrayElement = new String[size];
        System.out.println("Enter the array elements : ");
        for (int i = 0; i < arrayElement.length; i++) {
        arrayElement[i] = sc.next();
    }
    String[] arrayFeel = new String[size];
        System.out.println("Enter the array elements : ");
        for (int i = 0; i < arrayFeel.length; i++) {
        arrayFeel[i] = sc.next();
    }
    Map<String,Integer> feelMap = new HashMap<String, Integer>();
    feelMap.put("Happy",10);
    feelMap.put("Sad",5);
    feelMap.put("Netural",2);
    feelMap.put("None",1);
    System.out.println("Map " + feelMap);
        // for(int i = 0; i < arr.length; i++){
        //     arr[i] = sc.nextLine();
        // }
        // ArrayList<String> arry = new ArrayList<String>();
        // for(int i = 0; i < arry.size(); i++){
        //     arry.add(sc.nextLine());
        // }
        String vowels="aeiou";
        String ip[]={"3House","4Road","3Land"};
        String feel[]={"Sad","Sad","Sad"};
        //  String ip[]={"1House","1Road","1Land"};
        // String feel[]={"Happy","Sad","Happy"};
        int vQuantity=0;
        List<Integer> list = new ArrayList();
        for(String s:arrayElement){
                    int vCount=0;
                    int quantity=s.charAt(0)-'0';
                    list.add(quantity);
                    //  System.out.println("quantity");
                    System.out.println(quantity);
            for(int i=0;i<s.length();i++){
            if(vowels.contains(String.valueOf(s.charAt(i)))) {
                vCount=vCount+1;
            }
            }
            vQuantity+=vCount*quantity;
            System.out.println(vCount*quantity);
            // System.out.println("vCount");
            // System.out.println(vCount);
            }
            System.out.println(vQuantity);
            int score=0, ptr=0;
            // for (Map.Entry<String,String> entry : gfg.entrySet())
            // System.out.println("Key = " + entry.getKey() +
            //                  ", Value = " + entry.getValue());
            for(String s:arrayFeel){
                int n = list.get(ptr);
                if("Sad".equals(s)) score+=n*5;
                else if("Happy".equals(s)) score+=n*10;
                else if("Neutral".equals(s)) score+=n*2;
                else score+=1;
                ptr++;
            }
            System.out.println(score);
            double val=Math.floor((double)score/vQuantity);
            int num = (int) val;
            System.out.println(num);
            boolean flag = false;
    for (int i = 2; i <= num / 2; ++i) {
      // condition for nonprime number
      if (num % i == 0) {
        flag = true;
        break;
      }
    }

    if (!flag)
      System.out.println("Yes"+convertNumber(num));
    else
      System.out.println("No"+convertNumber(num)); 
            
        }
}