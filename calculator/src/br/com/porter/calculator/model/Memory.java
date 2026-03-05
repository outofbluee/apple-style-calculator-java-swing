package br.com.porter.calculator.model;

import java.util.LinkedHashSet;
import java.util.Set;

public class Memory {
	
	private enum CommandType {
		ALL_CLEAR, SIGNAL, NUMBER, DIVISION, MULTIPLICATION, SUBTRACTION, ADDITION, EQUALS, COMMA;
	};
	
	private static final Memory instance = new Memory();
	
	private String currentText = "";
	private String bufferText = "";
	private boolean replace = false;
	private CommandType lastOperation = null;
	
	private Set<MemoryObserver> observers = new LinkedHashSet<>();
	
	private Memory() {}

	public static Memory getInstance() {
		return instance;
	}
	
	public void addObserver(MemoryObserver observer) {
		observers.add(observer);
	}

	public String getCurrentText() {
		return currentText.isEmpty() ? "0" : currentText;
	}
	
	public void processCommand(String text) {
		
		CommandType commandType = detectCommandType(text);
		
		if(commandType == null) {
			return;
		} else if(commandType == CommandType.ALL_CLEAR) {
			currentText = "";
			bufferText = "";
			replace = false;
			lastOperation = null;
		} else if(commandType == CommandType.SIGNAL) {
			currentText = currentText.contains("-") 
					? currentText.replace("-", "") : "-" + currentText;
		} else if(commandType == CommandType.NUMBER || commandType == CommandType.COMMA) {
			currentText = replace ? text : currentText + text;
			replace = false;
		} else {
			replace = true;
			currentText = getOperationResult();
			bufferText = currentText;
			lastOperation = commandType;
		}
		
		observers.forEach(o -> o.valueChanged(getCurrentText()));
	}

	private String getOperationResult() {
		if(lastOperation == null || lastOperation == CommandType.EQUALS) {
			return currentText;
		}
		
		double bufferNumber = Double.parseDouble(bufferText.replace(",", "."));
		double currentNumber = Double.parseDouble(currentText.replace(",", "."));
		double result = 0;
		
		if(lastOperation == CommandType.ADDITION) {
			result = bufferNumber + currentNumber;
		} else if(lastOperation == CommandType.SUBTRACTION) {
			result = bufferNumber - currentNumber;
		} else if(lastOperation == CommandType.MULTIPLICATION) {
			result = bufferNumber * currentNumber;
		} else if(lastOperation == CommandType.DIVISION) {
			result = bufferNumber / currentNumber;
		}
		
		String resultString = Double.toString(result).replace(".", ",");
		boolean integer = resultString.endsWith(",0");
		
		return integer ? resultString.replace(",0", "") : resultString;
	}

	private CommandType detectCommandType(String text) {
		
		if((currentText.isEmpty() || currentText.equals("")) && text == "") {
			return null;
		}
		
		try {
			Integer.parseInt(text);
			return CommandType.NUMBER;
		} catch (NumberFormatException e) {
			if("AC".equals(text)) {
				return CommandType.ALL_CLEAR;
			} else if("±".equals(text)) {
				return CommandType.SIGNAL;
			} else if("/".equals(text)) {
				return CommandType.DIVISION;
			} else if("*".equals(text)) {
				return CommandType.MULTIPLICATION;
			} else if("+".equals(text)) {
				return CommandType.ADDITION;
			} else if("-".equals(text)) {
				return CommandType.SUBTRACTION;
			} else if("=".equals(text)) {
				return CommandType.EQUALS;
			} else if(",".equals(text) && !currentText.contains(",")) {
				return CommandType.COMMA;
			}
		}
		
		return null;
	}
	
}
