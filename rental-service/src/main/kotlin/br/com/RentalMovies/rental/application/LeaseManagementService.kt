package br.com.rentalmovies.rental.application

import br.com.rentalmovies.rental.domain.FilmLease
import br.com.rentalmovies.rental.port.FilmLeaseRepository
import org.springframework.stereotype.Service

@Service
class LeaseManagementService(
    private val repository: FilmLeaseRepository
) {
    fun listAll(): List<FilmLease> = repository.findAll()

    fun createLease(lease: FilmLease): FilmLease = repository.save(lease)
}