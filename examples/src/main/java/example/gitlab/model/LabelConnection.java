package example.gitlab.model;

import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.graphql.Type;

/**
 * The connection type for Label.
 */
@Type("LabelConnection")
public class LabelConnection {

    /**
     * A list of nodes.
     */
    private List<Label> nodes;

    public List<Label> getNodes() {
        return this.nodes;
    }

    public LabelConnection setNodes(List<Label> nodes) {
        this.nodes = nodes;
        return this;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.nodes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LabelConnection other = (LabelConnection) obj;
        return Objects.equals(this.nodes, other.nodes);
    }

    @Override
    public String toString() {
        return "LabelConnection [nodes=" + this.nodes + "]";
    }
}
