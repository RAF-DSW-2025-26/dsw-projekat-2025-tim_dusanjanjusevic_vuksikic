package raf.graffito.dsw.core.commands;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.MessageType;
import raf.graffito.dsw.core.Slide;
import raf.graffito.dsw.core.slideElements.SlideElement;

public class AddElementCommand implements Command{

    private Slide slide;
    private SlideElement element;

    public AddElementCommand(Slide slide, SlideElement element) {
        this.slide = slide;
        this.element = element;
    }

    @Override
    public void execute(){
        double MIN_FREE = 0.20;

        boolean ok = ApplicationFramework.getInstance()
                .getSpaceCheckService().getStrategy().hasEnoughSpace(slide, element, MIN_FREE);

        if (!ok) {
            ApplicationFramework.getInstance().getMessageGenerator().
                    error("Nema dovoljno slobodnog prostora (min 20%).");
            return;
        }

        slide.addElement(element);
    }

    @Override
    public void undo() {
        slide.removeElement(element);
    }
}
