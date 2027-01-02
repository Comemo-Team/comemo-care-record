package com.comemo.carerecord.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ChildAccessPolicyTest {

	private final ChildAccessPolicy policy = new ChildAccessPolicy();

	@Test
	void adminCanViewEnrolledChild() {
		assertTrue(policy.canViewChild("admin", "enrolled", false));
	}

	@Test
	void adminCanViewGraduatedChild() {
		assertTrue(policy.canViewChild("admin", "graduated", false));
	}

	@Test
	void adminCanViewWithdrawnChild() {
		assertTrue(policy.canViewChild("admin", "withdrawn", false));
	}

	@Test
	void staffCanViewEnrolledChild() {
		assertTrue(policy.canViewChild("staff", "enrolled", false));
	}

	@Test
	void staffCannotViewGraduatedChild() {
		assertFalse(policy.canViewChild("staff", "graduated", false));
	}

	@Test
	void staffCannotViewWithdrawnChild() {
		assertFalse(policy.canViewChild("staff", "withdrawn", false));
	}

	@Test
	void linkedGuardianCanViewEnrolledChild() {
		assertTrue(policy.canViewChild("user", "enrolled", true));
	}

	@Test
	void unlinkedGuardianCannotViewEnrolledChild() {
		assertFalse(policy.canViewChild("user", "enrolled", false));
	}

	@Test
	void guardianCannotViewGraduatedChild() {
		assertFalse(policy.canViewChild("user", "graduated", true));
	}

	@Test
	void guardianCannotViewWithdrawnChild() {
		assertFalse(policy.canViewChild("user", "withdrawn", true));
	}

	@Test
	void unknownRoleCannotViewChild() {
		assertFalse(policy.canViewChild("unknown", "enrolled", true));
	}

	@Test
	void nullRoleCannotViewChild() {
		assertFalse(policy.canViewChild(null, "enrolled", true));
	}

	@Test
	void invalidEnrollmentStatusCannotViewChild() {
		assertFalse(policy.canViewChild("admin", "unknown", false));
	}

	@Test
	void nullEnrollmentStatusCannotViewChild() {
		assertFalse(policy.canViewChild("admin", null, false));
	}

	@Test
	void assignedStaffCanWriteRecord() {
		assertTrue(policy.canWriteStaffRecord("staff", "enrolled", true));
	}

	@Test
	void unassignedStaffCannotWriteRecord() {
		assertFalse(policy.canWriteStaffRecord("staff", "enrolled", false));
	}

	@Test
	void staffCannotWriteGraduatedChildRecord() {
		assertFalse(policy.canWriteStaffRecord("staff", "graduated", true));
	}

	@Test
	void staffCannotWriteWithdrawnChildRecord() {
		assertFalse(policy.canWriteStaffRecord("staff", "withdrawn", true));
	}

	@Test
	void adminCannotWriteStaffRecord() {
		assertFalse(policy.canWriteStaffRecord("admin", "enrolled", true));
	}

	@Test
	void guardianCannotWriteStaffRecord() {
		assertFalse(policy.canWriteStaffRecord("user", "enrolled", true));
	}

	@Test
	void unknownRoleCannotWriteStaffRecord() {
		assertFalse(policy.canWriteStaffRecord("unknown", "enrolled", true));
	}

	@Test
	void nullRoleCannotWriteStaffRecord() {
		assertFalse(policy.canWriteStaffRecord(null, "enrolled", true));
	}

	@Test
	void invalidEnrollmentStatusCannotWriteStaffRecord() {
		assertFalse(policy.canWriteStaffRecord("staff", "unknown", true));
		assertFalse(policy.canWriteStaffRecord("staff", null, true));
	}

	@Test
	void linkedGuardianCanWriteRecord() {
		assertTrue(policy.canWriteGuardianRecord("user", "enrolled", true));
	}

	@Test
	void unlinkedGuardianCannotWriteRecord() {
		assertFalse(policy.canWriteGuardianRecord("user", "enrolled", false));
	}

	@Test
	void guardianCannotWriteGraduatedChildRecord() {
		assertFalse(policy.canWriteGuardianRecord("user", "graduated", true));
	}

	@Test
	void guardianCannotWriteWithdrawnChildRecord() {
		assertFalse(policy.canWriteGuardianRecord("user", "withdrawn", true));
	}

	@Test
	void adminCannotWriteGuardianRecord() {
		assertFalse(policy.canWriteGuardianRecord("admin", "enrolled", true));
	}

	@Test
	void staffCannotWriteGuardianRecord() {
		assertFalse(policy.canWriteGuardianRecord("staff", "enrolled", true));
	}

	@Test
	void unknownRoleCannotWriteGuardianRecord() {
		assertFalse(policy.canWriteGuardianRecord("unknown", "enrolled", true));
	}

	@Test
	void nullRoleCannotWriteGuardianRecord() {
		assertFalse(policy.canWriteGuardianRecord(null, "enrolled", true));
	}

	@Test
	void invalidEnrollmentStatusCannotWriteGuardianRecord() {
		assertFalse(policy.canWriteGuardianRecord("user", "unknown", true));
		assertFalse(policy.canWriteGuardianRecord("user", null, true));
	}
}