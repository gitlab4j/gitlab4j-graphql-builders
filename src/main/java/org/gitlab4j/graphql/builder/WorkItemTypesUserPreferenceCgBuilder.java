package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemTypesUserPreferenceCgBuilder extends CgTypeBuilder<WorkItemTypesUserPreferenceCgBuilder> {

    public WorkItemTypesUserPreferenceCgBuilder() {
        super("WorkItemTypesUserPreference");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTypesUserPreferenceCgBuilder $_addAllFields() {
        $_field("displaySettings");
        $_field("sort");
        return this;
    }

    /**
     * Display settings for the work item lists.
     */
    public WorkItemTypesUserPreferenceCgBuilder displaySettings() {
        return $_field("displaySettings");
    }

    /**
     * Display settings for the work item lists.
     */
    public WorkItemTypesUserPreferenceCgBuilder displaySettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displaySettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace for the user preference.
     */
    public WorkItemTypesUserPreferenceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace for the user preference.
     */
    public WorkItemTypesUserPreferenceCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace for the user preference.
     */
    public WorkItemTypesUserPreferenceCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace for the user preference.
     */
    public WorkItemTypesUserPreferenceCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sort order for work item lists.
     */
    public WorkItemTypesUserPreferenceCgBuilder sort() {
        return $_field("sort");
    }

    /**
     * Sort order for work item lists.
     */
    public WorkItemTypesUserPreferenceCgBuilder sort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemTypesUserPreferenceCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemTypesUserPreferenceCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemTypesUserPreferenceCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemTypesUserPreferenceCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
