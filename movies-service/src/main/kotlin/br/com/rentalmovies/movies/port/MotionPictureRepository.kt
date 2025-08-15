package br.com.rentalmovies.movies.port

import br.com.rentalmovies.movies.domain.MotionPicture
import org.springframework.data.jpa.repository.JpaRepository

interface MotionPictureRepository : JpaRepository<MotionPicture, Long>