package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Rule kind available when creating a policy in the policy store.
 */
public class PolicyStoreRuleCgBuilder extends CgTypeBuilder<PolicyStoreRuleCgBuilder> {

    public PolicyStoreRuleCgBuilder() {
        super("PolicyStoreRule");
    }

    /**
     * Identifier of the rule kind. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRuleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier of the rule kind. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRuleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the rule kind. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRuleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the rule kind. Introduced in GitLab 19.4: Status: Experiment.
     */
    public PolicyStoreRuleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
