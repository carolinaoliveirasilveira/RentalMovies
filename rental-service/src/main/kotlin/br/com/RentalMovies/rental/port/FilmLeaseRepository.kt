package br.com.rentalmovies.rental.port

import br.com.rentalmovies.rental.domain.FilmLease
import org.springframework.data.jpa.repository.JpaRepository

interface FilmLeaseRepository : JpaRepository<FilmLease, Long>