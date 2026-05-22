**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert that application starts successfully
2. `AttendanceController`:
	* `buildSummary` method: assert that summary string is correctly formatted
	* `sendAttendanceEmailHtml` method: assert that email is sent successfully
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert that email is sent successfully

**Automated Test Plan**

1. Integration Tests:
	* Test SOAP client connectivity
	* Test email service connectivity
	* Test weekly attendance report service connectivity
2. API Tests:
	* Test attendance API endpoints (e.g. GET /api/attendance, POST /api/attendance)
	* Test attendance API error handling (e.g. invalid input, unauthorized access)
3. Regression Suite:
	* Test attendance controller methods (e.g. `sendAttendanceEmailHtml`, `buildSummary`)
	* Test attendance service methods (e.g. `getAttendanceRecords`, `saveAttendanceRecord`)

**Manual Test Cases**

1. User Flow 1: Attendance Record Creation
	* Steps:
		1. Log in to application
		2. Navigate to attendance record creation page
		3. Fill out attendance record form
		4. Submit attendance record
	* Expected Results:
		1. Attendance record is created successfully
		2. Attendance record is displayed on attendance record list page
2. User Flow 2: Attendance Report Generation
	* Steps:
		1. Log in to application
		2. Navigate to attendance report generation page
		3. Select date range
		4. Generate attendance report
	* Expected Results:
		1. Attendance report is generated successfully
		2. Attendance report is displayed on attendance report page

**Version-Migration Focus**

1. Dependency version changes:
	* Test that application still compiles and runs with updated dependencies
	* Test that application still functions correctly with updated dependencies
2. Runtime version changes:
	* Test that application still functions correctly on updated runtime environment
	* Test that application still compiles and runs on updated runtime environment
3. API changes:
	* Test that API endpoints still function correctly
	* Test that API error handling still functions correctly
4. Database changes:
	* Test that database schema still functions correctly
	* Test that database queries still function correctly