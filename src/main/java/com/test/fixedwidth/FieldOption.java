package com.test.fixedwidth;

/** Per-field overrides (all optional). */
public record FieldOption(Align align, Character pad, Boolean required, String defaultValue) {
	public static FieldOption of(Align a, Character p, Boolean r, String d) {
		return new FieldOption(a, p, r, d);
	}
}
