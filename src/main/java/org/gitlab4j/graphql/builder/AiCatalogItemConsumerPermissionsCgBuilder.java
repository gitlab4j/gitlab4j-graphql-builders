package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on an AI catalog item consumer.
 */
public class AiCatalogItemConsumerPermissionsCgBuilder extends CgTypeBuilder<AiCatalogItemConsumerPermissionsCgBuilder> {

    public AiCatalogItemConsumerPermissionsCgBuilder() {
        super("AiCatalogItemConsumerPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemConsumerPermissionsCgBuilder $_addAllFields() {
        $_field("adminAiCatalogItemConsumer");
        $_field("executeAiCatalogItem");
        $_field("readAiCatalogItemConsumer");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder adminAiCatalogItemConsumer() {
        return $_field("adminAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item_consumer` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder adminAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `execute_ai_catalog_item` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder executeAiCatalogItem() {
        return $_field("executeAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `execute_ai_catalog_item` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder executeAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("executeAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item_consumer` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder readAiCatalogItemConsumer() {
        return $_field("readAiCatalogItemConsumer");
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item_consumer` on this resource
     */
    public AiCatalogItemConsumerPermissionsCgBuilder readAiCatalogItemConsumer(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readAiCatalogItemConsumer", new CgFieldBuilder.WithoutArgs(), options);
    }
}
