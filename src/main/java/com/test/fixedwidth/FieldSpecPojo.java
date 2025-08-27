package com.test.fixedwidth;

public class FieldSpecPojo {
	private String name;
	private int startPos;
	private int endPos;
	private String align; // "LEFT" | "RIGHT"
	private char padChar;
	private boolean required;
	private String defaultValue;
	private boolean filler;
	private int ordinal;

	// constructor
	public FieldSpecPojo(String name, int startPos, int endPos, String align, char padChar, boolean required,
			String defaultValue, boolean filler, int ordinal) {
		this.name = name;
		this.startPos = startPos;
		this.endPos = endPos;
		this.align = align;
		this.padChar = padChar;
		this.required = required;
		this.defaultValue = defaultValue;
		this.filler = filler;
		this.ordinal = ordinal;
	}

	// getters
	public String getName() {
		return name;
	}

	public int getStartPos() {
		return startPos;
	}

	public int getEndPos() {
		return endPos;
	}

	public String getAlign() {
		return align;
	}

	public char getPadChar() {
		return padChar;
	}

	public boolean isRequired() {
		return required;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public boolean isFiller() {
		return filler;
	}

	public int getOrdinal() {
		return ordinal;
	}
}
