package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.strategy.SpaceCheckService;
import raf.graffito.dsw.core.strategy.SpaceCheckStrategy;
import raf.graffito.dsw.core.strategy.SumAreaSpaceCheckStrategy;
import raf.graffito.dsw.core.strategy.MatrixSpaceCheckStrategy;

import java.awt.event.ActionEvent;

public class SwitchCheckSpaceStrategyAction extends AbstractGraffAction {

    public SwitchCheckSpaceStrategyAction() {
        putValue(NAME, "Switch Space Check Strategy");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        SpaceCheckService service = ApplicationFramework.getInstance().getSpaceCheckService();
        SpaceCheckStrategy current = service.getStrategy();

        SpaceCheckStrategy next;
        String nextName;

        if (current instanceof SumAreaSpaceCheckStrategy) {
            next = new MatrixSpaceCheckStrategy();
            nextName = "Provera pomocu matrice";
        } else {
            next = new SumAreaSpaceCheckStrategy();
            nextName = "Provera pomocu sabiranja povrsina";
        }

        service.setStrategy(next);

        // poruka korisniku (najčistije preko messageGenerator-a)
        ApplicationFramework.getInstance()
                .getMessageGenerator()
                .info("Promenjena strategija provere prostora na: " + nextName);
    }
}
