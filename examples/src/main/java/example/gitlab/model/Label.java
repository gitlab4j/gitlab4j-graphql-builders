package example.gitlab.model;

import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

@Type("Label")
public class Label {

    /**
     * Content of the label.
     */
    private String title;

    public String getTitle() {
        return this.title;
    }

    public Label setTitle(String title) {
        this.title = title;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Label other = (Label) obj;
        return Objects.equals(this.title, other.title);
    }

    @Override
    public String toString() {
        return "Label [title=" + this.title + "]";
    }
}
