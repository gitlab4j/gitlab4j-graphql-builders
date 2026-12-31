package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for EmailParticipantType.
 */
public class EmailParticipantTypeConnectionCgBuilder extends CgTypeBuilder<EmailParticipantTypeConnectionCgBuilder> {

    public EmailParticipantTypeConnectionCgBuilder() {
        super("EmailParticipantTypeConnection");
    }

    /**
     * A list of edges.
     */
    public EmailParticipantTypeConnectionCgBuilder edges(Consumer<EmailParticipantTypeEdgeCgBuilder> selection) {
        return $_field("edges", new EmailParticipantTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EmailParticipantTypeConnectionCgBuilder edges(EmailParticipantTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EmailParticipantTypeConnectionCgBuilder edges(Consumer<EmailParticipantTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EmailParticipantTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EmailParticipantTypeConnectionCgBuilder edges(EmailParticipantTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EmailParticipantTypeConnectionCgBuilder nodes(Consumer<EmailParticipantTypeCgBuilder> selection) {
        return $_field("nodes", new EmailParticipantTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EmailParticipantTypeConnectionCgBuilder nodes(EmailParticipantTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EmailParticipantTypeConnectionCgBuilder nodes(Consumer<EmailParticipantTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EmailParticipantTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EmailParticipantTypeConnectionCgBuilder nodes(EmailParticipantTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EmailParticipantTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EmailParticipantTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EmailParticipantTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EmailParticipantTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
