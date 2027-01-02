package com.comemo.carerecord.form;

import jakarta.validation.constraints.NotNull;

public class ClassEnrollmentForm {

	@NotNull(message = "クラスを選択してください。")
	private Long classId;

	public ClassEnrollmentForm() {

	}

	public Long getClassId() {
		return classId;
	}

	public void setClassId(Long classId) {
		this.classId = classId;
	}

}
