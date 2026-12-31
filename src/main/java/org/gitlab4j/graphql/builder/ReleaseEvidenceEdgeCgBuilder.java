package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ReleaseEvidenceEdgeCgBuilder extends CgTypeBuilder<ReleaseEvidenceEdgeCgBuilder> {

    public ReleaseEvidenceEdgeCgBuilder() {
        super("ReleaseEvidenceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ReleaseEvidenceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseEvidenceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ReleaseEvidenceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseEvidenceEdgeCgBuilder node(Consumer<ReleaseEvidenceCgBuilder> selection) {
        return $_field("node", new ReleaseEvidenceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseEvidenceEdgeCgBuilder node(ReleaseEvidenceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseEvidenceEdgeCgBuilder node(Consumer<ReleaseEvidenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ReleaseEvidenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ReleaseEvidenceEdgeCgBuilder node(ReleaseEvidenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
