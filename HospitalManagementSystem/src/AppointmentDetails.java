public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = checkText(date);
        this.time = checkText(time);
        this.room = checkText(room);
    }

    private String checkText(String value) {
        if (value == null || value.isBlank()) {
            return "Not assigned";
        }
        return value;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
