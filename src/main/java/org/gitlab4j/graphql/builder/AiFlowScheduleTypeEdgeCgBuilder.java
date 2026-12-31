package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiFlowScheduleTypeEdgeCgBuilder extends CgTypeBuilder<AiFlowScheduleTypeEdgeCgBuilder> {

    public AiFlowScheduleTypeEdgeCgBuilder() {
        super("AiFlowScheduleTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowScheduleTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFlowScheduleTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFlowScheduleTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowScheduleTypeEdgeCgBuilder node(Consumer<AiFlowScheduleTypeCgBuilder> selection) {
        return $_field("node", new AiFlowScheduleTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowScheduleTypeEdgeCgBuilder node(AiFlowScheduleTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowScheduleTypeEdgeCgBuilder node(Consumer<AiFlowScheduleTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiFlowScheduleTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowScheduleTypeEdgeCgBuilder node(AiFlowScheduleTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
