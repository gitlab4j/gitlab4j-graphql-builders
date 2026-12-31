package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MlCandidateMetadataEdgeCgBuilder extends CgTypeBuilder<MlCandidateMetadataEdgeCgBuilder> {

    public MlCandidateMetadataEdgeCgBuilder() {
        super("MlCandidateMetadataEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlCandidateMetadataEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MlCandidateMetadataEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MlCandidateMetadataEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetadataEdgeCgBuilder node(Consumer<MlCandidateMetadataCgBuilder> selection) {
        return $_field("node", new MlCandidateMetadataCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetadataEdgeCgBuilder node(MlCandidateMetadataCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetadataEdgeCgBuilder node(Consumer<MlCandidateMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MlCandidateMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MlCandidateMetadataEdgeCgBuilder node(MlCandidateMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
