package raf.graffito.dsw.core.strategy;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SpaceCheckService {
    private SpaceCheckStrategy strategy;

    public SpaceCheckService(SpaceCheckStrategy initial) {
        this.strategy = initial;
    }

}
