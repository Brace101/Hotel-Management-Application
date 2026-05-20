package africa.semicolon.hotelManagement.data.repositories;

import africa.semicolon.hotelManagement.data.models.Guest;

import java.util.ArrayList;
import java.util.List;

public class GuestRepositoryImpl implements GuestRepository {

    private List<Guest> guests = new ArrayList<>();

    @Override
    public Guest save(Guest guest) {
        guests.add(guest);
        return guest;
    }

    @Override
    public Guest findById(int id) {
        for (Guest guest : guests) {
            if (guest.getId() == id) {
                return guest;
            }
        }
        return null;
    }

    @Override
    public List<Guest> findAll() {
        return guests;
    }

    @Override
    public void deleteById(int id) {
        guests.removeIf(guest -> guest.getId() == id);
    }

    @Override
    public int count() {
        return guests.size();
    }
}
