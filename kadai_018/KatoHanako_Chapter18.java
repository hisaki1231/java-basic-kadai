package kadai_018;

public class KatoHanako_Chapter18 extends Kato_Chapter18 {

	//フィールド
		public void setGivenName() {
			givenName = "花子";
		}
		
		//抽象メソッドに具体的な処理を記述
		@Override
		public void eachIntroduce() {
			System.out.println("趣味は読書です");
			
		}
		@Override
		void method() {	
		}
	
}
