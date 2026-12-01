package com.mabdtek.project.service;

import com.mabdtek.entity.Comment;
import com.mabdtek.repository.CommentRepository;
import com.mabdtek.service.CommentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {
    @Mock
    private CommentRepository commentRepository;

    @InjectMocks
    private CommentService commentService;

    @Test
    void shouldReturnAllComment(){
        Comment comment = new Comment();
        comment.setId(1);

        when(commentRepository.findAll()).thenReturn(List.of(comment));

        List<Comment> comments = commentService.getAll();

        assertEquals(1, comments.size());
        verify(commentRepository).findAll();
    }

    @Test
    void shouldGetCommentById() {
        Comment comment = new Comment();
        comment.setId(1);

        when(commentRepository.findById(1)).thenReturn(Optional.of(comment));

        Optional<Comment> result = commentService.getById(1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldCreateComment() {
        Comment comment = new Comment();
        when(commentRepository.save(comment)).thenReturn(comment);

        Comment createdComment = commentService.create(comment);

        assertNotNull(createdComment);
        verify(commentRepository).save(comment);
    }

    @Test
    void shouldUpdateComment() {
        Comment existingComment = new Comment();
        existingComment.setId(1);

        Comment comment = new Comment();
        comment.setContent("Très bonne lecture.");

        when(commentService.getById(1)).thenReturn(Optional.of(existingComment));
        when(commentRepository.save(existingComment)).thenReturn(existingComment);

        Optional<Comment> result = commentService.update(1, comment);

        assertTrue(result.isPresent());
        assertEquals("Très bonne lecture.", existingComment.getContent());
        verify(commentRepository).findById(1);
        verify(commentRepository).save(existingComment);
    }

    @Test
    void shouldDeleteComment() {
        commentService.delete(1);
        verify(commentRepository).deleteById(1);
    }
}
