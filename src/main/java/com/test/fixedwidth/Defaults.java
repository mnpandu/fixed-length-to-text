package com.test.fixedwidth;

/** Global defaults for fields lacking explicit options. */
public record Defaults(Align align, char pad, boolean required, String defaultValue) {
	public static Defaults standard() {
		return new Defaults(Align.LEFT, ' ', true, null);
	}
}