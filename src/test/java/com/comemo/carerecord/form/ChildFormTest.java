package com.comemo.carerecord.form;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ChildFormTest {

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
	private ChildForm createValidForm() {
		ChildForm form = new ChildForm();
		form.setFullName("テスト園児");
		form.setGender("female");
		form.setBirthDate(LocalDate.of(2023, 4, 1));
		form.setAllergies("なし");
		form.setMedicalHistory("なし");
		return form;
	}

	// 正常な入力
	@Test
	void validForm() {
		ChildForm form = createValidForm();

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertTrue(violations.isEmpty());
	}

	// 氏名が1文字
	@Test
	void fullNameOneCharacter() {
		ChildForm form = createValidForm();
		form.setFullName("あ");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 氏名が100文字
	@Test
	void fullNameOneHundredCharacters() {
		ChildForm form = createValidForm();
		form.setFullName("あ".repeat(100));

		assertTrue(validator.validate(form).isEmpty());
	}

	// 氏名がNULL
	@Test
	void fullNameNull() {
		ChildForm form = createValidForm();
		form.setFullName(null);

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("氏名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// 氏名が空文字
	@Test
	void fullNameEmpty() {
		ChildForm form = createValidForm();
		form.setFullName("");

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("氏名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// 氏名が空白のみ
	@Test
	void fullNameBlank() {
		ChildForm form = createValidForm();
		form.setFullName("   ");

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("氏名を入力してください。",
				violations.iterator().next().getMessage());
	}

	// 氏名が101文字
	@Test
	void fullNameOneHundredOneCharacters() {
		ChildForm form = createValidForm();
		form.setFullName("あ".repeat(101));

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("氏名は100文字以内で入力してください。",
				violations.iterator().next().getMessage());
	}

	// 性別がmale
	@Test
	void genderMale() {
		ChildForm form = createValidForm();
		form.setGender("male");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 性別がfemale
	@Test
	void genderFemale() {
		ChildForm form = createValidForm();
		form.setGender("female");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 性別がother
	@Test
	void genderOther() {
		ChildForm form = createValidForm();
		form.setGender("other");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 性別がNULL
	@Test
	void genderNull() {
		ChildForm form = createValidForm();
		form.setGender(null);

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("性別を選択してください。",
				violations.iterator().next().getMessage());
	}

	// 性別が空文字
	@Test
	void genderEmpty() {
		ChildForm form = createValidForm();
		form.setGender("");

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(2, violations.size());
	}

	// 性別が空白のみ
	@Test
	void genderBlank() {
		ChildForm form = createValidForm();
		form.setGender("   ");

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(2, violations.size());
	}

	// 定義されていない性別
	@Test
	void genderInvalid() {
		ChildForm form = createValidForm();
		form.setGender("invalid");

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("性別の選択内容が正しくありません。",
				violations.iterator().next().getMessage());
	}

	// 生年月日がNULL
	@Test
	void birthDateNull() {
		ChildForm form = createValidForm();
		form.setBirthDate(null);

		Set<ConstraintViolation<ChildForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("生年月日を入力してください。",
				violations.iterator().next().getMessage());
	}

	// 任意項目が未入力
	@Test
	void optionalFieldsNull() {
		ChildForm form = createValidForm();
		form.setAllergies(null);
		form.setMedicalHistory(null);

		assertTrue(validator.validate(form).isEmpty());
	}
}