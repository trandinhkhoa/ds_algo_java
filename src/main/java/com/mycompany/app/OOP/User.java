package com.mycompany.app.OOP;

import java.util.Date;
import java.util.HashMap;

public class User {
    HashMap<String, Timeslot> availabilities;

    HashMap<String, Timeslot> getAvailability() {
        return null;
    }

    void addAvailability(Date start, Date end) {
        Timeslot newSlot = new Timeslot();
        availabilities.put(newSlot.start.toString()+newSlot.end.toString(), newSlot);
    }

    void removeAvailability(String id) {
        availabilities.remove(id);
    }
}
