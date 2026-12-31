package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a list of security scanners
 */
public class SecurityScannersCgBuilder extends CgTypeBuilder<SecurityScannersCgBuilder> {

    public SecurityScannersCgBuilder() {
        super("SecurityScanners");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityScannersCgBuilder $_addAllFields() {
        $_field("available");
        $_field("enabled");
        $_field("pipelineRun");
        return this;
    }

    /**
     * List of analyzers which are available for the project.
     */
    public SecurityScannersCgBuilder available() {
        return $_field("available");
    }

    /**
     * List of analyzers which are available for the project.
     */
    public SecurityScannersCgBuilder available(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("available", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of analyzers which are enabled for the project.
     */
    public SecurityScannersCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * List of analyzers which are enabled for the project.
     */
    public SecurityScannersCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of analyzers which ran successfully in the latest pipeline.
     */
    public SecurityScannersCgBuilder pipelineRun() {
        return $_field("pipelineRun");
    }

    /**
     * List of analyzers which ran successfully in the latest pipeline.
     */
    public SecurityScannersCgBuilder pipelineRun(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineRun", new CgFieldBuilder.WithoutArgs(), options);
    }
}
