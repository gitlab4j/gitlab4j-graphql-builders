package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A GitLab-maintained bundled CI/CD catalog resource on the current cell.
 */
public class CiCatalogBundledResourceCgBuilder extends CgTypeBuilder<CiCatalogBundledResourceCgBuilder> {

    public CiCatalogBundledResourceCgBuilder() {
        super("CiCatalogBundledResource");
    }

    /**
     * Description of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the bundled catalog resource (for example, `components/sast`). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the bundled catalog resource (for example, `components/sast`). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Release date of the bundled catalog resource's latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder latestReleasedAt() {
        return $_field("latestReleasedAt");
    }

    /**
     * Release date of the bundled catalog resource's latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder latestReleasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestReleasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the latest version of the bundled catalog resource (for example, `v1.2.3`). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder latestVersionName() {
        return $_field("latestVersionName");
    }

    /**
     * Name of the latest version of the bundled catalog resource (for example, `v1.2.3`). Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder latestVersionName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestVersionName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * FQDN of the GitLab instance that maintains the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder serverFqdn() {
        return $_field("serverFqdn");
    }

    /**
     * FQDN of the GitLab instance that maintains the bundled catalog resource. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CiCatalogBundledResourceCgBuilder serverFqdn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serverFqdn", new CgFieldBuilder.WithoutArgs(), options);
    }
}
