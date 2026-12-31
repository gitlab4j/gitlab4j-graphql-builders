package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of a project's usage of a component from a catalog resource.
 */
public class CiCatalogResourceComponentUsageDetailCgBuilder extends CgTypeBuilder<CiCatalogResourceComponentUsageDetailCgBuilder> {

    public CiCatalogResourceComponentUsageDetailCgBuilder() {
        super("CiCatalogResourceComponentUsageDetail");
    }

    /**
     * Component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder component(Consumer<CiCatalogResourceComponentCgBuilder> selection) {
        return $_field("component", new CiCatalogResourceComponentCgBuilder(), selection);
    }

    /**
     * Component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder component(CiCatalogResourceComponentCgBuilder selection) {
        return $_field("component", selection);
    }

    /**
     * Component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder component(Consumer<CiCatalogResourceComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("component", new CiCatalogResourceComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder component(CiCatalogResourceComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("component", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the component was last used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder lastUsedDate() {
        return $_field("lastUsedDate");
    }

    /**
     * Date when the component was last used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder lastUsedDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUsedDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the project is using a component version older than the catalog resource latest version. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder outdated() {
        return $_field("outdated");
    }

    /**
     * Whether the project is using a component version older than the catalog resource latest version. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder outdated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outdated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder version(Consumer<CiCatalogResourceVersionCgBuilder> selection) {
        return $_field("version", new CiCatalogResourceVersionCgBuilder(), selection);
    }

    /**
     * Version of the component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder version(CiCatalogResourceVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Version of the component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder version(Consumer<CiCatalogResourceVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CiCatalogResourceVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the component being used. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceComponentUsageDetailCgBuilder version(CiCatalogResourceVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
