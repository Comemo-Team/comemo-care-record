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

class ClassEnrollmentFormTest {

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

	// クラスが選択されている場合
	@Test
	void validForm() {
		ClassEnrollmentForm form = new ClassEnrollmentForm();
		form.setClassId(1L);

		assertTrue(validator.validate(form).isEmpty());
	}

	// クラスが未選択の場合
	@Test
	void classIdNull() {
		ClassEnrollmentForm form = new ClassEnrollmentForm();
		form.setClassId(null);

		Set<ConstraintViolation<ClassEnrollmentForm>> violations = validator.validate(form);

		assertEquals(1, violations.size());
		assertEquals("クラスを選択してください。",
				violations.iterator().next().getMessage());
	}
}