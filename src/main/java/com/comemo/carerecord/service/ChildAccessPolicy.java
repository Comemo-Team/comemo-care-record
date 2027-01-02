package com.comemo.carerecord.service;

public class ChildAccessPolicy {

	public boolean canViewChild(String role, String enrollmentStatus, boolean linkedGuardian) {
		if (!"enrolled".equals(enrollmentStatus)
				&& !"graduated".equals(enrollmentStatus)
				&& !"withdrawn".equals(enrollmentStatus)) {
			return false;
		}

		if ("admin".equals(role)) {
			return true;
		}

		if (!"enrolled".equals(enrollmentStatus)) {
			return false;
		}

		if ("staff".equals(role)) {
			return true;
		}

		if ("user".equals(role)) {
			return linkedGuardian;
		}

		return false;
	}

	public boolean canWriteStaffRecord(String role, String enrollmentStatus, boolean assignedStaff) {
		if (!"staff".equals(role)) {
			return false;
		}

		if (!"enrolled".equals(enrollmentStatus)) {
			return false;
		}

		return assignedStaff;
	}

	public boolean canWriteGuardianRecord(String role, String enrollmentStatus, boolean linkedGuardian) {

		if (!"user".equals(role)) {
			return false;
		}

		if (!"enrolled".equals(enrollmentStatus)) {
			return false;
		}

		return linkedGuardian;
	}

}
