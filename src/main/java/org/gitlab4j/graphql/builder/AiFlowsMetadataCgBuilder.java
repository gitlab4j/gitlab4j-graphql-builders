package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Metadata describing Duo Agent Platform flow capabilities available to the caller.
 */
public class AiFlowsMetadataCgBuilder extends CgTypeBuilder<AiFlowsMetadataCgBuilder> {

    public AiFlowsMetadataCgBuilder() {
        super("AiFlowsMetadata");
    }

    /**
     * List of capabilities the instance advertises for Duo Agent Platform flows.
     */
    public AiFlowsMetadataCgBuilder capabilities(Consumer<AiFlowCapabilityCgBuilder> selection) {
        return $_field("capabilities", new AiFlowCapabilityCgBuilder(), selection);
    }

    /**
     * List of capabilities the instance advertises for Duo Agent Platform flows.
     */
    public AiFlowsMetadataCgBuilder capabilities(AiFlowCapabilityCgBuilder selection) {
        return $_field("capabilities", selection);
    }

    /**
     * List of capabilities the instance advertises for Duo Agent Platform flows.
     */
    public AiFlowsMetadataCgBuilder capabilities(Consumer<AiFlowCapabilityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capabilities", new AiFlowCapabilityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of capabilities the instance advertises for Duo Agent Platform flows.
     */
    public AiFlowsMetadataCgBuilder capabilities(AiFlowCapabilityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capabilities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
