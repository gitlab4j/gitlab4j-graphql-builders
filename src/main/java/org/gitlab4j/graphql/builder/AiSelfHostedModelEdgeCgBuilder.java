package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiSelfHostedModelEdgeCgBuilder extends CgTypeBuilder<AiSelfHostedModelEdgeCgBuilder> {

    public AiSelfHostedModelEdgeCgBuilder() {
        super("AiSelfHostedModelEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiSelfHostedModelEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiSelfHostedModelEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiSelfHostedModelEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSelfHostedModelEdgeCgBuilder node(Consumer<AiSelfHostedModelCgBuilder> selection) {
        return $_field("node", new AiSelfHostedModelCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSelfHostedModelEdgeCgBuilder node(AiSelfHostedModelCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSelfHostedModelEdgeCgBuilder node(Consumer<AiSelfHostedModelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiSelfHostedModelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiSelfHostedModelEdgeCgBuilder node(AiSelfHostedModelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
