package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog item version
 */
public class AiCatalogItemVersionCgBuilder extends CgTypeBuilder<AiCatalogItemVersionCgBuilder> {

    public AiCatalogItemVersionCgBuilder() {
        super("AiCatalogItemVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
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
    public AiCatalogItemVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogItemVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogItemVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogItemVersionCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogItemVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogItemVersionCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogItemVersionCgBuilder deprecated() {
        return $_field("deprecated");
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogItemVersionCgBuilder deprecated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogItemVersionCgBuilder humanVersionName() {
        return $_field("humanVersionName");
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogItemVersionCgBuilder humanVersionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanVersionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the item version.
     */
    public AiCatalogItemVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the item version.
     */
    public AiCatalogItemVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogItemVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogItemVersionCgBuilder item(AiCatalogItemCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogItemVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogItemVersionCgBuilder item(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogItemVersionCgBuilder released() {
        return $_field("released");
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogItemVersionCgBuilder released(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("released", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogItemVersionCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogItemVersionCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogItemVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogItemVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogItemVersionCgBuilder versionName() {
        return $_field("versionName");
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogItemVersionCgBuilder versionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogAgentVersion(Consumer<AiCatalogAgentVersionCgBuilder> selection) {
        return $_on(new AiCatalogAgentVersionCgBuilder(), selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogAgentVersion(AiCatalogAgentVersionCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogFlowVersion(Consumer<AiCatalogFlowVersionCgBuilder> selection) {
        return $_on(new AiCatalogFlowVersionCgBuilder(), selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogFlowVersion(AiCatalogFlowVersionCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogSkillVersion(Consumer<AiCatalogSkillVersionCgBuilder> selection) {
        return $_on(new AiCatalogSkillVersionCgBuilder(), selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogSkillVersion(AiCatalogSkillVersionCgBuilder selection) {
        return $_on(selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogThirdPartyFlowVersion(Consumer<AiCatalogThirdPartyFlowVersionCgBuilder> selection) {
        return $_on(new AiCatalogThirdPartyFlowVersionCgBuilder(), selection);
    }

    public AiCatalogItemVersionCgBuilder $_onAiCatalogThirdPartyFlowVersion(AiCatalogThirdPartyFlowVersionCgBuilder selection) {
        return $_on(selection);
    }
}
