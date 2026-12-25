package kadai_021;

import java.util.HashMap;

public class Dictionary_Chapter21 {
	
	public static void serach(String[] words)  {
		
	HashMap<String,String> fruit = new HashMap<>();
	
	fruit.put("apple","りんご");
	fruit.put("peach","桃");
	fruit.put("banana","バナナ");
	fruit.put("lemon","レモン");
	fruit.put("pear","梨");
	fruit.put("kiwi","キウイ");
	fruit.put("strawberry","いちご");
	fruit.put("grape","ぶどう");
	fruit.put("muscat","マスカット");
	fruit.put("cherry","さくらんぼ");
	
	for ( int i = 0; i < words.length; i++) {
		if (fruit.containsKey(words[i])) {
			System.out.println(words[i] + "の意味は" + fruit.get(words[i]));
		}else {
			System.out.println(words[i] + "は辞書に存在しません");
		}
	}
	}
}
