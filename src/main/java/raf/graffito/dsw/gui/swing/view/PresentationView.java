package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.Message;
import raf.graffito.dsw.core.Presentation;
import raf.graffito.dsw.core.Subscriber;

import javax.swing.*;
import java.awt.*;

public class PresentationView extends JPanel implements Subscriber {
    private Presentation presentation;
    private ProjectView parentView;

    public PresentationView(Presentation presentation, ProjectView parentView) {
        this.presentation = presentation;
        this.parentView = parentView;
        this.presentation.subscribe(this);
        setLayout(new BorderLayout());
        JLabel label = new JLabel("Prezentacija: " + presentation.getName(), SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);
    }

    @Override
    public void onMessage(Message message) {
        if (message.getContent().equals("presentation_renamed")) {
            int index = parentView.getTabbedPane().indexOfComponent(this);
            if (index >= 0) {
                parentView.getTabbedPane().setTitleAt(index, presentation.getName());
            }
        }
    }
}
