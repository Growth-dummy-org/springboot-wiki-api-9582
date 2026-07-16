package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WikiService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Wiki> items = new ArrayList<>();
    private long seq = 0;

    public List<Wiki> findAll() {
        return items;
    }

    public Wiki create(String name) {
        Wiki item = new Wiki(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Wiki item) {
        System.out.println("created wiki " + item.getId());
    }
}
