package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OncallParticipantType.
 */
public class OncallParticipantTypeConnectionCgBuilder extends CgTypeBuilder<OncallParticipantTypeConnectionCgBuilder> {

    public OncallParticipantTypeConnectionCgBuilder() {
        super("OncallParticipantTypeConnection");
    }

    /**
     * A list of edges.
     */
    public OncallParticipantTypeConnectionCgBuilder edges(Consumer<OncallParticipantTypeEdgeCgBuilder> selection) {
        return $_field("edges", new OncallParticipantTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OncallParticipantTypeConnectionCgBuilder edges(OncallParticipantTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OncallParticipantTypeConnectionCgBuilder edges(Consumer<OncallParticipantTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OncallParticipantTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OncallParticipantTypeConnectionCgBuilder edges(OncallParticipantTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OncallParticipantTypeConnectionCgBuilder nodes(Consumer<OncallParticipantTypeCgBuilder> selection) {
        return $_field("nodes", new OncallParticipantTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OncallParticipantTypeConnectionCgBuilder nodes(OncallParticipantTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OncallParticipantTypeConnectionCgBuilder nodes(Consumer<OncallParticipantTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OncallParticipantTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OncallParticipantTypeConnectionCgBuilder nodes(OncallParticipantTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OncallParticipantTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OncallParticipantTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OncallParticipantTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OncallParticipantTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
