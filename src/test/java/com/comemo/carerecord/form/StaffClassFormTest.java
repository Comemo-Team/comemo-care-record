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

public class StaffClassFormTest {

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
	private StaffClassForm createValidForm() {
		StaffClassForm form = new StaffClassForm();
		form.setStaffId(1L);
		form.setRole("担任");
		return form;
	}

	// 正常な入力
	@Test
	void validForm() {
		StaffClassForm form = createValidForm();

		Set<ConstraintViolation<StaffClassForm>> violations = validator.validate(form);

		assertTrue(violations.isEmpty());
	}

	// 保育士IDがnull
	@Test
	void staffIdNull() {
		StaffClassForm form = createValidForm();
		form.setStaffId(null);

		Set<ConstraintViolation<StaffClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("保育士を選択してください。",
				violations.iterator().next().getMessage());
	}

	// 担当区分がnull
	@Test
	void roleNull() {
		StaffClassForm form = createValidForm();
		form.setRole(null);

		Set<ConstraintViolation<StaffClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("担当区分を選択してください。",
				violations.iterator().next().getMessage());
	}

	// 担当区分が空文字
	@Test
	void roleEmpty() {
		StaffClassForm form = createValidForm();
		form.setRole("");

		Set<ConstraintViolation<StaffClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("担当区分を選択してください。",
				violations.iterator().next().getMessage());
	}

	// 担当区分が空白のみ
	@Test
	void roleBlank() {
		StaffClassForm form = createValidForm();
		form.setRole("   ");

		Set<ConstraintViolation<StaffClassForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("担当区分を選択してください。",
				violations.iterator().next().getMessage());
	}
}