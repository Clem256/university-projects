package com.mabdtek.entity;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SerializationTest {

    @Test
    public void testComicsSerialization() throws Exception {
        Comics comics = new Comics();
        comics.setEan("123");
        comics.setSeriesTitle("Test Series");
        comics.setAlbumTitle("Test Album");

        Genre genre = new Genre();
        genre.setGenreName("Test Genre");
        genre.setComics(Set.of(comics));
        comics.setGenres(Set.of(genre));

        Contributor contributor = new Contributor();
        contributor.setName("Doe");
        contributor.setFirstName("John");
        contributor.setComics(Set.of(comics));
        comics.setContributors(Set.of(contributor));

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(comics);

        System.out.println(json);

        assertTrue(json.contains("Test Genre"));
        assertTrue(json.contains("John"));
        // Should NOT contain the nested comics inside genre or contributor
        // The genre object in JSON is {"id":null,"genreName":"Test Genre"}
        // If it had comics, it would be {"id":null,"genreName":"Test Genre","comics":[...]}
        assertFalse(json.contains("\"comics\":[{\"ean\":\"123\""), "JSON should not contain nested comics in genre/contributor");
    }
}
