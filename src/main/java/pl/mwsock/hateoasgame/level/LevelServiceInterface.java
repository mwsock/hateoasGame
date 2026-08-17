package pl.mwsock.hateoasgame.level;

public interface LevelServiceInterface {
    LevelDto start(String name);
    LevelDto lookAround();
    LevelDto inspect();
    LevelDto goForward();
    LevelDto goBackward(); // Added
    LevelDto turnLeft();   // Added
    LevelDto turnRight();  // Added
}