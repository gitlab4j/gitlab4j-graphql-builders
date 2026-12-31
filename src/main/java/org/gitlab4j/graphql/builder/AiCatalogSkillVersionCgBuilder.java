package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog skill version
 */
public class AiCatalogSkillVersionCgBuilder extends CgTypeBuilder<AiCatalogSkillVersionCgBuilder> {

    public AiCatalogSkillVersionCgBuilder() {
        super("AiCatalogSkillVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogSkillVersionCgBuilder $_addAllFields() {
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
     * Git author name of the commit that last changed SKILL.md for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder authorName() {
        return $_field("authorName");
    }

    /**
     * Git author name of the commit that last changed SKILL.md for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder authorName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git object ID of the SKILL.md blob for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder blobSha() {
        return $_field("blobSha");
    }

    /**
     * Git object ID of the SKILL.md blob for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder blobSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blobSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit that last changed SKILL.md for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * Commit that last changed SKILL.md for the item version. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogSkillVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the item version was created.
     */
    public AiCatalogSkillVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogSkillVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogSkillVersionCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogSkillVersionCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the item version.
     */
    public AiCatalogSkillVersionCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogSkillVersionCgBuilder deprecated() {
        return $_field("deprecated");
    }

    /**
     * Indicates the item version has been deprecated by the author.
     */
    public AiCatalogSkillVersionCgBuilder deprecated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deprecated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git reference the skill version was published from. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder gitRef() {
        return $_field("gitRef");
    }

    /**
     * Git reference the skill version was published from. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder gitRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogSkillVersionCgBuilder humanVersionName() {
        return $_field("humanVersionName");
    }

    /**
     * Human-friendly name of the item version. In the form v1.0.0-draft.
     */
    public AiCatalogSkillVersionCgBuilder humanVersionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanVersionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the item version.
     */
    public AiCatalogSkillVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the item version.
     */
    public AiCatalogSkillVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogSkillVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogSkillVersionCgBuilder item(AiCatalogItemCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogSkillVersionCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item the version belongs to.
     */
    public AiCatalogSkillVersionCgBuilder item(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the SKILL.md file in the project repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the SKILL.md file in the project repository. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogSkillVersionCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogSkillVersionCgBuilder released() {
        return $_field("released");
    }

    /**
     * Indicates the item version is released.
     */
    public AiCatalogSkillVersionCgBuilder released(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("released", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogSkillVersionCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the item version was released.
     */
    public AiCatalogSkillVersionCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogSkillVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the item version was updated.
     */
    public AiCatalogSkillVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogSkillVersionCgBuilder versionName() {
        return $_field("versionName");
    }

    /**
     * Version name of the item version.
     */
    public AiCatalogSkillVersionCgBuilder versionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionName", new CgFieldBuilder.WithoutArgs(), options);
    }
}
