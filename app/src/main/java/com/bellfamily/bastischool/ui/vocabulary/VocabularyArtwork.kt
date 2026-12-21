package com.bellfamily.bastischool.ui.vocabulary

import com.bellfamily.bastischool.learning.models.ContentId
import java.util.Collections

/** Presentation mapping only; saved task/content identities remain unchanged. */
object VocabularyArtwork {
    val paths: Map<ContentId, String> = Collections.unmodifiableMap(mapOf(
        ContentId("animal.dinosaur") to "Animals/canonical/dinosaur.png",
        ContentId("animal.snake") to "Animals/canonical/snake.png",
        ContentId("animal.whale") to "Animals/canonical/whale.png",
        ContentId("animal.horse") to "Animals/canonical/horse.png",
        ContentId("animal.crocodile") to "Animals/canonical/crocodile.png",
        ContentId("animal.fish") to "Animals/canonical/fish.png",
        ContentId("school.book") to "school_actions/board/object_book.png",
        ContentId("school.pencil") to "school_actions/board/object_pencil.png",
        ContentId("school.paper") to "school_actions/board/object_paper.png",
        ContentId("school.bag") to "school_actions/board/object_bag.png",
        ContentId("school.desk") to "school_actions/board/place_desk.png",
        ContentId("school.shelf") to "school_actions/board/place_shelf.png",
        ContentId("school.teacher") to "school_actions/board/place_teacher.png",
        ContentId("school.cup") to "school_actions/board/place_cup.png",
        ContentId("food.apple") to "vocabulary/food/apple.jpg",
        ContentId("food.banana") to "vocabulary/food/banana.jpg",
        ContentId("food.bread") to "vocabulary/food/bread.jpg",
        ContentId("food.water") to "vocabulary/food/water.jpg",
        ContentId("food.milk") to "vocabulary/food/milk.jpg",
        ContentId("food.cheese") to "vocabulary/food/cheese.jpg",
        ContentId("food.orange") to "vocabulary/food/orange.jpg",
        ContentId("food.sandwich") to "vocabulary/food/sandwich.jpg",
        ContentId("home.box") to "vocabulary/everyday/box.png",
        ContentId("home.brush") to "vocabulary/everyday/brush.png",
        ContentId("clothing.shoe") to "vocabulary/everyday/shoe.png",
        ContentId("body.tooth") to "vocabulary/everyday/tooth.png",
        ContentId("clothing.sock") to "vocabulary/clothing/sock.webp",
        ContentId("clothing.coat") to "vocabulary/clothing/coat.webp",
        ContentId("clothing.hat") to "vocabulary/clothing/hat.webp",
        ContentId("clothing.glove") to "vocabulary/clothing/glove.webp",
    ))
}
