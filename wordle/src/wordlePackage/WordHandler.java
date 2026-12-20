package wordlePackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class WordHandler {
	public WordHandler() {
		words = new HashSet<String>();
		File listFile = new File("src/wordlePackage/WordleAllowedGuessesList");
		
		try {
			Scanner reader = new Scanner(listFile);
			String line = new String();
			char[] word = new char [5];
			
			int i = 0;
			int index = 0;
			
			while(reader.hasNextLine()) {
				line = reader.nextLine();
				i = 0;
				
				while(i < line.length()) {
					index = 0;
					while(i < line.length() && index < 5 && line.charAt(i) >= 97 && line.charAt(i) <= 122) {
						word[index] = line.charAt(i);
						index++;
						i++;
					}

					if(index == 5) {
						String str = new String();
						for(int k = 0; k < 5; k++) {
							str += word[k];
						}
						words.add(str);
					}
		
					i++;
				}
			}
			reader.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		chosenWord = generateWord();
		mapWord();
	}
	
	public static String generateWord() {
		Random random = new Random();
		
		return (String) words.toArray()[random.nextInt(words.size())];
	}
	
	public static void resetHandler() {
		generateWord();
		mapWord();
	}
	
	private static void mapWord() {
		uniqueLetters = new HashMap<String, NumLetters>();
		
		for(int i = 0; i < chosenWord.length(); i++) {
			if(uniqueLetters.containsKey(chosenWord.substring(i, i + 1))) {
				uniqueLetters.get(chosenWord.substring(i, i + 1)).incrementNum();
			}else {
				uniqueLetters.put(chosenWord.substring(i, i + 1), new NumLetters());
			}
		}
		
		for (Map.Entry<String, NumLetters> entry : WordHandler.getUniqueLetters().entrySet()) {
		    entry.getValue().setOriginalNum();
		}
	}
	
	public static String getWord(){
		return chosenWord;
	}
	
	public static Map<String, NumLetters> getUniqueLetters(){
		return uniqueLetters;
	}
	
	public static boolean validWord(String enteredWord) {
		return words.contains(enteredWord);
	}
	
	private static Set<String> words;
	private static String chosenWord; 
	private static Map<String, NumLetters> uniqueLetters;
}
