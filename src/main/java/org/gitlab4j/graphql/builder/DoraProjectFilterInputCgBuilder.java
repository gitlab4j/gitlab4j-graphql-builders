package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Filter parameters for projects to be aggregated for DORA metrics.
 */
public class DoraProjectFilterInputCgBuilder extends CgInputBuilder<DoraProjectFilterInputCgBuilder> {

    public DoraProjectFilterInputCgBuilder() {
        super("DoraProjectFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public DoraProjectFilterInputCgBuilder $_addAllFields() {
        $_field("topic");
        return this;
    }

    /**
     * Filter projects by topic.
     */
    public DoraProjectFilterInputCgBuilder topic() {
        return $_field("topic");
    }

    /**
     * Filter projects by topic.
     */
    public DoraProjectFilterInputCgBuilder topic(Consumer<CgInputFieldBuilder> options) {
        return $_field("topic", options);
    }
}
