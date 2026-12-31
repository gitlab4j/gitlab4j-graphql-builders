package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiFlowTriggerTypeEdgeCgBuilder extends CgTypeBuilder<AiFlowTriggerTypeEdgeCgBuilder> {

    public AiFlowTriggerTypeEdgeCgBuilder() {
        super("AiFlowTriggerTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowTriggerTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFlowTriggerTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiFlowTriggerTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowTriggerTypeEdgeCgBuilder node(Consumer<AiFlowTriggerTypeCgBuilder> selection) {
        return $_field("node", new AiFlowTriggerTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowTriggerTypeEdgeCgBuilder node(AiFlowTriggerTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowTriggerTypeEdgeCgBuilder node(Consumer<AiFlowTriggerTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiFlowTriggerTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiFlowTriggerTypeEdgeCgBuilder node(AiFlowTriggerTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
