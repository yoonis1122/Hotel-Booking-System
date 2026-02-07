package com.phegondev.Hotelphegon.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotNull(message = "check in date is required")

    private LocalDate checkInDate;

    @Future(message = "check out date must be in the future")

    private LocalDate checkOutDate;

    @Min(value = 1, message = "number of adults should not be less than one")

    private int NumOfAdults;

    @Min(value = 0, message = "number of children should not be less than zero")

    private int NumofChildren;
    private int totalNumOfGuest;
    private String bookingConfirmationCode;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;



    public void calculateTotalNumberOfGuists() {
        this.totalNumOfGuest = this.NumOfAdults + this.NumofChildren;

    }

    public void setNumOfAdults(int numOfAdults) {
        NumOfAdults = numOfAdults;
        calculateTotalNumberOfGuists();
    }

    public void setNumofChildren(int numofChildren) {
        NumofChildren = numofChildren;
        calculateTotalNumberOfGuists();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", NumOfAdults=" + NumOfAdults +
                ", NumofChildren=" + NumofChildren +
                ", totalNumOfGuest=" + totalNumOfGuest +
                ", bookingConfirmationCode='" + bookingConfirmationCode + '\'' +

                '}';
    }

    public void setConfirmationCode(String string) {
    }

    public void setNumGuests(int numGuests) {
    }
}


