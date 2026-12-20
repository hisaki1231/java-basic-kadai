package kadai_018;

abstract public class Kato_Chapter18 {
	
	//フィールド
	abstract void method();
	public String familyName = "加藤";
	public String givenName;
	public String address= "東京都中野区〇×";
	public String eachIntroduce;
	
	//メソッド
	public void commonIntroduce() {
		System.out.println("名前は" + familyName + givenName + "です");
	}
	public void eachIntroduce() {
		System.out.println("住所は" + address + "です");
	}
	public void execIntroduce() {
		System.out.println(eachIntroduce + "です");
	}
	
	
}
