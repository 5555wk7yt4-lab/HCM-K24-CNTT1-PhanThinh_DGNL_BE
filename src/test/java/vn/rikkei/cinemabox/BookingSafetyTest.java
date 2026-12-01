package vn.rikkei.cinemabox;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import vn.rikkei.cinemabox.booking.BookingRepository;
import vn.rikkei.cinemabox.showtime.Showtime;
import vn.rikkei.cinemabox.showtime.ShowtimeRepository;

@SpringBootTest
@AutoConfigureMockMvc
class BookingSafetyTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ShowtimeRepository showtimeRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    void thanhToanTuChoiThiKhongTaoVeVaKhongTruGhe() throws Exception {
        Showtime showtime = showtimeRepository.findById(14L).orElseThrow();
        int seatsBefore = showtime.getAvailableSeats();
        long confirmedBefore = bookingRepository.findAll().stream()
                .filter(booking -> "CONFIRMED".equals(booking.getStatus()))
                .count();

        mvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"customerId\":2,\"showtimeId\":14,\"quantity\":5}"))
                .andExpect(status().isPaymentRequired())
                .andExpect(jsonPath("$.error").value("PAYMENT_FAILED"));

        Showtime showtimeAfter = showtimeRepository.findById(14L).orElseThrow();
        long confirmedAfter = bookingRepository.findAll().stream()
                .filter(booking -> "CONFIRMED".equals(booking.getStatus()))
                .count();

        assertEquals(seatsBefore, showtimeAfter.getAvailableSeats());
        assertEquals(confirmedBefore, confirmedAfter);
    }
}
