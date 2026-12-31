package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Violation a policy evaluation produced.
 */
public class GovernPolicyViolationCgBuilder extends CgTypeBuilder<GovernPolicyViolationCgBuilder> {

    public GovernPolicyViolationCgBuilder() {
        super("GovernPolicyViolation");
    }

    /**
     * Timestamp of when the violation was recorded. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the violation was recorded. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details of the violation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder details() {
        return $_field("details");
    }

    /**
     * Details of the violation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder details(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("details", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the violation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the violation. Introduced in GitLab 19.4: Status: Experiment.
     */
    public GovernPolicyViolationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
