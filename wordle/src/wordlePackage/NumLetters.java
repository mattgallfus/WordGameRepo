package wordlePackage;

public class NumLetters {
	private int num;
	private int originalNum;
	
	public NumLetters() {
		num = 1;
		originalNum = 1;
	}
	
	public int getNum() {
		return num;
	}
	
	public void incrementNum() {
		num++;
	}
	
	public void decrementNum() {
		num--;
	}
	
	public void setOriginalNum() {
		originalNum = num;
	}
	
	public void resetNum() {
		num = originalNum;
	}
}
