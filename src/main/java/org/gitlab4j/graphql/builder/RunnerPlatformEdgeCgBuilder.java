package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class RunnerPlatformEdgeCgBuilder extends CgTypeBuilder<RunnerPlatformEdgeCgBuilder> {

    public RunnerPlatformEdgeCgBuilder() {
        super("RunnerPlatformEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerPlatformEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public RunnerPlatformEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public RunnerPlatformEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerPlatformEdgeCgBuilder node(Consumer<RunnerPlatformCgBuilder> selection) {
        return $_field("node", new RunnerPlatformCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerPlatformEdgeCgBuilder node(RunnerPlatformCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerPlatformEdgeCgBuilder node(Consumer<RunnerPlatformCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new RunnerPlatformCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerPlatformEdgeCgBuilder node(RunnerPlatformCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
