package model;

public class Period {

    private int id;
    private int userId;
    private String lastPeriodDate;
    private int cycleLength;
    private int periodLength;

    // Calculated values (not stored in the database)
    private String nextPeriodDate;
    private String ovulationDate;
    private String fertileStart;
    private String fertileEnd;

    public Period() {
    }

    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // User ID
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Last Period Date
    public String getLastPeriodDate() {
        return lastPeriodDate;
    }

    public void setLastPeriodDate(String lastPeriodDate) {
        this.lastPeriodDate = lastPeriodDate;
    }

    // Cycle Length
    public int getCycleLength() {
        return cycleLength;
    }

    public void setCycleLength(int cycleLength) {
        this.cycleLength = cycleLength;
    }

    // Period Length
    public int getPeriodLength() {
        return periodLength;
    }

    public void setPeriodLength(int periodLength) {
        this.periodLength = periodLength;
    }

    // Next Period Date
    public String getNextPeriodDate() {
        return nextPeriodDate;
    }

    public void setNextPeriodDate(String nextPeriodDate) {
        this.nextPeriodDate = nextPeriodDate;
    }

    // Ovulation Date
    public String getOvulationDate() {
        return ovulationDate;
    }

    public void setOvulationDate(String ovulationDate) {
        this.ovulationDate = ovulationDate;
    }

    // Fertile Window Start
    public String getFertileStart() {
        return fertileStart;
    }

    public void setFertileStart(String fertileStart) {
        this.fertileStart = fertileStart;
    }

    // Fertile Window End
    public String getFertileEnd() {
        return fertileEnd;
    }

    public void setFertileEnd(String fertileEnd) {
        this.fertileEnd = fertileEnd;
    }
}