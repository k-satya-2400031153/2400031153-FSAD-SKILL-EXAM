package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repository;

    public String addBooking(Booking booking) {
        repository.save(booking);
        return "Booking Added Successfully!";
    }

    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    public Optional<Booking> getBookingById(int id) {
        return repository.findById(id);
    }

    public String deleteBooking(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Booking Deleted Successfully!";
        }
        return "Booking ID not found!";
    }
}