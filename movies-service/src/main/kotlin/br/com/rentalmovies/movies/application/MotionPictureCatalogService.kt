package br.com.rentalmovies.movies.application

import br.com.rentalmovies.movies.domain.MotionPicture
import br.com.rentalmovies.movies.port.MotionPictureRepository
import org.springframework.stereotype.Service

@Service
class MotionPictureCatalogService(
    private val repository: MotionPictureRepository
) {
    fun listAll(): List<MotionPicture> = repository.findAll()

    fun registerNew(movie: MotionPicture): MotionPicture = repository.save(movie)

    fun findById(id: Long): MotionPicture? = repository.findById(id).orElse(null)
}