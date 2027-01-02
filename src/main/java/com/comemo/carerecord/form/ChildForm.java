package com.comemo.carerecord.form;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ChildForm {

	@NotBlank(message = "氏名を入力してください。")
	@Size(max = 100, message = "氏名は100文字以内で入力してください。")
	private String fullName;

	@NotBlank(message = "性別を選択してください。")
	@Pattern(regexp = "male|female|other", message = "性別の選択内容が正しくありません。")
	private String gender;

	@NotNull(message = "生年月日を入力してください。")
	private LocalDate birthDate;
	private String allergies;
	private String medicalHistory;

	public ChildForm() {

	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getAllergies() {
		return allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getMedicalHistory() {
		return medicalHistory;
	}

	public void setMedicalHistory(String medicalHistory) {
		this.medicalHistory = medicalHistory;
	}

}
