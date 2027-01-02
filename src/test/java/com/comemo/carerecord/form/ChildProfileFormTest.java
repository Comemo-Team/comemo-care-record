package com.comemo.carerecord.form;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ChildProfileFormTest {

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

	// 全項目を入力した場合
	@Test
	void validForm() {
		ChildProfileForm form = new ChildProfileForm();

		form.setCharacteristics("人見知り");
		form.setLikes("絵本");
		form.setDislikes("大きな音");

		assertTrue(validator.validate(form).isEmpty());
	}

	// 全項目が未入力の場合
	@Test
	void allFieldsNull() {
		ChildProfileForm form = new ChildProfileForm();

		assertTrue(validator.validate(form).isEmpty());
	}
}