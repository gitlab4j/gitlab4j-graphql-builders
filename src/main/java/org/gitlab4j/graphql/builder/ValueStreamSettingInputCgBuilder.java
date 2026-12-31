package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for value stream setting.
 */
public class ValueStreamSettingInputCgBuilder extends CgInputBuilder<ValueStreamSettingInputCgBuilder> {

    public ValueStreamSettingInputCgBuilder() {
        super("ValueStreamSettingInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ValueStreamSettingInputCgBuilder $_addAllFields() {
        $_field("projectIdsFilter");
        return this;
    }

    /**
     * Projects' global IDs used to filter value stream data.
     */
    public ValueStreamSettingInputCgBuilder projectIdsFilter() {
        return $_field("projectIdsFilter");
    }

    /**
     * Projects' global IDs used to filter value stream data.
     */
    public ValueStreamSettingInputCgBuilder projectIdsFilter(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectIdsFilter", options);
    }
}
