package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog item configuration
 */
public class AiCatalogItemConsumerCgBuilder extends CgTypeBuilder<AiCatalogItemConsumerCgBuilder> {

    public AiCatalogItemConsumerCgBuilder() {
        super("AiCatalogItemConsumer");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogItemConsumerCgBuilder $_addAllFields() {
        $_field("consumerKind");
        $_field("enabled");
        $_field("id");
        $_field("pinnedVersionPrefix");
        $_field("webPath");
        return this;
    }

    /**
     * Type of configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder consumerKind() {
        return $_field("consumerKind");
    }

    /**
     * Type of configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder consumerKind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("consumerKind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the configuration item is enabled.
     */
    public AiCatalogItemConsumerCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates if the configuration item is enabled.
     */
    public AiCatalogItemConsumerCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger associated with the configured catalog item. Deprecated in GitLab 19.4: Use `flowTriggers`.
     *
     * @deprecated Use `flowTriggers`. Deprecated in GitLab 19.4.
     */
    @Deprecated
    public AiCatalogItemConsumerCgBuilder flowTrigger(Consumer<AiFlowTriggerTypeCgBuilder> selection) {
        return $_field("flowTrigger", new AiFlowTriggerTypeCgBuilder(), selection);
    }

    /**
     * Trigger associated with the configured catalog item. Deprecated in GitLab 19.4: Use `flowTriggers`.
     *
     * @deprecated Use `flowTriggers`. Deprecated in GitLab 19.4.
     */
    @Deprecated
    public AiCatalogItemConsumerCgBuilder flowTrigger(AiFlowTriggerTypeCgBuilder selection) {
        return $_field("flowTrigger", selection);
    }

    /**
     * Trigger associated with the configured catalog item. Deprecated in GitLab 19.4: Use `flowTriggers`.
     *
     * @deprecated Use `flowTriggers`. Deprecated in GitLab 19.4.
     */
    @Deprecated
    public AiCatalogItemConsumerCgBuilder flowTrigger(Consumer<AiFlowTriggerTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTrigger", new AiFlowTriggerTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger associated with the configured catalog item. Deprecated in GitLab 19.4: Use `flowTriggers`.
     *
     * @deprecated Use `flowTriggers`. Deprecated in GitLab 19.4.
     */
    @Deprecated
    public AiCatalogItemConsumerCgBuilder flowTrigger(AiFlowTriggerTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTrigger", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triggers associated with the configured catalog item. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogItemConsumerCgBuilder flowTriggers(Consumer<AiFlowTriggerTypeCgBuilder> selection) {
        return $_field("flowTriggers", new AiFlowTriggerTypeCgBuilder(), selection);
    }

    /**
     * Triggers associated with the configured catalog item. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogItemConsumerCgBuilder flowTriggers(AiFlowTriggerTypeCgBuilder selection) {
        return $_field("flowTriggers", selection);
    }

    /**
     * Triggers associated with the configured catalog item. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogItemConsumerCgBuilder flowTriggers(Consumer<AiFlowTriggerTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTriggers", new AiFlowTriggerTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Triggers associated with the configured catalog item. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogItemConsumerCgBuilder flowTriggers(AiFlowTriggerTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTriggers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the configuration item.
     */
    public AiCatalogItemConsumerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the configuration item.
     */
    public AiCatalogItemConsumerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration catalog item.
     */
    public AiCatalogItemConsumerCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection);
    }

    /**
     * Configuration catalog item.
     */
    public AiCatalogItemConsumerCgBuilder item(AiCatalogItemCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Configuration catalog item.
     */
    public AiCatalogItemConsumerCgBuilder item(Consumer<AiCatalogItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new AiCatalogItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration catalog item.
     */
    public AiCatalogItemConsumerCgBuilder item(AiCatalogItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Organization in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder organization(OrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent item consumer associated with the configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder parentItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("parentItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * Parent item consumer associated with the configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder parentItemConsumer(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("parentItemConsumer", selection);
    }

    /**
     * Parent item consumer associated with the configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder parentItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parent item consumer associated with the configured catalog item.
     */
    public AiCatalogItemConsumerCgBuilder parentItemConsumer(AiCatalogItemConsumerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("parentItemConsumer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolved item version according to the `pinnedVersionPrefix`.This field can only be resolved for 20 AiCatalogItemConsumers in any single request.
     */
    public AiCatalogItemConsumerCgBuilder pinnedItemVersion(Consumer<AiCatalogItemVersionCgBuilder> selection) {
        return $_field("pinnedItemVersion", new AiCatalogItemVersionCgBuilder(), selection);
    }

    /**
     * Resolved item version according to the `pinnedVersionPrefix`.This field can only be resolved for 20 AiCatalogItemConsumers in any single request.
     */
    public AiCatalogItemConsumerCgBuilder pinnedItemVersion(AiCatalogItemVersionCgBuilder selection) {
        return $_field("pinnedItemVersion", selection);
    }

    /**
     * Resolved item version according to the `pinnedVersionPrefix`.This field can only be resolved for 20 AiCatalogItemConsumers in any single request.
     */
    public AiCatalogItemConsumerCgBuilder pinnedItemVersion(Consumer<AiCatalogItemVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pinnedItemVersion", new AiCatalogItemVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resolved item version according to the `pinnedVersionPrefix`.This field can only be resolved for 20 AiCatalogItemConsumers in any single request.
     */
    public AiCatalogItemConsumerCgBuilder pinnedItemVersion(AiCatalogItemVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pinnedItemVersion", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version the item is pinned to, in the format `n.n.n`.
     */
    public AiCatalogItemConsumerCgBuilder pinnedVersionPrefix() {
        return $_field("pinnedVersionPrefix");
    }

    /**
     * Version the item is pinned to, in the format `n.n.n`.
     */
    public AiCatalogItemConsumerCgBuilder pinnedVersionPrefix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pinnedVersionPrefix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project in which the catalog item is configured.
     */
    public AiCatalogItemConsumerCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service account associated with the item consumer.
     */
    public AiCatalogItemConsumerCgBuilder serviceAccount(Consumer<UserCoreCgBuilder> selection) {
        return $_field("serviceAccount", new UserCoreCgBuilder(), selection);
    }

    /**
     * Service account associated with the item consumer.
     */
    public AiCatalogItemConsumerCgBuilder serviceAccount(UserCoreCgBuilder selection) {
        return $_field("serviceAccount", selection);
    }

    /**
     * Service account associated with the item consumer.
     */
    public AiCatalogItemConsumerCgBuilder serviceAccount(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceAccount", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service account associated with the item consumer.
     */
    public AiCatalogItemConsumerCgBuilder serviceAccount(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("serviceAccount", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogItemConsumerCgBuilder userPermissions(Consumer<AiCatalogItemConsumerPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new AiCatalogItemConsumerPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogItemConsumerCgBuilder userPermissions(AiCatalogItemConsumerPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogItemConsumerCgBuilder userPermissions(Consumer<AiCatalogItemConsumerPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new AiCatalogItemConsumerPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogItemConsumerCgBuilder userPermissions(AiCatalogItemConsumerPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the catalog item consumer configuration page.
     */
    public AiCatalogItemConsumerCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the catalog item consumer configuration page.
     */
    public AiCatalogItemConsumerCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }
}
