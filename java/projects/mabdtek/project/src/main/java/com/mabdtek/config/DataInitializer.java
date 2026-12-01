package com.mabdtek.config;

import com.mabdtek.entity.Comics;
import com.mabdtek.entity.Contributor;
import com.mabdtek.entity.Genre;
import com.mabdtek.repository.ComicsRepository;
import com.mabdtek.repository.ContributorRepository;
import com.mabdtek.repository.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ComicsRepository comicsRepository;
    private final GenreRepository genreRepository;
    private final ContributorRepository contributorRepository;

    public DataInitializer(ComicsRepository comicsRepository, GenreRepository genreRepository, ContributorRepository contributorRepository) {
        this.comicsRepository = comicsRepository;
        this.genreRepository = genreRepository;
        this.contributorRepository = contributorRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (comicsRepository.count() > 0) {
            System.out.println("Database already contains comics. Skipping initialization.");
            return;
        }

        System.out.println("Initializing comics data from CSV...");
        ClassPathResource resource = new ClassPathResource("comics_data.csv");
        if (!resource.exists()) {
            System.out.println("comics_data.csv not found!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue; // Skip header
                }
                importLine(line);
            }
        }
        System.out.println("Comics initialization completed.");
    }

    private void importLine(String line) {
        String[] tokens = parseCsvLine(line);
        if (tokens.length < 11) {
            return;
        }

        String seriesTitle = tokens[0];
        String albumTitle = tokens[4];
        String genreString = tokens[5];
        String ean = tokens[6];
        String tome = tokens[7];
        String dateString = tokens[8];
        String publisher = tokens[9];
        String authorsString = tokens[10];

        if (ean == null || ean.isBlank()) {
            ean = "GEN-" + UUID.randomUUID().toString();
        }

        if (comicsRepository.existsById(ean)) {
            return;
        }

        Comics comics = new Comics();
        comics.setEan(ean);
        comics.setSeriesTitle(seriesTitle != null && !seriesTitle.isBlank() ? seriesTitle : "Unknown Series");
        comics.setAlbumTitle(albumTitle != null && !albumTitle.isBlank() ? albumTitle : "Unknown Album");
        comics.setTome(tome);
        comics.setPublisher(publisher);

        if (dateString != null && !dateString.isBlank()) {
            try {
                // Handle ISO format
                if (dateString.length() > 10) {
                    dateString = dateString.substring(0, 10);
                }
                comics.setPublicationDate(LocalDate.parse(dateString));
            } catch (Exception e) {
                // Ignore date parse error
            }
        }

        // Genres
        Set<Genre> genres = new HashSet<>();
        if (genreString != null && !genreString.isBlank()) {
            String[] genreNames = genreString.split(",");
            for (String name : genreNames) {
                String trimmedName = name.trim();
                if (!trimmedName.isEmpty()) {
                    Genre genre = genreRepository.findByGenreName(trimmedName)
                            .orElseGet(() -> {
                                Genre newGenre = new Genre();
                                newGenre.setGenreName(trimmedName);
                                return genreRepository.save(newGenre);
                            });
                    genres.add(genre);
                }
            }
        }
        comics.setGenres(genres);

        // Contributors
        Set<Contributor> contributors = new HashSet<>();
        if (authorsString != null && !authorsString.isBlank()) {
            String[] authorNames = authorsString.split(",");
            for (String fullName : authorNames) {
                fullName = fullName.trim();
                if (!fullName.isEmpty()) {
                    String firstName = "";
                    String name = fullName;
                    int lastSpace = fullName.lastIndexOf(' ');
                    if (lastSpace > 0) {
                        firstName = fullName.substring(0, lastSpace);
                        name = fullName.substring(lastSpace + 1);
                    }
                    
                    String finalName = name;
                    String finalFirstName = firstName;

                    Contributor contributor = contributorRepository.findByNameAndFirstName(finalName, finalFirstName)
                            .orElseGet(() -> {
                                Contributor newContributor = new Contributor();
                                newContributor.setName(finalName);
                                newContributor.setFirstName(finalFirstName);
                                return contributorRepository.save(newContributor);
                            });
                    contributors.add(contributor);
                }
            }
        }
        comics.setContributors(contributors);

        comicsRepository.save(comics);
    }

    private String[] parseCsvLine(String line) {
        java.util.List<String> list = new java.util.ArrayList<>();
        boolean inQuotes = false;
        StringBuilder sb = new StringBuilder();
        for (char c : line.toCharArray()) {
            if (c == '\"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                list.add(sb.toString().trim());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        list.add(sb.toString().trim());
        return list.toArray(new String[0]);
    }
}
