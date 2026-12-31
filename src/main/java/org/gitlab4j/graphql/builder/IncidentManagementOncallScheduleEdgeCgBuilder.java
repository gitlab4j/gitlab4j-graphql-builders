package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IncidentManagementOncallScheduleEdgeCgBuilder extends CgTypeBuilder<IncidentManagementOncallScheduleEdgeCgBuilder> {

    public IncidentManagementOncallScheduleEdgeCgBuilder() {
        super("IncidentManagementOncallScheduleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder node(Consumer<IncidentManagementOncallScheduleCgBuilder> selection) {
        return $_field("node", new IncidentManagementOncallScheduleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder node(IncidentManagementOncallScheduleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder node(Consumer<IncidentManagementOncallScheduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IncidentManagementOncallScheduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallScheduleEdgeCgBuilder node(IncidentManagementOncallScheduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
