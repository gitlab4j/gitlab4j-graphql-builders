package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IncidentManagementOncallShiftEdgeCgBuilder extends CgTypeBuilder<IncidentManagementOncallShiftEdgeCgBuilder> {

    public IncidentManagementOncallShiftEdgeCgBuilder() {
        super("IncidentManagementOncallShiftEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder node(Consumer<IncidentManagementOncallShiftCgBuilder> selection) {
        return $_field("node", new IncidentManagementOncallShiftCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder node(IncidentManagementOncallShiftCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder node(Consumer<IncidentManagementOncallShiftCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IncidentManagementOncallShiftCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallShiftEdgeCgBuilder node(IncidentManagementOncallShiftCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
