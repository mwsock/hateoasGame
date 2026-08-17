package pl.mwsock.hateoasgame.level;

    import lombok.RequiredArgsConstructor;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;

    @RequiredArgsConstructor
    public class AbstractLevelController {
        private final LevelServiceInterface levelService;

        @GetMapping("/startLevel/{name}")
        public ResponseEntity<LevelDto> gameIntro(@PathVariable String name) {
            return new ResponseEntity<>(levelService.start(name), HttpStatus.OK);
        }

        @GetMapping("/action/look_around")
        public ResponseEntity<LevelDto> lookAround() {
            return new ResponseEntity<>(levelService.lookAround(), HttpStatus.OK);
        }

        @GetMapping("/action/inspect")
        public ResponseEntity<LevelDto> inspect() {
            return new ResponseEntity<>(levelService.inspect(), HttpStatus.OK);
        }

        @GetMapping("/action/go_forward")
        public ResponseEntity<LevelDto> goForward() {
            return new ResponseEntity<>(levelService.goForward(), HttpStatus.OK);
        }

        @GetMapping("/action/go_backward") // Added
        public ResponseEntity<LevelDto> goBackward() {
            return new ResponseEntity<>(levelService.goBackward(), HttpStatus.OK);
        }

        @GetMapping("/action/turn_left") // Added
        public ResponseEntity<LevelDto> turnLeft() {
            return new ResponseEntity<>(levelService.turnLeft(), HttpStatus.OK);
        }

        @GetMapping("/action/turn_right") // Added
        public ResponseEntity<LevelDto> turnRight() {
            return new ResponseEntity<>(levelService.turnRight(), HttpStatus.OK);
        }
    }