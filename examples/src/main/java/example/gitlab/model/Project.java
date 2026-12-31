package example.gitlab.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Project")
public class Project {

    /**
     * ID of the project.
     */
    private String id;

    /**
     * Name of the project without the namespace.
     */
    private String name;

    /**
     * Labels available on this project.
     */
    private LabelConnection labels;

    public String getId() {
        return this.id;
    }

    public Project setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Project setName(String name) {
        this.name = name;
        return this;
    }

    public LabelConnection getLabels() {
        return this.labels;
    }

    public Project setLabels(LabelConnection labels) {
        this.labels = labels;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.labels);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Project other = (Project) obj;
        return Objects.equals(this.id, other.id)
                && Objects.equals(this.name, other.name)
                && Objects.equals(this.labels, other.labels);
    }

    @Override
    public String toString() {
        return "Project [id=" + this.id + ", name=" + this.name + ", labels=" + this.labels + "]";
    }
}
