package pl.mwsock.hateoasgame.intro;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.mwsock.hateoasgame.level.AbstractLevelController;
import pl.mwsock.hateoasgame.level.LevelDto;

@RestController
@RequestMapping("/intro")
@Slf4j
public class IntroController extends AbstractLevelController {

    private final IntroService service;
    public IntroController(IntroService service) {
        super(service);
        this.service = service;
    }

    @GetMapping("/")
    public ResponseEntity<LevelDto> completeLeve(){
        return new ResponseEntity<>(service.completeLevel(), HttpStatus.OK);
    }
}
