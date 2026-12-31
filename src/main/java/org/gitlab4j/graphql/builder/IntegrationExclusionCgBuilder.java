package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An integration to override the level settings of instance specific integrations.
 */
public class IntegrationExclusionCgBuilder extends CgTypeBuilder<IntegrationExclusionCgBuilder> {

    public IntegrationExclusionCgBuilder() {
        super("IntegrationExclusion");
    }

    /**
     * Group that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that has been excluded from the instance specific integration.
     */
    public IntegrationExclusionCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
