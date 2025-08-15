package br.com.rentalmovies.rental.domain

import jakarta.persistence.*
import java.time.LocalDate

@Entity
data class FilmLease(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val motionPictureId: Long,

    @Column(nullable = false)
    val leaseDate: LocalDate,

    val returnDate: LocalDate?
)