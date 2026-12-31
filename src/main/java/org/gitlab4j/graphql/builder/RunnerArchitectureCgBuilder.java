package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RunnerArchitectureCgBuilder extends CgTypeBuilder<RunnerArchitectureCgBuilder> {

    public RunnerArchitectureCgBuilder() {
        super("RunnerArchitecture");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RunnerArchitectureCgBuilder $_addAllFields() {
        $_field("downloadLocation");
        $_field("name");
        return this;
    }

    /**
     * Download location for the runner for the platform architecture.
     */
    public RunnerArchitectureCgBuilder downloadLocation() {
        return $_field("downloadLocation");
    }

    /**
     * Download location for the runner for the platform architecture.
     */
    public RunnerArchitectureCgBuilder downloadLocation(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downloadLocation", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the runner platform architecture.
     */
    public RunnerArchitectureCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the runner platform architecture.
     */
    public RunnerArchitectureCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
