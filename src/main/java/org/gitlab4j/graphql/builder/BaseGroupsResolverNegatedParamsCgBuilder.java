package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class BaseGroupsResolverNegatedParamsCgBuilder extends CgInputBuilder<BaseGroupsResolverNegatedParamsCgBuilder> {

    public BaseGroupsResolverNegatedParamsCgBuilder() {
        super("BaseGroupsResolverNegatedParams");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public BaseGroupsResolverNegatedParamsCgBuilder $_addAllFields() {
        $_field("ids");
        return this;
    }

    /**
     * Filters groups to exclude the group IDs provided in the given array. Up to 10 values.
     */
    public BaseGroupsResolverNegatedParamsCgBuilder ids() {
        return $_field("ids");
    }

    /**
     * Filters groups to exclude the group IDs provided in the given array. Up to 10 values.
     */
    public BaseGroupsResolverNegatedParamsCgBuilder ids(Consumer<CgInputFieldBuilder> options) {
        return $_field("ids", options);
    }
}
