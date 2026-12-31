package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An AI catalog third party flow
 */
public class AiCatalogThirdPartyFlowCgBuilder extends CgTypeBuilder<AiCatalogThirdPartyFlowCgBuilder> {

    public AiCatalogThirdPartyFlowCgBuilder() {
        super("AiCatalogThirdPartyFlow");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiCatalogThirdPartyFlowCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("foundational");
        $_field("foundationalFlowReference");
        $_field("id");
        $_field("isEnabledInManagedByProject");
        $_field("itemType");
        $_field("last30DayUsageCount");
        $_field("name");
        $_field("softDeleted");
        $_field("softDeletedAt");
        $_field("starCount");
        $_field("starred");
        $_field("updatedAt");
        $_field("verificationLevel");
        return this;
    }

    /**
     * Whether a flow trigger for the flow can carry a configured goal. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder acceptsTriggerGoal() {
        return $_field("acceptsTriggerGoal");
    }

    /**
     * Whether a flow trigger for the flow can carry a configured goal. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder acceptsTriggerGoal(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptsTriggerGoal", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Item configuration for the given group. Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForGroup(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("configurationForGroup", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * Item configuration for the given group. Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForGroup(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("configurationForGroup", selection);
    }

    /**
     * Item configuration for the given group. Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForGroup(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<ConfigurationForGroupArgs> options) {
        return $_field("configurationForGroup", new AiCatalogItemConsumerCgBuilder(), selection, new ConfigurationForGroupArgs(), options);
    }

    /**
     * Item configuration for the given group. Introduced in GitLab 18.7: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForGroup(AiCatalogItemConsumerCgBuilder selection, Consumer<ConfigurationForGroupArgs> options) {
        return $_field("configurationForGroup", selection, new ConfigurationForGroupArgs(), options);
    }

    /**
     * Item configuration for the given project. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForProject(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("configurationForProject", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * Item configuration for the given project. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForProject(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("configurationForProject", selection);
    }

    /**
     * Item configuration for the given project. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForProject(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<ConfigurationForProjectArgs> options) {
        return $_field("configurationForProject", new AiCatalogItemConsumerCgBuilder(), selection, new ConfigurationForProjectArgs(), options);
    }

    /**
     * Item configuration for the given project. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder configurationForProject(AiCatalogItemConsumerCgBuilder selection, Consumer<ConfigurationForProjectArgs> options) {
        return $_field("configurationForProject", selection, new ConfigurationForProjectArgs(), options);
    }

    /**
     * Timestamp of when the item was created.
     */
    public AiCatalogThirdPartyFlowCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the item was created.
     */
    public AiCatalogThirdPartyFlowCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public AiCatalogThirdPartyFlowCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public AiCatalogThirdPartyFlowCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the item in effect for the given namespace, falling back to the latest version when none is in effect. In a project namespace, resolves to the project configuration pinned version when enabled, otherwise the latest version. In a group namespace, resolves to the group configuration pinned version when enabled, otherwise the latest version. In the global namespace, always resolves to the latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder effectiveVersion(Consumer<AiCatalogItemVersionCgBuilder> selection) {
        return $_field("effectiveVersion", new AiCatalogItemVersionCgBuilder(), selection);
    }

    /**
     * Version of the item in effect for the given namespace, falling back to the latest version when none is in effect. In a project namespace, resolves to the project configuration pinned version when enabled, otherwise the latest version. In a group namespace, resolves to the group configuration pinned version when enabled, otherwise the latest version. In the global namespace, always resolves to the latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder effectiveVersion(AiCatalogItemVersionCgBuilder selection) {
        return $_field("effectiveVersion", selection);
    }

    /**
     * Version of the item in effect for the given namespace, falling back to the latest version when none is in effect. In a project namespace, resolves to the project configuration pinned version when enabled, otherwise the latest version. In a group namespace, resolves to the group configuration pinned version when enabled, otherwise the latest version. In the global namespace, always resolves to the latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder effectiveVersion(Consumer<AiCatalogItemVersionCgBuilder> selection, Consumer<EffectiveVersionArgs> options) {
        return $_field("effectiveVersion", new AiCatalogItemVersionCgBuilder(), selection, new EffectiveVersionArgs(), options);
    }

    /**
     * Version of the item in effect for the given namespace, falling back to the latest version when none is in effect. In a project namespace, resolves to the project configuration pinned version when enabled, otherwise the latest version. In a group namespace, resolves to the group configuration pinned version when enabled, otherwise the latest version. In the global namespace, always resolves to the latest version. Introduced in GitLab 19.3: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder effectiveVersion(AiCatalogItemVersionCgBuilder selection, Consumer<EffectiveVersionArgs> options) {
        return $_field("effectiveVersion", selection, new EffectiveVersionArgs(), options);
    }

    /**
     * Whether the item is a foundational item.
     */
    public AiCatalogThirdPartyFlowCgBuilder foundational() {
        return $_field("foundational");
    }

    /**
     * Whether the item is a foundational item.
     */
    public AiCatalogThirdPartyFlowCgBuilder foundational(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("foundational", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Foundational flow reference.
     */
    public AiCatalogThirdPartyFlowCgBuilder foundationalFlowReference() {
        return $_field("foundationalFlowReference");
    }

    /**
     * Foundational flow reference.
     */
    public AiCatalogThirdPartyFlowCgBuilder foundationalFlowReference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("foundationalFlowReference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the item is enabled in the project it is managed by. This field can only be resolved for one AiCatalogItem in any single request.
     */
    public AiCatalogThirdPartyFlowCgBuilder isEnabledInManagedByProject() {
        return $_field("isEnabledInManagedByProject");
    }

    /**
     * Whether the item is enabled in the project it is managed by. This field can only be resolved for one AiCatalogItem in any single request.
     */
    public AiCatalogThirdPartyFlowCgBuilder isEnabledInManagedByProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isEnabledInManagedByProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder itemType() {
        return $_field("itemType");
    }

    /**
     * Type of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder itemType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("itemType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects using the item in the last 30 days.
     */
    public AiCatalogThirdPartyFlowCgBuilder last30DayUsageCount() {
        return $_field("last30DayUsageCount");
    }

    /**
     * Number of projects using the item in the last 30 days.
     */
    public AiCatalogThirdPartyFlowCgBuilder last30DayUsageCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("last30DayUsageCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest version of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder latestVersion(Consumer<AiCatalogItemVersionCgBuilder> selection) {
        return $_field("latestVersion", new AiCatalogItemVersionCgBuilder(), selection);
    }

    /**
     * Latest version of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder latestVersion(AiCatalogItemVersionCgBuilder selection) {
        return $_field("latestVersion", selection);
    }

    /**
     * Latest version of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder latestVersion(Consumer<AiCatalogItemVersionCgBuilder> selection, Consumer<LatestVersionArgs> options) {
        return $_field("latestVersion", new AiCatalogItemVersionCgBuilder(), selection, new LatestVersionArgs(), options);
    }

    /**
     * Latest version of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder latestVersion(AiCatalogItemVersionCgBuilder selection, Consumer<LatestVersionArgs> options) {
        return $_field("latestVersion", selection, new LatestVersionArgs(), options);
    }

    /**
     * Name of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the item is publicly visible in the catalog. Deprecated in GitLab 19.3: Use `visibility`.
     *
     * @deprecated Use `visibility`. Deprecated in GitLab 19.3.
     */
    @Deprecated
    public AiCatalogThirdPartyFlowCgBuilder public_() {
        return $_field("public");
    }

    /**
     * Whether the item is publicly visible in the catalog. Deprecated in GitLab 19.3: Use `visibility`.
     *
     * @deprecated Use `visibility`. Deprecated in GitLab 19.3.
     */
    @Deprecated
    public AiCatalogThirdPartyFlowCgBuilder public_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("public", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the item has been soft deleted.
     */
    public AiCatalogThirdPartyFlowCgBuilder softDeleted() {
        return $_field("softDeleted");
    }

    /**
     * Indicates if the item has been soft deleted.
     */
    public AiCatalogThirdPartyFlowCgBuilder softDeleted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("softDeleted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item was soft deleted.
     */
    public AiCatalogThirdPartyFlowCgBuilder softDeletedAt() {
        return $_field("softDeletedAt");
    }

    /**
     * Timestamp of when the item was soft deleted.
     */
    public AiCatalogThirdPartyFlowCgBuilder softDeletedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("softDeletedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of stars for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder starCount() {
        return $_field("starCount");
    }

    /**
     * Number of stars for the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder starCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("starCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user has starred the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder starred() {
        return $_field("starred");
    }

    /**
     * Whether the current user has starred the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder starred(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("starred", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the item was updated.
     */
    public AiCatalogThirdPartyFlowCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the item was updated.
     */
    public AiCatalogThirdPartyFlowCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogThirdPartyFlowCgBuilder userPermissions(Consumer<AiCatalogItemPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new AiCatalogItemPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogThirdPartyFlowCgBuilder userPermissions(AiCatalogItemPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogThirdPartyFlowCgBuilder userPermissions(Consumer<AiCatalogItemPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new AiCatalogItemPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public AiCatalogThirdPartyFlowCgBuilder userPermissions(AiCatalogItemPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification level of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder verificationLevel() {
        return $_field("verificationLevel");
    }

    /**
     * Verification level of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder verificationLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder versions(Consumer<AiCatalogItemVersionConnectionCgBuilder> selection) {
        return $_field("versions", new AiCatalogItemVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder versions(AiCatalogItemVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder versions(Consumer<AiCatalogItemVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new AiCatalogItemVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the item.
     */
    public AiCatalogThirdPartyFlowCgBuilder versions(AiCatalogItemVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Visibility of the item in the catalog. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder visibility() {
        return $_field("visibility");
    }

    /**
     * Visibility of the item in the catalog. Introduced in GitLab 19.2: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder visibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibility", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the item in the AI catalog. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the item in the AI catalog. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiCatalogThirdPartyFlowCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>configurationForGroup</code>. The required ones are always parameters of the method.
     */
    public static class ConfigurationForGroupArgs extends CgFieldBuilder<ConfigurationForGroupArgs> {

        public ConfigurationForGroupArgs $_addAllArgs() {
            $_arg("groupId");
            return this;
        }

        /**
         * Global ID of the group to return the item configuration of.
         */
        public ConfigurationForGroupArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Global ID of the group to return the item configuration of.
         */
        public ConfigurationForGroupArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }
    }

    /**
     * Arguments of <code>configurationForProject</code>. The required ones are always parameters of the method.
     */
    public static class ConfigurationForProjectArgs extends CgFieldBuilder<ConfigurationForProjectArgs> {

        public ConfigurationForProjectArgs $_addAllArgs() {
            $_arg("projectId");
            return this;
        }

        /**
         * Global ID of the project to return the item configuration of.
         */
        public ConfigurationForProjectArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project to return the item configuration of.
         */
        public ConfigurationForProjectArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }
    }

    /**
     * Arguments of <code>effectiveVersion</code>. The required ones are always parameters of the method.
     */
    public static class EffectiveVersionArgs extends CgFieldBuilder<EffectiveVersionArgs> {

        public EffectiveVersionArgs $_addAllArgs() {
            $_arg("projectId");
            $_arg("groupId");
            return this;
        }

        /**
         * Global ID of the project to return the effective version for.
         */
        public EffectiveVersionArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * Global ID of the project to return the effective version for.
         */
        public EffectiveVersionArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Global ID of the group to return the effective version for.
         */
        public EffectiveVersionArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * Global ID of the group to return the effective version for.
         */
        public EffectiveVersionArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }
    }

    /**
     * Arguments of <code>latestVersion</code>. The required ones are always parameters of the method.
     */
    public static class LatestVersionArgs extends CgFieldBuilder<LatestVersionArgs> {

        public LatestVersionArgs $_addAllArgs() {
            $_arg("released");
            return this;
        }

        /**
         * Return the latest released version.
         */
        public LatestVersionArgs released() {
            return $_arg("released");
        }

        /**
         * Return the latest released version.
         */
        public LatestVersionArgs released(Consumer<CgArgBuilder> options) {
            return $_arg("released", options);
        }
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
