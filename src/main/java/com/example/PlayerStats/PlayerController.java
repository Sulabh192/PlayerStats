package com.example.PlayerStats;
import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerRepository repository;
    public PlayerController(PlayerRepository repository) { this.repository = repository; }
    @GetMapping
    public List<Player> list(@RequestParam(defaultValue="") String search, @RequestParam(defaultValue="") String position, @RequestParam(defaultValue="goals") String sort) {
        String q=search.toLowerCase(Locale.ROOT);
        Comparator<Player> order = switch(sort) {
            case "assists" -> Comparator.comparingInt(p -> p.assists);
            case "goalsPer90" -> Comparator.comparingDouble(Player::getGoalsPer90);
            case "minutes" -> Comparator.comparingInt(p -> p.minutes);
            default -> Comparator.comparingInt(p -> p.goals);
        };
        return repository.findAll().stream().filter(p -> (p.name+" "+p.club+" "+p.nationality).toLowerCase(Locale.ROOT).contains(q))
            .filter(p -> position.isBlank() || p.position.equalsIgnoreCase(position)).sorted(order.reversed().thenComparing(p -> p.name)).toList();
    }
    @GetMapping("/{id}")
    public Player get(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Player not found")); }
}
