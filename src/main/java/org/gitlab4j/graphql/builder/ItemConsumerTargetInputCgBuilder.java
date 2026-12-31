package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ItemConsumerTargetInputCgBuilder extends CgInputBuilder<ItemConsumerTargetInputCgBuilder> {

    public ItemConsumerTargetInputCgBuilder() {
        super("ItemConsumerTargetInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ItemConsumerTargetInputCgBuilder $_addAllFields() {
        $_field("groupId");
        $_field("projectId");
        return this;
    }

    /**
     * Group in which to configure the item.
     */
    public ItemConsumerTargetInputCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * Group in which to configure the item.
     */
    public ItemConsumerTargetInputCgBuilder groupId(Consumer<CgInputFieldBuilder> options) {
        return $_field("groupId", options);
    }

    /**
     * Project in which to configure the item.
     */
    public ItemConsumerTargetInputCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * Project in which to configure the item.
     */
    public ItemConsumerTargetInputCgBuilder projectId(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectId", options);
    }
}
