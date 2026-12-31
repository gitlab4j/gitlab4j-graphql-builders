package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IncidentManagementOncallRotationEdgeCgBuilder extends CgTypeBuilder<IncidentManagementOncallRotationEdgeCgBuilder> {

    public IncidentManagementOncallRotationEdgeCgBuilder() {
        super("IncidentManagementOncallRotationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder node(Consumer<IncidentManagementOncallRotationCgBuilder> selection) {
        return $_field("node", new IncidentManagementOncallRotationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder node(IncidentManagementOncallRotationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder node(Consumer<IncidentManagementOncallRotationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IncidentManagementOncallRotationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IncidentManagementOncallRotationEdgeCgBuilder node(IncidentManagementOncallRotationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
