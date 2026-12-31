package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemTypeCgBuilder extends CgTypeBuilder<WorkItemTypeCgBuilder> {

    public WorkItemTypeCgBuilder() {
        super("WorkItemType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTypeCgBuilder $_addAllFields() {
        $_field("iconName");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Indicates whether the work item type is archived. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Indicates whether the work item type is archived. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type can be promoted to an objective. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder canPromoteToObjective() {
        return $_field("canPromoteToObjective");
    }

    /**
     * Indicates whether the work item type can be promoted to an objective. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder canPromoteToObjective(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canPromoteToObjective", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is creatable by the API. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder canUserCreateItems() {
        return $_field("canUserCreateItems");
    }

    /**
     * Indicates whether the work item type is creatable by the API. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder canUserCreateItems(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canUserCreateItems", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is enabled. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemTypeCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether the work item type is enabled. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemTypeCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the work item type is enabled by default when new child namespaces are created. Introduced in GitLab 19.0: Status: Experiment.
     */
    public WorkItemTypeCgBuilder enabledByDefaultForNewNamespaces() {
        return $_field("enabledByDefaultForNewNamespaces");
    }

    /**
     * Whether the work item type is enabled by default when new child namespaces are created. Introduced in GitLab 19.0: Status: Experiment.
     */
    public WorkItemTypeCgBuilder enabledByDefaultForNewNamespaces(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledByDefaultForNewNamespaces", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon name of the work item type.
     */
    public WorkItemTypeCgBuilder iconName() {
        return $_field("iconName");
    }

    /**
     * Icon name of the work item type.
     */
    public WorkItemTypeCgBuilder iconName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iconName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the work item type.
     */
    public WorkItemTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the work item type.
     */
    public WorkItemTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is configurable. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isConfigurable() {
        return $_field("isConfigurable");
    }

    /**
     * Indicates whether the work item type is configurable. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isConfigurable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isConfigurable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is filterable in board view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isFilterableBoardView() {
        return $_field("isFilterableBoardView");
    }

    /**
     * Indicates whether the work item type is filterable in board view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isFilterableBoardView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isFilterableBoardView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is filterable in list view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isFilterableListView() {
        return $_field("isFilterableListView");
    }

    /**
     * Indicates whether the work item type is filterable in list view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isFilterableListView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isFilterableListView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type belongs only to a group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isGroupWorkItemType() {
        return $_field("isGroupWorkItemType");
    }

    /**
     * Indicates whether the work item type belongs only to a group. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isGroupWorkItemType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isGroupWorkItemType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is for incident management. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isIncidentManagement() {
        return $_field("isIncidentManagement");
    }

    /**
     * Indicates whether the work item type is for incident management. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isIncidentManagement(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isIncidentManagement", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type is for service desk. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isServiceDesk() {
        return $_field("isServiceDesk");
    }

    /**
     * Indicates whether the work item type is for service desk. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder isServiceDesk(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isServiceDesk", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the work item type.
     */
    public WorkItemTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the work item type.
     */
    public WorkItemTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type should show the project selector. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder showProjectSelector() {
        return $_field("showProjectSelector");
    }

    /**
     * Indicates whether the work item type should show the project selector. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder showProjectSelector(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showProjectSelector", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Supported conversion types for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportedConversionTypes(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("supportedConversionTypes", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Supported conversion types for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportedConversionTypes(WorkItemTypeCgBuilder selection) {
        return $_field("supportedConversionTypes", selection);
    }

    /**
     * Supported conversion types for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportedConversionTypes(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("supportedConversionTypes", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Supported conversion types for the work item type. Introduced in GitLab 17.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportedConversionTypes(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("supportedConversionTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type can be moved or not. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportsMoveAction() {
        return $_field("supportsMoveAction");
    }

    /**
     * Indicates whether the work item type can be moved or not. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportsMoveAction(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("supportsMoveAction", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type supports roadmap view. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportsRoadmapView() {
        return $_field("supportsRoadmapView");
    }

    /**
     * Indicates whether the work item type supports roadmap view. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder supportsRoadmapView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("supportsRoadmapView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widgets that will be lost when converting from source work item type to target work item type.
     */
    public WorkItemTypeCgBuilder unavailableWidgetsOnConversion(Consumer<WorkItemWidgetDefinitionCgBuilder> selection) {
        return $_field("unavailableWidgetsOnConversion", new WorkItemWidgetDefinitionCgBuilder(), selection);
    }

    /**
     * Widgets that will be lost when converting from source work item type to target work item type.
     */
    public WorkItemTypeCgBuilder unavailableWidgetsOnConversion(WorkItemWidgetDefinitionCgBuilder selection) {
        return $_field("unavailableWidgetsOnConversion", selection);
    }

    /**
     * Widgets that will be lost when converting from source work item type to target work item type.
     */
    public WorkItemTypeCgBuilder unavailableWidgetsOnConversion(Consumer<WorkItemWidgetDefinitionCgBuilder> selection, Consumer<UnavailableWidgetsOnConversionArgs> options) {
        return $_field("unavailableWidgetsOnConversion", new WorkItemWidgetDefinitionCgBuilder(), selection, new UnavailableWidgetsOnConversionArgs(), options);
    }

    /**
     * Widgets that will be lost when converting from source work item type to target work item type.
     */
    public WorkItemTypeCgBuilder unavailableWidgetsOnConversion(WorkItemWidgetDefinitionCgBuilder selection, Consumer<UnavailableWidgetsOnConversionArgs> options) {
        return $_field("unavailableWidgetsOnConversion", selection, new UnavailableWidgetsOnConversionArgs(), options);
    }

    /**
     * Indicates whether the work item type uses the issue view instead of work item view. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder useIssueView() {
        return $_field("useIssueView");
    }

    /**
     * Indicates whether the work item type uses the issue view instead of work item view. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder useIssueView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("useIssueView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item type should be visible in the settings page. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder visibleInSettings() {
        return $_field("visibleInSettings");
    }

    /**
     * Indicates whether the work item type should be visible in the settings page. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemTypeCgBuilder visibleInSettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibleInSettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available widgets for the work item type. Introduced in GitLab 16.7: Status: Experiment.
     */
    public WorkItemTypeCgBuilder widgetDefinitions(Consumer<WorkItemWidgetDefinitionCgBuilder> selection) {
        return $_field("widgetDefinitions", new WorkItemWidgetDefinitionCgBuilder(), selection);
    }

    /**
     * Available widgets for the work item type. Introduced in GitLab 16.7: Status: Experiment.
     */
    public WorkItemTypeCgBuilder widgetDefinitions(WorkItemWidgetDefinitionCgBuilder selection) {
        return $_field("widgetDefinitions", selection);
    }

    /**
     * Available widgets for the work item type. Introduced in GitLab 16.7: Status: Experiment.
     */
    public WorkItemTypeCgBuilder widgetDefinitions(Consumer<WorkItemWidgetDefinitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("widgetDefinitions", new WorkItemWidgetDefinitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Available widgets for the work item type. Introduced in GitLab 16.7: Status: Experiment.
     */
    public WorkItemTypeCgBuilder widgetDefinitions(WorkItemWidgetDefinitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("widgetDefinitions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>unavailableWidgetsOnConversion</code>. The required ones are always parameters of the method.
     */
    public static class UnavailableWidgetsOnConversionArgs extends CgFieldBuilder<UnavailableWidgetsOnConversionArgs> {

        public UnavailableWidgetsOnConversionArgs $_addAllArgs() {
            $_arg("target");
            return this;
        }

        /**
         * Target work item type to convert to.
         */
        public UnavailableWidgetsOnConversionArgs target() {
            return $_arg("target");
        }

        /**
         * Target work item type to convert to.
         */
        public UnavailableWidgetsOnConversionArgs target(Consumer<CgArgBuilder> options) {
            return $_arg("target", options);
        }
    }
}
