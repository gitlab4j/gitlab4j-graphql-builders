package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Action available when creating a policy in the policy store.
 */
public class PolicyStoreActionCgBuilder extends CgTypeBuilder<PolicyStoreActionCgBuilder> {

    public PolicyStoreActionCgBuilder() {
        super("PolicyStoreAction");
    }

    /**
     * Identifier of the action. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreActionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier of the action. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreActionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the action. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreActionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the action. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreActionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
