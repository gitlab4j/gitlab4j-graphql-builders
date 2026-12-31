package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a pages deployment.
 */
public class PagesDeploymentCgBuilder extends CgTypeBuilder<PagesDeploymentCgBuilder> {

    public PagesDeploymentCgBuilder() {
        super("PagesDeployment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PagesDeploymentCgBuilder $_addAllFields() {
        $_field("active");
        $_field("ciBuildId");
        $_field("createdAt");
        $_field("deletedAt");
        $_field("expiresAt");
        $_field("fileCount");
        $_field("id");
        $_field("pathPrefix");
        $_field("rootDirectory");
        $_field("size");
        $_field("updatedAt");
        $_field("url");
        return this;
    }

    /**
     * Whether the deployment is currently active.
     */
    public PagesDeploymentCgBuilder active() {
        return $_field("active");
    }

    /**
     * Whether the deployment is currently active.
     */
    public PagesDeploymentCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the CI build that created the deployment.
     */
    public PagesDeploymentCgBuilder ciBuildId() {
        return $_field("ciBuildId");
    }

    /**
     * ID of the CI build that created the deployment.
     */
    public PagesDeploymentCgBuilder ciBuildId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciBuildId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the deployment was created.
     */
    public PagesDeploymentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Time the deployment was created.
     */
    public PagesDeploymentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the deployment was deleted.
     */
    public PagesDeploymentCgBuilder deletedAt() {
        return $_field("deletedAt");
    }

    /**
     * Time the deployment was deleted.
     */
    public PagesDeploymentCgBuilder deletedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the deployment will expire.
     */
    public PagesDeploymentCgBuilder expiresAt() {
        return $_field("expiresAt");
    }

    /**
     * Time the deployment will expire.
     */
    public PagesDeploymentCgBuilder expiresAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("expiresAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of files that were published with the deployment.
     */
    public PagesDeploymentCgBuilder fileCount() {
        return $_field("fileCount");
    }

    /**
     * Number of files that were published with the deployment.
     */
    public PagesDeploymentCgBuilder fileCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the Pages Deployment.
     */
    public PagesDeploymentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the Pages Deployment.
     */
    public PagesDeploymentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL path Prefix that points to the deployment.
     */
    public PagesDeploymentCgBuilder pathPrefix() {
        return $_field("pathPrefix");
    }

    /**
     * URL path Prefix that points to the deployment.
     */
    public PagesDeploymentCgBuilder pathPrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pathPrefix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the deployment belongs to.
     */
    public PagesDeploymentCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the deployment belongs to.
     */
    public PagesDeploymentCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the deployment belongs to.
     */
    public PagesDeploymentCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the deployment belongs to.
     */
    public PagesDeploymentCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path within the build assets that functions as the root directory for Pages sites.
     */
    public PagesDeploymentCgBuilder rootDirectory() {
        return $_field("rootDirectory");
    }

    /**
     * Path within the build assets that functions as the root directory for Pages sites.
     */
    public PagesDeploymentCgBuilder rootDirectory(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootDirectory", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the storage used.
     */
    public PagesDeploymentCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the storage used.
     */
    public PagesDeploymentCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the deployment was last updated.
     */
    public PagesDeploymentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Time the deployment was last updated.
     */
    public PagesDeploymentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Publicly accessible URL of the deployment.
     */
    public PagesDeploymentCgBuilder url() {
        return $_field("url");
    }

    /**
     * Publicly accessible URL of the deployment.
     */
    public PagesDeploymentCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
