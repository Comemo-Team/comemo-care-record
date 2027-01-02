package com.comemo.carerecord.form;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ChildEnrollmentStatusForm {

	@NotBlank(message = "在籍状況を選択してください。")
	@Pattern(regexp = "enrolled|graduated|withdrawn", message = "在籍状況の選択内容が正しくありません。")
	private String enrollmentStatus;
	private LocalDate leftOn;

	public ChildEnrollmentStatusForm() {

	}

	public String getEnrollmentStatus() {
		return enrollmentStatus;
	}

	public void setEnrollmentStatus(String enrollmentStatus) {
		this.enrollmentStatus = enrollmentStatus;
	}

	public LocalDate getLeftOn() {
		return leftOn;
	}

	public void setLeftOn(LocalDate leftOn) {
		this.leftOn = leftOn;
	}

}
