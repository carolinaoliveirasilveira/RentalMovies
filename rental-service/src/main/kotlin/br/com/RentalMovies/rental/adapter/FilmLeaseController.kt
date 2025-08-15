package br.com.rentalmovies.rental.adapter

import br.com.rentalmovies.rental.application.LeaseManagementService
import br.com.rentalmovies.rental.domain.FilmLease
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/film-leases")
class FilmLeaseController(
    private val leaseService: LeaseManagementService
) {
    @GetMapping
    fun getAll(): List<FilmLease> = leaseService.listAll()

    @PostMapping
    fun add(@RequestBody lease: FilmLease): FilmLease =
        leaseService.createLease(lease)
}