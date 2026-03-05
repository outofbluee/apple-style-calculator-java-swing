package br.com.porter.calculator.model;

@FunctionalInterface
public interface MemoryObserver {
	public void valueChanged(String newValue);
}
