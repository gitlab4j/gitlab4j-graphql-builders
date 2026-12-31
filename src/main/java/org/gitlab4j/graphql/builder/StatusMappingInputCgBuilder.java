package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input for mapping a removed status to a replacement status
 */
public class StatusMappingInputCgBuilder extends CgInputBuilder<StatusMappingInputCgBuilder> {

    public StatusMappingInputCgBuilder() {
        super("StatusMappingInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public StatusMappingInputCgBuilder $_addAllFields() {
        $_field("oldStatusId");
        $_field("newStatusId");
        return this;
    }

    /**
     * Global ID of the status being removed/replaced.
     */
    public StatusMappingInputCgBuilder oldStatusId() {
        return $_field("oldStatusId");
    }

    /**
     * Global ID of the status being removed/replaced.
     */
    public StatusMappingInputCgBuilder oldStatusId(Consumer<CgInputFieldBuilder> options) {
        return $_field("oldStatusId", options);
    }

    /**
     * Global ID of the replacement status.
     */
    public StatusMappingInputCgBuilder newStatusId() {
        return $_field("newStatusId");
    }

    /**
     * Global ID of the replacement status.
     */
    public StatusMappingInputCgBuilder newStatusId(Consumer<CgInputFieldBuilder> options) {
        return $_field("newStatusId", options);
    }
}
