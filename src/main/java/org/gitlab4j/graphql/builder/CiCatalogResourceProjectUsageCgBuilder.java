package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A project that uses components from a catalog resource
 */
public class CiCatalogResourceProjectUsageCgBuilder extends CgTypeBuilder<CiCatalogResourceProjectUsageCgBuilder> {

    public CiCatalogResourceProjectUsageCgBuilder() {
        super("CiCatalogResourceProjectUsage");
    }

    /**
     * List of components from the catalog resource used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder componentsUsed(Consumer<CiCatalogResourceComponentUsageDetailCgBuilder> selection) {
        return $_field("componentsUsed", new CiCatalogResourceComponentUsageDetailCgBuilder(), selection);
    }

    /**
     * List of components from the catalog resource used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder componentsUsed(CiCatalogResourceComponentUsageDetailCgBuilder selection) {
        return $_field("componentsUsed", selection);
    }

    /**
     * List of components from the catalog resource used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder componentsUsed(Consumer<CiCatalogResourceComponentUsageDetailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentsUsed", new CiCatalogResourceComponentUsageDetailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of components from the catalog resource used by the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder componentsUsed(CiCatalogResourceComponentUsageDetailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("componentsUsed", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project using the components. Returns null if user cannot access the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project using the components. Returns null if user cannot access the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project using the components. Returns null if user cannot access the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project using the components. Returns null if user cannot access the project. Introduced in GitLab 18.11: Status: Experiment.
     */
    public CiCatalogResourceProjectUsageCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
