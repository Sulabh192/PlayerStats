package com.example.PlayerStats;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@RestController
@RequestMapping("/api/football")
public class FootballController {
    private final String key;
    private final RestClient client = RestClient.builder().baseUrl("https://v3.football.api-sports.io").build();
    public FootballController(@Value("${football.api.key:}") String key) { this.key = key; }
    @GetMapping("/search")
    public Map<?,?> search(@RequestParam String name) {
        if (name.trim().length()<4 || name.length()>100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Enter a surname of at least four characters");
        return call("/players/profiles", Map.of("search",name.trim()));
    }
    @GetMapping("/stats")
    public Map<?,?> stats(@RequestParam int id, @RequestParam int season) {
        if(id<=0 || season<1900 || season>2100) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid player or season");
        return call("/players", Map.of("id",String.valueOf(id),"season",String.valueOf(season)));
    }
    private Map<?,?> call(String path, Map<String,String> params) {
        if(key.isBlank()) throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Configure FOOTBALL_API_KEY first");
        try {
            Map<?,?> result = client.get().uri(b -> { b.path(path); params.forEach((k,v)->b.queryParam(k,v)); return b.build(); }).header("x-apisports-key",key).retrieve().body(Map.class);
            if(result==null) throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Empty provider response");
            return result;
        } catch(RestClientException e) { throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,"Soccer provider request failed"); }
    }
}
