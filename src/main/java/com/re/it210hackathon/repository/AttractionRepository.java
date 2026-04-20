package com.re.it210hackathon.repository;

import com.re.it210hackathon.model.Attraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AttractionRepository {
    private List<Attraction> attractions = new ArrayList<>();

    public AttractionRepository() {
        attractions.add(new Attraction(1L, "Thai Binh", "Ha Noi", "Thai Binh is a popular tourist attraction in Hanoi, Vietnam.", 4.5, "https://i.pinimg.com/1200x/e6/34/d3/e634d384fb0c31d7245d70d6f70f830d.jpg"));
        attractions.add(new Attraction(2L, "Hanoi Skyline", "Ha Noi", "Hanoi Skyline is a skyscraper in Hanoi, Vietnam.", 4.8, "https://www.hanoiskyline.com/wp-content/uploads/2023/02/Hanoi-Skyline-1.jpg"));
    }

    public List<Attraction> findAll() {
        return attractions;
    }

    public List<Attraction> searchAndFilter(String keyword) {
        return attractions.stream()
                .filter(m -> (keyword == null
                        || m.getName().toLowerCase().contains(keyword.toLowerCase())
                        || m.getLocation().toLowerCase().contains(keyword.toLowerCase()))).toList();
    }

    public void add(Attraction attrac) { attractions.add(attrac); }

    public boolean delete(Long id) {
        Attraction attraction = attractions.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
        if(attraction!=null){
            return attractions.remove(attraction);
        }
        return false;
    }

    public Attraction findById(Long id) {
        return attractions.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    public void update(Attraction updateAttrac) {
        for (int i = 0; i < attractions.size(); i++) {
            if (attractions.get(i).getId().equals(updateAttrac.getId())) {
                attractions.set(i, updateAttrac);
                return;
            }
        }
    }
}
