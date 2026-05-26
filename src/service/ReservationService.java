package service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.*;

public class ReservationService {
    private static final ReservationService instance = new ReservationService();

    private final Map<String, IRoom> rooms = new HashMap<>();
    private final Map<String, List<Reservation>> reservations = new HashMap<>();

    private ReservationService() {
    }

    public static ReservationService getInstance() {
        return instance;
    }

    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.computeIfAbsent(customer.getEmail(), k -> new ArrayList<>()).add(reservation);
        return reservation;
    }

    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : rooms.values()) {
            if (isRoomAvailable(room, checkInDate, checkOutDate)) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    private boolean isRoomAvailable(IRoom room, Date checkInDate, Date checkOutDate) {
        for (List<Reservation> customerReservations : reservations.values()) {
            for (Reservation reservation : customerReservations) {
                if (reservation.getRoom().equals(room)) {
                    if (datesOverlap(reservation.getCheckInDate(), reservation.getCheckOutDate(), checkInDate, checkOutDate)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean datesOverlap(Date existingCheckIn, Date existingCheckOut, Date newCheckIn, Date newCheckOut) {
        return existingCheckIn.before(newCheckOut) && newCheckIn.before(existingCheckOut);
    }

    public Collection<Reservation> getCustomersReservation(Customer customer) {
        return reservations.getOrDefault(customer.getEmail(), Collections.emptyList());
    }

    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            for (List<Reservation> customerReservations : reservations.values()) {
                for (Reservation reservation : customerReservations) {
                    System.out.println(reservation);
                }
            }
        }
    }

    public Collection<IRoom> findAlternativeRooms(Date checkInDate, Date checkOutDate) {
        Date newCheckIn = addDays(checkInDate, 7);
        Date newCheckOut = addDays(checkOutDate, 7);
        return findRooms(newCheckIn, newCheckOut);
    }

    public Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_YEAR, days);
        return calendar.getTime();
    }
}
