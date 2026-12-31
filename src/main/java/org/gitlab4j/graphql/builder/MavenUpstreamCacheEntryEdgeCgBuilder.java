package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MavenUpstreamCacheEntryEdgeCgBuilder extends CgTypeBuilder<MavenUpstreamCacheEntryEdgeCgBuilder> {

    public MavenUpstreamCacheEntryEdgeCgBuilder() {
        super("MavenUpstreamCacheEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder node(Consumer<MavenUpstreamCacheEntryCgBuilder> selection) {
        return $_field("node", new MavenUpstreamCacheEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder node(MavenUpstreamCacheEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder node(Consumer<MavenUpstreamCacheEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MavenUpstreamCacheEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamCacheEntryEdgeCgBuilder node(MavenUpstreamCacheEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
