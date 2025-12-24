package raf.graffito.dsw.core;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Serializer {

    private static Serializer instance;
    private final ObjectMapper mapper;

    private Serializer() {
        mapper = new ObjectMapper();

        // Omogući Jackson-u da popuni i polja bez settera (kod vas ima dosta @Getter-only)
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
    }

    public static Serializer getInstance() {
        if (instance == null) instance = new Serializer();
        return instance;
    }

    public void saveProject(Project project, File file) throws IOException {
        mapper.writeValue(file, project);
    }

    public Project loadProject(File file) throws IOException {
        Project loaded = mapper.readValue(file, Project.class);

        // posle učitavanja obavezno rebuild parent linkova + activeSlide
        rebuildTreeLinks(loaded);

        return loaded;
    }

    private void rebuildTreeLinks(Project project) {
        if (project == null) return;

        // Project je GraffNodeComposite pa ima decu
        List<GraffNode> children = project.getChildren();
        if (children == null) return;

        for (GraffNode n : children) {
            if (n == null) continue;
            n.setParent(project);

            if (n instanceof Presentation p) {
                rebuildPresentation(p);
            } else if (n instanceof GraffNodeComposite comp) {
                rebuildComposite(comp);
            }
        }
    }

    private void rebuildComposite(GraffNodeComposite parent) {
        if (parent.getChildren() == null) return;

        for (GraffNode child : parent.getChildren()) {
            if (child == null) continue;
            child.setParent(parent);

            if (child instanceof Presentation p) {
                rebuildPresentation(p);
            } else if (child instanceof GraffNodeComposite comp) {
                rebuildComposite(comp);
            }
        }
    }

    private void rebuildPresentation(Presentation p) {
        if (p.getChildren() == null) return;

        // set parent za slajdove
        for (GraffNode child : p.getChildren()) {
            if (child == null) continue;
            child.setParent(p);
        }

        // activeSlide: namerno ga ne čuvamo u JSON, nego ga obnovimo
        if (!p.getChildren().isEmpty() && p.getChildren().getFirst() instanceof Slide s) {
            p.setActiveSlide(s);
        } else {
            p.setActiveSlide(null);
        }
    }
}
