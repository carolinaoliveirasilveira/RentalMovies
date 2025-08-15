package br.com.rentalmovies.movies.adapter

import br.com.rentalmovies.movies.application.MotionPictureCatalogService
import br.com.rentalmovies.movies.domain.MotionPicture
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/motion-pictures")
class MotionPictureController(
    private val catalogService: MotionPictureCatalogService
) {
    @GetMapping
    fun getAll(): List<MotionPicture> = catalogService.listAll()

    @PostMapping
    fun add(@RequestBody movie: MotionPicture): MotionPicture =
        catalogService.registerNew(movie)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): MotionPicture? =
        catalogService.findById(id)
}