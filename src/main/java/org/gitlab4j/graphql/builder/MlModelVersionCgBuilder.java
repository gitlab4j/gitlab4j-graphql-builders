package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Version of a machine learning model
 */
public class MlModelVersionCgBuilder extends CgTypeBuilder<MlModelVersionCgBuilder> {

    public MlModelVersionCgBuilder() {
        super("MlModelVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MlModelVersionCgBuilder $_addAllFields() {
        $_field("artifactsCount");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("id");
        $_field("packageId");
        $_field("version");
        return this;
    }

    /**
     * Map of links to perform actions on the model version.
     */
    public MlModelVersionCgBuilder _links(Consumer<MLModelVersionLinksCgBuilder> selection) {
        return $_field("_links", new MLModelVersionLinksCgBuilder(), selection);
    }

    /**
     * Map of links to perform actions on the model version.
     */
    public MlModelVersionCgBuilder _links(MLModelVersionLinksCgBuilder selection) {
        return $_field("_links", selection);
    }

    /**
     * Map of links to perform actions on the model version.
     */
    public MlModelVersionCgBuilder _links(Consumer<MLModelVersionLinksCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", new MLModelVersionLinksCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Map of links to perform actions on the model version.
     */
    public MlModelVersionCgBuilder _links(MLModelVersionLinksCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("_links", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of files in the package.
     */
    public MlModelVersionCgBuilder artifactsCount() {
        return $_field("artifactsCount");
    }

    /**
     * Number of files in the package.
     */
    public MlModelVersionCgBuilder artifactsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the model version.
     */
    public MlModelVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the model version.
     */
    public MlModelVersionCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the model version.
     */
    public MlModelVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the model version.
     */
    public MlModelVersionCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metrics, params and metadata for the model version.
     */
    public MlModelVersionCgBuilder candidate(Consumer<MlCandidateCgBuilder> selection) {
        return $_field("candidate", new MlCandidateCgBuilder(), selection);
    }

    /**
     * Metrics, params and metadata for the model version.
     */
    public MlModelVersionCgBuilder candidate(MlCandidateCgBuilder selection) {
        return $_field("candidate", selection);
    }

    /**
     * Metrics, params and metadata for the model version.
     */
    public MlModelVersionCgBuilder candidate(Consumer<MlCandidateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("candidate", new MlCandidateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metrics, params and metadata for the model version.
     */
    public MlModelVersionCgBuilder candidate(MlCandidateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("candidate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of creation.
     */
    public MlModelVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Date of creation.
     */
    public MlModelVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the version.
     */
    public MlModelVersionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the version.
     */
    public MlModelVersionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MlModelVersionCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MlModelVersionCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the model version.
     */
    public MlModelVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the model version.
     */
    public MlModelVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package for model version artifacts.
     */
    public MlModelVersionCgBuilder packageId() {
        return $_field("packageId");
    }

    /**
     * Package for model version artifacts.
     */
    public MlModelVersionCgBuilder packageId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packageId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the version.
     */
    public MlModelVersionCgBuilder version() {
        return $_field("version");
    }

    /**
     * Name of the version.
     */
    public MlModelVersionCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
