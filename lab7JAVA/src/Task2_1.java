import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class Developer {
    private final String name;
    private final Set<String> languages;

    public Developer(String name, Set<String> languages) {
        this.name = name;
        this.languages = languages;
    }

    public String getName() {
        return name;
    }

    public Set<String> getLanguages() {
        return languages;
    }
}

public class Task2_1 {
    public Set<String> getAllTeamLanguages(List<Developer> team) {
        return team.stream()
                   .map(Developer::getLanguages)     
                   .flatMap(Set::stream)               
                   .collect(Collectors.toSet());      
    }
}
