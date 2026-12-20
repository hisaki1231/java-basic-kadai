package kadai_018;

public class KatoTaro_Chapter18 extends Kato_Chapter18{
	
	//フィールド
	public void setGivenName() {
		givenName = "太郎";
	}
	
	//抽象メソッドに具体的な処理を記述
	@Override
	public void eachIntroduce() {
		System.out.println("Javaが得意です");
	}
	
	@Override
	void method() {
	}

}
