package edu.shadsluiter.comments.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.shadsluiter.comments.data.CommentsDAO;
import edu.shadsluiter.comments.model.AppComment;

@Controller
public class MainController {

    private final CommentsDAO commentsDAO = new CommentsDAO();

    @GetMapping("/")
    public String index(
            @RequestParam(name = "author", defaultValue = "") String author,
            Model model) {

        List<AppComment> allComments = commentsDAO.getComments();

        List<AppComment> filteredComments = allComments;

        if (!author.isBlank()) {
            filteredComments = allComments.stream()
                    .filter(comment -> author.trim()
                            .equalsIgnoreCase(comment.getAuthor()))
                    .toList();
        }

        model.addAttribute("comments", filteredComments);
        model.addAttribute("author", author);
        model.addAttribute("displayedCount", filteredComments.size());
        model.addAttribute("totalCount", allComments.size());

        return "index";
    }

    @PostMapping("/submitComment")
    public String submitComment(
            @RequestParam("author") String author,
            @RequestParam("content") String content) {

        commentsDAO.addComment(author, content);

        return "redirect:/";
    }
}