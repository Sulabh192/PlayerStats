package com.example.PlayerStats;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.util.List;
@Configuration
public class DemoData {
    @Bean CommandLineRunner seed(PlayerRepository repository) {
        return args -> { if(repository.count()==0) repository.saveAll(List.of(
            new Player("Alex Silva","Northbridge FC","Brazil","Forward","Demo",32,24,7,2700),
            new Player("Mateo Ruiz","Capital United","Spain","Midfielder","Demo",30,9,16,2500),
            new Player("Noah Mensah","Northbridge FC","Ghana","Forward","Demo",28,19,10,2200),
            new Player("Luca Rossi","Harbor City","Italy","Defender","Demo",31,3,5,2790),
            new Player("Samir Haddad","Capital United","Morocco","Midfielder","Demo",29,12,11,2400),
            new Player("Oliver Reed","Harbor City","England","Goalkeeper","Demo",34,0,0,3060)
        )); };
    }
}
