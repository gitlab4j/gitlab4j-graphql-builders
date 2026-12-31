package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on an AI catalog item.
 */
public class AiCatalogItemPermissionsCgBuilder extends CgTypeBuilder<AiCatalogItemPermissionsCgBuilder> {

    public AiCatalogItemPermissionsCgBuilder() {
        super("AiCatalogItemPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemPermissionsCgBuilder $_addAllFields() {
        $_field("adminAiCatalogItem");
        $_field("forceHardDeleteAiCatalogItem");
        $_field("readAiCatalogItem");
        $_field("reportAiCatalogItem");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder adminAiCatalogItem() {
        return $_field("adminAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `admin_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder adminAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `force_hard_delete_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder forceHardDeleteAiCatalogItem() {
        return $_field("forceHardDeleteAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `force_hard_delete_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder forceHardDeleteAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceHardDeleteAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder readAiCatalogItem() {
        return $_field("readAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `read_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder readAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `report_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder reportAiCatalogItem() {
        return $_field("reportAiCatalogItem");
    }

    /**
     * If `true`, the user can perform `report_ai_catalog_item` on this resource
     */
    public AiCatalogItemPermissionsCgBuilder reportAiCatalogItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reportAiCatalogItem", new CgFieldBuilder.WithoutArgs(), options);
    }
}
