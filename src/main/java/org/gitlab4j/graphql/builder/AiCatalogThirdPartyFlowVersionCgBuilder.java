package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog third party flow version
 */
public class AiCatalogThirdPartyFlowVersionCgBuilder extends CgTypeBuilder<AiCatalogThirdPartyFlowVersionCgBuilder> {

    public AiCatalogThirdPartyFlowVersionCgBuilder() {
        super("AiCatalogThirdPartyFlowVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("definition");
        $_field("deprecated");
        $_field("humanVersionName");
        $_field("id");
        $_field("released");
        $_field("releasedAt");
        $_field("updatedAt");
        $_field("versionName");
        return this;
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * YAML definition of the third party flow.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder definition() {
        return $_field("definition");
    }

    /**
     * YAML definition of the third party flow.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder definition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("definition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder deprecated() {
        return $_field("deprecated");
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder deprecated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder humanVersionName() {
        return $_field("humanVersionName");
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder humanVersionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanVersionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder item(AiCatalogItemCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder item(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder released() {
        return $_field("released");
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder released(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("released", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder versionName() {
        return $_field("versionName");
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogThirdPartyFlowVersionCgBuilder versionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionName", new CgFieldBuilder.WithoutArgs(), options);
    }
}
