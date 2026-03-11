package com.klef.fsad.exam;

import com.klef.fsad.exam.controller.BookingController;
import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FsadExamApplicationTests {

    @Test
    void postAddReturnsSuccessMessage() {
        BookingService service = mock(BookingService.class);
        BookingController controller = new BookingController();
        controller.setService(service);

        Booking booking = new Booking();
        booking.setBookingId(101);
        booking.setName("Rahul");
        booking.setDate("2026-03-11");
        booking.setStatus("Confirmed");
        booking.setAmount(2500.0);

        when(service.addBooking(booking)).thenReturn("Booking Added Successfully!");

        assertEquals("Booking Added Successfully!", controller.add(booking));
    }

    @Test
    void getAllReturnsBookingList() {
        BookingService service = mock(BookingService.class);
        BookingController controller = new BookingController();
        controller.setService(service);

        Booking booking = new Booking();
        booking.setBookingId(101);
        booking.setName("Rahul");
        booking.setDate("2026-03-11");
        booking.setStatus("Confirmed");
        booking.setAmount(2500.0);

        when(service.getAllBookings()).thenReturn(List.of(booking));

        List<Booking> result = controller.getAllBookings();

        assertEquals(1, result.size());
        assertEquals(101, result.get(0).getBookingId());
        assertEquals("Rahul", result.get(0).getName());
    }

    @Test
    void getByIdReturnsNotFoundWhenBookingDoesNotExist() {
        BookingService service = mock(BookingService.class);
        BookingController controller = new BookingController();
        controller.setService(service);

        when(service.getBookingById(999)).thenReturn(Optional.empty());

        ResponseEntity<?> response = controller.getBookingById(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Booking ID not found!", response.getBody());
    }

    @Test
    void getByIdReturnsBookingWhenPresent() {
        BookingService service = mock(BookingService.class);
        BookingController controller = new BookingController();
        controller.setService(service);

        Booking booking = new Booking();
        booking.setBookingId(101);
        booking.setName("Rahul");

        when(service.getBookingById(101)).thenReturn(Optional.of(booking));

        ResponseEntity<?> response = controller.getBookingById(101);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        Booking responseBooking = assertInstanceOf(Booking.class, response.getBody());
        assertEquals(101, responseBooking.getBookingId());
    }
}
