package com.comemo.carerecord.form;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class SchoolClassFormTest {

	private static ValidatorFactory factory;
	private static Validator validator;

	@BeforeAll
	static void setUp() {
		factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	@AfterAll
	static void tearDown() {
		factory.close();
	}

	// 正常な入力データを作成する
	private SchoolClassForm createValidForm() {
		SchoolClassForm form = new SchoolClassForm();
		form.setFiscalYear(2026);
		form.setClassName("いちご組");
		return form;
	}

	// 正常な入力
	@Test
	void validForm() {
		SchoolClassForm form = createValidForm();

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertTrue(violations.isEmpty());
	}

	// クラス名が1文字
	@Test
	void classNameOneCharacter() {
		SchoolClassForm form = createValidForm();
		form.setClassName("あ");

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertTrue(violations.isEmpty());
	}

	// クラス名が50文字
	@Test
	void classNameFiftyCharacters() {
		SchoolClassForm form = createValidForm();
		form.setClassName("あ".repeat(50));

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertTrue(violations.isEmpty());
	}

	// 年度がnull
	@Test
	void fiscalYearNull() {
		SchoolClassForm form = createValidForm();
		form.setFiscalYear(null);

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("年度を入力してください。",
				violations.iterator().next().getMessage());
	}

	// クラス名がnull
	@Test
	void classNameNull() {
		SchoolClassForm form = createValidForm();
		form.setClassName(null);

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("クラス名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// クラス名が空文字
	@Test
	void classNameEmpty() {
		SchoolClassForm form = createValidForm();
		form.setClassName("");

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("クラス名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// クラス名が空白のみ
	@Test
	void classNameBlank() {
		SchoolClassForm form = createValidForm();
		form.setClassName("   ");

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("クラス名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// クラス名が51文字
	@Test
	void classNameFiftyOneCharacters() {
		SchoolClassForm form = createValidForm();
		form.setClassName("あ".repeat(51));

		Set<ConstraintViolation<SchoolClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("クラス名は50文字以内で入力してください。",
				violations.iterator().next().getMessage());
	}
}