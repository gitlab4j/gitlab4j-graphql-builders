package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiConfigStageEdgeCgBuilder extends CgTypeBuilder<CiConfigStageEdgeCgBuilder> {

    public CiConfigStageEdgeCgBuilder() {
        super("CiConfigStageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigStageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigStageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiConfigStageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigStageEdgeCgBuilder node(Consumer<CiConfigStageCgBuilder> selection) {
        return $_field("node", new CiConfigStageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigStageEdgeCgBuilder node(CiConfigStageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigStageEdgeCgBuilder node(Consumer<CiConfigStageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiConfigStageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiConfigStageEdgeCgBuilder node(CiConfigStageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
