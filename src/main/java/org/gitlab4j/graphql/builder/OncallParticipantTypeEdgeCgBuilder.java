package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class OncallParticipantTypeEdgeCgBuilder extends CgTypeBuilder<OncallParticipantTypeEdgeCgBuilder> {

    public OncallParticipantTypeEdgeCgBuilder() {
        super("OncallParticipantTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OncallParticipantTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public OncallParticipantTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public OncallParticipantTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OncallParticipantTypeEdgeCgBuilder node(Consumer<OncallParticipantTypeCgBuilder> selection) {
        return $_field("node", new OncallParticipantTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OncallParticipantTypeEdgeCgBuilder node(OncallParticipantTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public OncallParticipantTypeEdgeCgBuilder node(Consumer<OncallParticipantTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new OncallParticipantTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public OncallParticipantTypeEdgeCgBuilder node(OncallParticipantTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
