package com.comemo.carerecord.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class GuardianLinkForm {

	@NotNull(message = "園児を選択してください")
	private Long childId;

	@NotNull(message = "保護者を選択してください")
	private Long guardianId;

	@NotBlank(message = "続柄を選択してください")
	@Size(max = 20, message = "続柄は20文字以内で入力してください")
	private String relationship;

	public GuardianLinkForm() {

	}

	public Long getChildId() {
		return childId;
	}

	public void setChildId(Long childId) {
		this.childId = childId;
	}

	public Long getGuardianId() {
		return guardianId;
	}

	public void setGuardianId(Long guardianId) {
		this.guardianId = guardianId;
	}

	public String getRelationship() {
		return relationship;
	}

	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}

}
