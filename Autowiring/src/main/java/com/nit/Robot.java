package com.nit;

public class Robot {

    Chip chip;

    public void setChip(Chip chip) {
        this.chip = chip;
    }

    @Override
    public String toString() {
        return "Robot [chip=" + chip + "]";
    }
}