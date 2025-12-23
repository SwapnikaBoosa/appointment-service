package com.example.demo.enumType;

import java.time.LocalTime;

public enum SlotType {
	
	SLOT_1("Morning Slot", LocalTime.of(9, 0), LocalTime.of(12, 0)),
    SLOT_2("Afternoon Slot", LocalTime.of(14, 0), LocalTime.of(16, 0)),
    SLOT_3("Evening Slot", LocalTime.of(18, 0), LocalTime.of(21, 0));

    private final String label;
    private final LocalTime startTime;
    private final LocalTime endTime;

    SlotType(String label, LocalTime startTime, LocalTime endTime) {
        this.label = label;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getLabel() {
        return label;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }
}
