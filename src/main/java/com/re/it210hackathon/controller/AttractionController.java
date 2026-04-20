package com.re.it210hackathon.controller;

import com.re.it210hackathon.model.Attraction;
import com.re.it210hackathon.repository.AttractionRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/attraction")
public class AttractionController {
    private final AttractionRepository attractionRepository;

    public AttractionController(AttractionRepository attractionRepository) {
        this.attractionRepository = attractionRepository;
    }

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                       Model model) {

        List<Attraction> list = attractionRepository.searchAndFilter(keyword);
        model.addAttribute("list", list);
        model.addAttribute("keyword", keyword);
        return "attraction-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("attraction", new Attraction());
        return "attraction-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("attraction") Attraction attraction,
                       BindingResult result, HttpServletRequest request) {
        if (result.hasErrors()) {
            return "attraction-form";
        }

        String fileName = "avatar-default.jpg";

        if (attraction.getId() != null) {
            Attraction oldAttraction = attractionRepository.findById(attraction.getId());
            if (oldAttraction != null && oldAttraction.getCoverImage() != null) {
                fileName = oldAttraction.getCoverImage();
            }
        }

//        if (attraction.getCoverImage() != null && !attraction.getCoverImage().isEmpty()) {
//
//            fileName = System.currentTimeMillis() + "_" + attraction.getCoverImage().substring(attraction.getCoverImage().lastIndexOf("/") + 1);
//
//            String uploadDir = request.getServletContext().getRealPath("/resources/");
//
//            try {
//                File folder = new File(uploadDir);
//                if (!folder.exists()) folder.mkdirs();
//
//                attraction.getCoverImage().transferTo(new Attraction());
//
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//
//        }

        Attraction attrac = new Attraction();
        attrac.setId(attraction.getId());
        attrac.setName(attraction.getName());
        attrac.setLocation(attraction.getLocation());
        attrac.setDescription(attraction.getDescription());
        attrac.setRating(attraction.getRating());
        attrac.setCoverImage(fileName);

        if(attraction.getId() == null){
            attractionRepository.add(attrac);
        } else {
            attractionRepository.update(attrac);
        }

        return "redirect:/attraction";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Attraction attrac = attractionRepository.findById(id);
        if (attrac == null) {
            return "redirect:/attraction";
        }

        model.addAttribute("attraction", attrac);
        return "attraction-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        attractionRepository.delete(id);
        return "redirect:/attraction";
    }
}
