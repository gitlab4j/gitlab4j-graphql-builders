package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MlExperimentEdgeCgBuilder extends CgTypeBuilder<MlExperimentEdgeCgBuilder> {

    public MlExperimentEdgeCgBuilder() {
        super("MlExperimentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlExperimentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MlExperimentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MlExperimentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlExperimentEdgeCgBuilder node(Consumer<MlExperimentCgBuilder> selection) {
        return $_field("node", new MlExperimentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlExperimentEdgeCgBuilder node(MlExperimentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlExperimentEdgeCgBuilder node(Consumer<MlExperimentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MlExperimentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlExperimentEdgeCgBuilder node(MlExperimentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
