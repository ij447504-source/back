package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class GuestbookController {
    private final GuestbookRepository guestbookRepository;

    // 1. 목록 페이지 (최신순)
    @GetMapping("/guestbook")
    public String list(Model model) {
        model.addAttribute("list", guestbookRepository.findAllByOrderByIdDesc());
        return "list";
    }

    // 2. 작성 폼 페이지
    @GetMapping("/guestbook/write")
    public String writeForm() {
        return "write";
    }

    // 3. 저장 로직 (저장 후 목록으로 redirect)
    @PostMapping("/guestbook/write")
    public String save(String author, String content) {
        Guestbook guestbook = Guestbook.builder()
                .author(author)
                .content(content)
                .build();
        guestbookRepository.save(guestbook);
        return "redirect:/guestbook";
    }

    // 4. 삭제 로직 (삭제 후 목록으로 redirect)
    @PostMapping("/guestbook/{id}/delete")
    public String delete(@PathVariable Long id) {
        guestbookRepository.deleteById(id);
        return "redirect:/guestbook";
    }
}
