package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A role that can be assigned in a policy action
 */
public class PolicyStoreRoleCgBuilder extends CgTypeBuilder<PolicyStoreRoleCgBuilder> {

    public PolicyStoreRoleCgBuilder() {
        super("PolicyStoreRole");
    }

    /**
     * Unique identifier for the role. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRoleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Unique identifier for the role. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRoleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the role. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRoleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the role. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRoleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
