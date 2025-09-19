package com.ohgiraffers.request.post;

import com.ohgiraffers.request.board.BoardDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PostService {
    private final PostMapper postMapper;
    public PostService(PostMapper postMapper) {
        this.postMapper = postMapper;
    }
    public List<PostDTO> findAllPosts() {
        System.out.println(postMapper.findAllPosts());
        return postMapper.findAllPosts();

    }
    @Transactional
    public void addNewPost(PostDTO newPostDTO) {
        newPostDTO.setCreatedAt(java.time.LocalDateTime.now());
        postMapper.addNewPost(newPostDTO);
    }
}
