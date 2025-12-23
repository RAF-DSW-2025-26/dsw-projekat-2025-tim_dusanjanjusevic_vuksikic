package raf.graffito.dsw.core;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "nodeType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Project.class, name = "Project"),
        @JsonSubTypes.Type(value = Presentation.class, name = "Presentation"),
        @JsonSubTypes.Type(value = Slide.class, name = "Slide"),
        @JsonSubTypes.Type(value = Workspace.class, name = "Workspace")
})
public abstract class GraffNode {
    private String name;

    @JsonIgnore
    protected GraffNodeComposite parent;

    protected GraffNode() {

    }

    public GraffNode(String name) {
        this.name = name;
    }

    public abstract GraffNode findByName(String name);
}


