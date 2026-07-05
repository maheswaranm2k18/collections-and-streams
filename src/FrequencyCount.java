import java.util.HashMap;
import java.util.Map;

public class FrequencyCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "abababachedg";
		int count = 1;
		HashMap<Character, Integer> frequenceLetter = new HashMap<>();
		for(int i = 0; i < name.length()-1; i++){
			if(!frequenceLetter.containsKey(name.charAt(i))){
				frequenceLetter.put(name.charAt(i), name.charAt(i)+1);
			} else {
				frequenceLetter.put(name.charAt(i), 1);
			}
		}
		for(Map.Entry<Character, Integer> entry : frequenceLetter.entrySet()) {
			System.out.println("Key = " + entry.getKey() +
                    ", Value = " + entry.getValue());
		}

	}

}
