package wordlePackage;

import javax.swing.JTextField;

public class TextBlock {
	private JTextField text;
	private int index;
	
	public TextBlock(int index) {
		text = new JTextField(3);
		
		
		this.index = index; 
	}
	
	public JTextField getTextField() {
		return text;
	}
	
	public int getIndex() {
		return index;
	}
}
