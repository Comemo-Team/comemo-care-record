package com.comemo.carerecord.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SchoolClassForm {

	@NotNull(message = "年度を入力してください。")
	private Integer fiscalYear;

	@NotBlank(message = "クラス名を入力してください。")
	@Size(max = 50, message = "クラス名は50文字以内で入力してください。")
	private String className;

	public SchoolClassForm() {

	}

	public Integer getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

}
