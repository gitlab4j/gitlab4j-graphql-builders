package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Counts of requirements by their state
 */
public class RequirementStatesCountCgBuilder extends CgTypeBuilder<RequirementStatesCountCgBuilder> {

    public RequirementStatesCountCgBuilder() {
        super("RequirementStatesCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RequirementStatesCountCgBuilder $_addAllFields() {
        $_field("archived");
        $_field("opened");
        return this;
    }

    /**
     * Number of archived requirements.
     */
    public RequirementStatesCountCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Number of archived requirements.
     */
    public RequirementStatesCountCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of opened requirements.
     */
    public RequirementStatesCountCgBuilder opened() {
        return $_field("opened");
    }

    /**
     * Number of opened requirements.
     */
    public RequirementStatesCountCgBuilder opened(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("opened", new CgFieldBuilder.WithoutArgs(), options);
    }
}
