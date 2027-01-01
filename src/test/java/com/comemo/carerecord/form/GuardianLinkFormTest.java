package com.comemo.carerecord.form;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.Test;

public class GuardianLinkFormTest {

	@Test
	void validInputTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship("母");

			assertTrue(validator.validate(form).isEmpty());
		}
	}

	@Test
	void childIdNullTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(null);
			form.setGuardianId(1L);
			form.setRelationship("母");

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("childId")));
		}
	}

	@Test
	void guardianIdNullTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(null);
			form.setRelationship("母");

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("guardianId")));
		}
	}

	@Test
	void relationshipNullTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship(null);

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("relationship")));
		}
	}

	@Test
	void relationshipEmptyTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship("");

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("relationship")));
		}
	}

	@Test
	void relationshipBlankTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship("   ");

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("relationship")));
		}
	}

	@Test
	void relationshipMaxLengthTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship("12345678901234567890");

			assertTrue(validator.validate(form).isEmpty());
		}
	}

	@Test
	void relationshipOverMaxLengthTest() {

		try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {

			Validator validator = factory.getValidator();

			GuardianLinkForm form = new GuardianLinkForm();

			form.setChildId(1L);
			form.setGuardianId(1L);
			form.setRelationship("123456789012345678901");

			assertTrue(validator.validate(form).stream()
					.anyMatch(error -> error.getPropertyPath()
							.toString().equals("relationship")));
		}
	}
}