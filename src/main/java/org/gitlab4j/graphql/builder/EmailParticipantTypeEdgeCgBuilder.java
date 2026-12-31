package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class EmailParticipantTypeEdgeCgBuilder extends CgTypeBuilder<EmailParticipantTypeEdgeCgBuilder> {

    public EmailParticipantTypeEdgeCgBuilder() {
        super("EmailParticipantTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EmailParticipantTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public EmailParticipantTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public EmailParticipantTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EmailParticipantTypeEdgeCgBuilder node(Consumer<EmailParticipantTypeCgBuilder> selection) {
        return $_field("node", new EmailParticipantTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EmailParticipantTypeEdgeCgBuilder node(EmailParticipantTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public EmailParticipantTypeEdgeCgBuilder node(Consumer<EmailParticipantTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new EmailParticipantTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public EmailParticipantTypeEdgeCgBuilder node(EmailParticipantTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
