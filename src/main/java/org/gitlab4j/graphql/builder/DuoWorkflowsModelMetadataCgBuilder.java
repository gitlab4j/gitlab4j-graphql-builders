package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Catalog metadata for a model used by GitLab Duo Agent Platform flows
 */
public class DuoWorkflowsModelMetadataCgBuilder extends CgTypeBuilder<DuoWorkflowsModelMetadataCgBuilder> {

    public DuoWorkflowsModelMetadataCgBuilder() {
        super("DuoWorkflowsModelMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowsModelMetadataCgBuilder $_addAllFields() {
        $_field("hosting");
        $_field("isDefault");
        $_field("name");
        $_field("provider");
        return this;
    }

    /**
     * Where the model is hosted. `null` for flows with no model attribution.
     */
    public DuoWorkflowsModelMetadataCgBuilder hosting() {
        return $_field("hosting");
    }

    /**
     * Where the model is hosted. `null` for flows with no model attribution.
     */
    public DuoWorkflowsModelMetadataCgBuilder hosting(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hosting", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the model is a configured default for GitLab Duo Agent Platform features.
     */
    public DuoWorkflowsModelMetadataCgBuilder isDefault() {
        return $_field("isDefault");
    }

    /**
     * Whether the model is a configured default for GitLab Duo Agent Platform features.
     */
    public DuoWorkflowsModelMetadataCgBuilder isDefault(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isDefault", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name from the model catalog, or the raw value when not in the catalog. `null` for flows with no model attribution.
     */
    public DuoWorkflowsModelMetadataCgBuilder name() {
        return $_field("name");
    }

    /**
     * Display name from the model catalog, or the raw value when not in the catalog. `null` for flows with no model attribution.
     */
    public DuoWorkflowsModelMetadataCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Model provider when the catalog identifies it unambiguously.
     */
    public DuoWorkflowsModelMetadataCgBuilder provider() {
        return $_field("provider");
    }

    /**
     * Model provider when the catalog identifies it unambiguously.
     */
    public DuoWorkflowsModelMetadataCgBuilder provider(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("provider", new CgFieldBuilder.WithoutArgs(), options);
    }
}
