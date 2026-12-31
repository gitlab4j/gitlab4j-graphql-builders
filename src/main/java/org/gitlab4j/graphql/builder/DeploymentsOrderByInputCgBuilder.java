package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Values for ordering deployments by a specific field
 */
public class DeploymentsOrderByInputCgBuilder extends CgInputBuilder<DeploymentsOrderByInputCgBuilder> {

    public DeploymentsOrderByInputCgBuilder() {
        super("DeploymentsOrderByInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DeploymentsOrderByInputCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        return this;
    }

    /**
     * Order by Created time.
     */
    public DeploymentsOrderByInputCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Order by Created time.
     */
    public DeploymentsOrderByInputCgBuilder createdAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdAt", options);
    }

    /**
     * Order by Finished time.
     */
    public DeploymentsOrderByInputCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Order by Finished time.
     */
    public DeploymentsOrderByInputCgBuilder finishedAt(Consumer<CgInputFieldBuilder> options) {
        return $_field("finishedAt", options);
    }
}
