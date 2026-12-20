package wordlePackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainWindow implements KeyListener{
	private static JFrame window;
	private static JFrame winWindow;
	private static JPanel mainPanel;
	private static JPanel[] blocks;
	private static TextBlock[] textBlocks;
	private static int index; 
	private static int row;
	private static String lastLetter;
	private static JLabel theWord; 
	
	public MainWindow(){
		window = new JFrame("Matthew's Word Game");
		blocks = new JPanel[30];
		textBlocks = new TextBlock[30];
		row = 1;
		index = 0;
		lastLetter = new String();
		
		winWindow = new JFrame();
		winWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		winWindow.setSize(660, 550);
		winWindow.setLocationRelativeTo(window);
		winWindow.setAlwaysOnTop(true);
		
		JPanel winPanel = new JPanel(new BorderLayout());
		winPanel.setBackground(Color.GREEN);
		winWindow.add(winPanel);
		
		JLabel winLabel = new JLabel("You Won!");
		winLabel.setFont(new Font("Arial", Font.BOLD, 50));
		winLabel.setForeground(Color.BLACK);
		
		JLabel emojiLabel = new JLabel();
		Icon emoji = new ImageIcon("src/wordlePackage/ThumbsupEmoji.png");
		emojiLabel.setIcon(emoji);
		
		winPanel.add(winLabel, BorderLayout.NORTH);
		winPanel.add(emojiLabel, BorderLayout.CENTER);
		
		window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		window.setSize(700, 500);
		window.setLocationRelativeTo(null);
		window.setLayout(new BorderLayout(15, 15));
		
		window.addKeyListener(this);
		
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(Color.DARK_GRAY);
		window.add(titlePanel, BorderLayout.NORTH);
		
		JLabel title = new JLabel("Matthew's Word Game");
		title.setFont(new Font("Times New Roman", Font.BOLD, 40));
		title.setForeground(Color.WHITE);
		
		titlePanel.add(title, BorderLayout.CENTER);
		
		mainPanel = new JPanel(new GridLayout(6, 5, 10, 10));
		
		window.add(mainPanel, BorderLayout.CENTER);
		
		for(int i = 0; i < 30; i++) {
			blocks[i] = new JPanel();
			blocks[i].setSize(30, 30);
			blocks[i].setBackground(Color.GRAY);
			
			
			JPanel textPanels = new JPanel(new BorderLayout());
			textPanels.setSize(15, 10);
			blocks[i].add(textPanels);
			
			mainPanel.add(blocks[i]);
			
			textBlocks[i] = new TextBlock(i);
			textBlocks[i].getTextField().setEditable(false);
			textBlocks[i].getTextField().addKeyListener(this);
			textBlocks[i].getTextField().setSize(25, 25);
			textBlocks[i].getTextField().setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
			textBlocks[i].getTextField().setFont(new Font("Arial", Font.BOLD, 29));
			
			textPanels.add(textBlocks[i].getTextField(), BorderLayout.CENTER);
		}
		
		textBlocks[0].getTextField().setEditable(true);
		textBlocks[0].getTextField().requestFocus();
		
		JPanel restartPanel = new JPanel();
		window.add(restartPanel, BorderLayout.SOUTH);
		
		theWord = new JLabel();
		restartPanel.add(theWord);
		
		JButton restartButton = new JButton("Restart");
		
		restartButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				reset();
			}
		});
		
		restartPanel.add(restartButton);
		
		window.setVisible(true);
	}
	
	private static void updateBlockToGreen(int index) {
		blocks[index].setBackground(Color.GREEN);
	}
	
	private static void updateBlockToYellow(int index) {
		blocks[index].setBackground(Color.YELLOW);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		if(!(index == 4 || index == 9 || index == 14 || index == 19 || index == 24 || index == 29)) {
			if(e.getKeyChar() <= 122 && e.getKeyChar() >= 97) {
				String str = new String();
				str += e.getKeyChar();
				textBlocks[index].getTextField().setText(str);
				textBlocks[index].getTextField().setEditable(false);
				textBlocks[++index].getTextField().setEditable(true);
				textBlocks[index].getTextField().requestFocus();
			}
		}else if(textBlocks[index].getTextField().getText().length() > 1) {
			textBlocks[index].getTextField().setText(textBlocks[index].getTextField().getText().substring(0, 0));
		}
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
			if(index % 5 != 0) {
				textBlocks[index].getTextField().setText(null);
				textBlocks[index].getTextField().setEditable(false);
			}
			
			switch(row) {
				case 1:
					if(index < 5 && index > 0) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				case 2:
					if(index < 10  && index > 5) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				case 3:
					if(index < 15 && index > 10) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				case 4:
					if(index < 20 && index > 15) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				case 5:
					if(index < 25 && index > 20) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				case 6:
					if(index < 30 && index > 25) {
						index -= 1;
						textBlocks[index].getTextField().setEditable(true);
						textBlocks[index].getTextField().requestFocus();
					}
					break;
				default:
					System.out.print("Error1");
			}
		}
		
		if(e.getKeyChar() == '\n' ) {
			String s = new String();
			switch(row) {
				case 1: 
					for(int i = 0; i < 5; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				case 2: 
					for(int i = 5; i < 10; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				case 3: 
					for(int i = 10; i < 15; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				case 4: 
					for(int i = 15; i < 20; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				case 5: 
					for(int i = 20; i < 25; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				case 6: 
					for(int i = 25; i < 30; i++) {
						s += textBlocks[i].getTextField().getText();
					}
					break;
				default:
					System.out.print("Error2");
			}
			
			if(WordHandler.validWord(s) && checkWord(s, row)) {
				setRowTextBlocksLocked(row);
				row++;
				switch (row) {
					case 2:
						index = 5;
						break;
					case 3:
						index = 10;
						break;
					case 4:
						index = 15;
						break;
					case 5:
						index = 20;
						break;
					case 6:
						index = 25;
						break;
					case 7:
						lastLetter = textBlocks[index].getTextField().getText();
						window.requestFocus();
						break;
					default:
						System.out.print("Error3");
 				}
				
				if(row != 7) {
					textBlocks[index].getTextField().setEditable(true);
					textBlocks[index].getTextField().requestFocus();
				}
			}
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(!(e.getKeyChar() <= 122 && e.getKeyChar() >= 97)) {
			textBlocks[index].getTextField().setText(null);
		}
		
		if(index == 29 && e.getKeyChar() == '\n') {
			textBlocks[index].getTextField().setText(lastLetter);
		}
	}
	
	private boolean checkWord(String wordEntered, int row) {
		String chosenWord = WordHandler.getWord();
		
		if(wordEntered.length() != chosenWord.length()) {
			return false;
		}
		
		for(int i = 0; i < chosenWord.length(); i++) {
			if(chosenWord.charAt(i) == wordEntered.charAt(i) && WordHandler.getUniqueLetters().get(wordEntered.substring(i, i + 1)).getNum() > 0) {
				updateBlockToGreen(i + ((row - 1) * 5));
				WordHandler.getUniqueLetters().get(wordEntered.substring(i, i + 1)).decrementNum();
			}
		}
		
		for(int i = 0; i < chosenWord.length(); i++) {
			if(WordHandler.getUniqueLetters().containsKey(wordEntered.substring(i, i + 1)) && WordHandler.getUniqueLetters().get(wordEntered.substring(i, i + 1)).getNum() > 0) {
				updateBlockToYellow(i + ((row - 1) * 5));
				WordHandler.getUniqueLetters().get(wordEntered.substring(i, i + 1)).decrementNum();
			}
		}
		
		for (Map.Entry<String, NumLetters> entry : WordHandler.getUniqueLetters().entrySet()) {
		    entry.getValue().resetNum();
		}
		
		if(wordEntered.equals(chosenWord)) {
			winWindow.setVisible(true);
		}else if(row == 6) {
			showTheWord();
		}
		
		return true;
	}
	
	private void setRowTextBlocksLocked(int row) {
		for(int i = 0; i < 5; i++) {
			textBlocks[(i + ((row - 1) * 5))].getTextField().setEditable(false);
		}
	}
	
	private void reset() {
		window.setVisible(false);
		for(int i = 0; i < 30; i++) {
			blocks[i].setBackground(Color.GRAY);
			textBlocks[i].getTextField().setText(null);
		}
		
		row = 1;
		index = 0;
		textBlocks[index].getTextField().requestFocus();
		theWord.setText(null);
		winWindow.setVisible(false);
		window.setVisible(true);
		
		WordHandler.resetHandler();
	}
	
	private static void showTheWord() {
		theWord.setText("The word was " + " '" + WordHandler.getWord() + "' ");
	}
}


