package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents links to perform actions on the candidate
 */
public class MLCandidateLinksCgBuilder extends CgTypeBuilder<MLCandidateLinksCgBuilder> {

    public MLCandidateLinksCgBuilder() {
        super("MLCandidateLinks");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MLCandidateLinksCgBuilder $_addAllFields() {
        $_field("artifactPath");
        $_field("showPath");
        return this;
    }

    /**
     * Path to the artifact.
     */
    public MLCandidateLinksCgBuilder artifactPath() {
        return $_field("artifactPath");
    }

    /**
     * Path to the artifact.
     */
    public MLCandidateLinksCgBuilder artifactPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the details page of the candidate.
     */
    public MLCandidateLinksCgBuilder showPath() {
        return $_field("showPath");
    }

    /**
     * Path to the details page of the candidate.
     */
    public MLCandidateLinksCgBuilder showPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
