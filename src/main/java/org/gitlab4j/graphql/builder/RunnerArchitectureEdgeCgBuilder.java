package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class RunnerArchitectureEdgeCgBuilder extends CgTypeBuilder<RunnerArchitectureEdgeCgBuilder> {

    public RunnerArchitectureEdgeCgBuilder() {
        super("RunnerArchitectureEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerArchitectureEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public RunnerArchitectureEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public RunnerArchitectureEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerArchitectureEdgeCgBuilder node(Consumer<RunnerArchitectureCgBuilder> selection) {
        return $_field("node", new RunnerArchitectureCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerArchitectureEdgeCgBuilder node(RunnerArchitectureCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerArchitectureEdgeCgBuilder node(Consumer<RunnerArchitectureCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new RunnerArchitectureCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public RunnerArchitectureEdgeCgBuilder node(RunnerArchitectureCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
