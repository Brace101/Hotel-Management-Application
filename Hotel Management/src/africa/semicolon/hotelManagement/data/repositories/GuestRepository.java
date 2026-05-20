package africa.semicolon.hotelManagement.data.repositories;

import africa.semicolon.hotelManagement.data.models.Guest;

import java.util.List;

public interface GuestRepository {
    Guest save(Guest guest);

    Guest findById(int id);

    List<Guest> findAll();

    void deleteById(int id);

    int count();
}
