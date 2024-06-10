package com.mycompany.app.OOP;

import java.util.ArrayList;
import java.util.HashMap;

public class BookingApp {
    HashMap<String, User> idToUserMap;

    String addUser(String userId) {
        if (!idToUserMap.containsKey(userId)) {
            User newUser = new User();
            idToUserMap.put(userId, newUser);
            return "User added";
        } else {
            return "User already exists";
        }
    }

    HashMap<String, Timeslot> viewAvailability(String userId) {
        return idToUserMap.get(userId).getAvailability();
    }

    public void book(String patientId, String doctorId, String slotId) {
        if ((idToUserMap.get(doctorId).getAvailability().containsKey(slotId))
            && !idToUserMap.get(doctorId).getAvailability().get(slotId).isBooked) {
            idToUserMap.get(doctorId).getAvailability().get(slotId).isBooked = true;
        }
    }

    public void cancel(String patientId, String doctorId, Timeslot timeslot) {

    }
}
