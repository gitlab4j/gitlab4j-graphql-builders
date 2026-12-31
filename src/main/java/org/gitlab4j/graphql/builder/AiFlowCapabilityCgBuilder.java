package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A capability the instance advertises for Duo Agent Platform flows.
 */
public class AiFlowCapabilityCgBuilder extends CgTypeBuilder<AiFlowCapabilityCgBuilder> {

    public AiFlowCapabilityCgBuilder() {
        super("AiFlowCapability");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowCapabilityCgBuilder $_addAllFields() {
        $_field("metadata");
        $_field("name");
        return this;
    }

    /**
     * Arbitrary JSON-encoded metadata associated with the capability.
     */
    public AiFlowCapabilityCgBuilder metadata() {
        return $_field("metadata");
    }

    /**
     * Arbitrary JSON-encoded metadata associated with the capability.
     */
    public AiFlowCapabilityCgBuilder metadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the capability.
     */
    public AiFlowCapabilityCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the capability.
     */
    public AiFlowCapabilityCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
