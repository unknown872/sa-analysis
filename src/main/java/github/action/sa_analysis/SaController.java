package github.action.sa_analysis;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/sa", produces = MediaType.APPLICATION_JSON_VALUE)
@Getter
@Setter


public class SaController {
    @GetMapping
    List<Object> search(){
        return List.of(new Sa(1, "test", 5));
    }
}
