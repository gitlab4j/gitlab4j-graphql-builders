package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class MavenUpstreamEdgeCgBuilder extends CgTypeBuilder<MavenUpstreamEdgeCgBuilder> {

    public MavenUpstreamEdgeCgBuilder() {
        super("MavenUpstreamEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenUpstreamEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenUpstreamEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public MavenUpstreamEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamEdgeCgBuilder node(Consumer<MavenUpstreamCgBuilder> selection) {
        return $_field("node", new MavenUpstreamCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamEdgeCgBuilder node(MavenUpstreamCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamEdgeCgBuilder node(Consumer<MavenUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new MavenUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public MavenUpstreamEdgeCgBuilder node(MavenUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
