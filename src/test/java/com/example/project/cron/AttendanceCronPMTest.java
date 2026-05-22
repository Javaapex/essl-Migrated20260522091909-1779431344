```java
package com.example.project.cron;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    public void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    public void testSendDailyEmail() {
        // Test with null parameters
        attendanceCronPM.sendDailyEmail();
        verify(attendanceController).sendAttendanceEmailHtml(null, null, null, "Cron");
    }

    @Test
    public void testSendDailyEmail_LogsError() {
        // Test with exception
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException());
        attendanceCronPM.sendDailyEmail();
        verify(attendanceController).sendAttendanceEmailHtml(null, null, null, "Cron");
        verify(attendanceCronPM).log.error("Error while executing daily attendance cron", any(RuntimeException.class));
    }

    @Test
    public void testSendWeeklyEmail() {
        // Test with valid parameters
        when(weeklyReportService.getWeekStartMonday(any(LocalDate.class))).thenReturn(LocalDate.now());
        attendanceCronPM.sendWeeklyEmail();
        verify(attendanceController).sendWeeklyAttendanceEmailHtml(anyString(), anyString());
    }

    @Test
    public void testSendWeeklyEmail_PreviousWeek() {
        // Test with previous week's Monday
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(1);
        when(weeklyReportService.getWeekStartMonday(any(LocalDate.class))).thenReturn(currentMonday);
        attendanceCronPM.sendWeeklyEmail();
        verify(attendanceController).sendWeeklyAttendanceEmailHtml(currentMonday.toString(), "Cron");
    }

    @Test
    public void testSendWeeklyEmail_LogsError() {
        // Test with exception
        when(weeklyReportService.getWeekStartMonday(any(LocalDate.class))).thenReturn(LocalDate.now());
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenThrow(new RuntimeException());
        attendanceCronPM.sendWeeklyEmail();
        verify(attendanceController).sendWeeklyAttendanceEmailHtml(anyString(), "Cron");
        verify(attendanceCronPM).log.error("Error while executing weekly attendance cron", any(RuntimeException.class));
    }
}
```