package com.comemo.carerecord.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StaffClassForm {

	@NotNull(message = "保育士を選択してください。")
	private Long staffId;

	@NotBlank(message = "担当区分を選択してください。")
	private String role;

	public StaffClassForm() {

	}

	public Long getStaffId() {
		return staffId;
	}

	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
