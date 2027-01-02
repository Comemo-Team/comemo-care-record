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

class ChildEnrollmentStatusFormTest {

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
	private ChildEnrollmentStatusForm createValidForm() {
		ChildEnrollmentStatusForm form = new ChildEnrollmentStatusForm();

		form.setEnrollmentStatus("enrolled");

		return form;
	}

	// 在籍
	@Test
	void statusEnrolled() {
		ChildEnrollmentStatusForm form = createValidForm();

		assertTrue(validator.validate(form).isEmpty());
	}

	// 卒園
	@Test
	void statusGraduated() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("graduated");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 退園
	@Test
	void statusWithdrawn() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("withdrawn");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 在籍状況がNULL
	@Test
	void statusNull() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus(null);

		Set<ConstraintViolation<ChildEnrollmentStatusForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("在籍状況を選択してください。",
				violations.iterator().next().getMessage());
	}

	// 在籍状況が空文字
	@Test
	void statusEmpty() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("");

		Set<ConstraintViolation<ChildEnrollmentStatusForm>> violations = validator.validate(form);

		assertEquals(2, violations.size());
	}

	// 在籍状況が空白のみ
	@Test
	void statusBlank() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("   ");

		Set<ConstraintViolation<ChildEnrollmentStatusForm>> violations = validator.validate(form);

		assertEquals(2, violations.size());
	}

	// 定義されていない在籍状況
	@Test
	void statusInvalid() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("invalid");

		Set<ConstraintViolation<ChildEnrollmentStatusForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("在籍状況の選択内容が正しくありません。",
				violations.iterator().next().getMessage());
	}

	// 卒園・退園日が入力されている場合
	@Test
	void leftOnEntered() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("graduated");
		form.setLeftOn(LocalDate.of(2026, 3, 31));

		assertTrue(validator.validate(form).isEmpty());
	}

	// 卒園・退園日が未入力の場合
	@Test
	void leftOnNull() {
		ChildEnrollmentStatusForm form = createValidForm();
		form.setEnrollmentStatus("withdrawn");
		form.setLeftOn(null);

		assertTrue(validator.validate(form).isEmpty());
	}
}