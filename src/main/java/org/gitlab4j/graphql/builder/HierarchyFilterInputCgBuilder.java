package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class HierarchyFilterInputCgBuilder extends CgInputBuilder<HierarchyFilterInputCgBuilder> {

    public HierarchyFilterInputCgBuilder() {
        super("HierarchyFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public HierarchyFilterInputCgBuilder $_addAllFields() {
        $_field("parentIds");
        $_field("includeDescendantWorkItems");
        $_field("parentWildcardId");
        return this;
    }

    /**
     * Filter work items by global IDs of their parent items (maximum is 100 items).
     */
    public HierarchyFilterInputCgBuilder parentIds() {
        return $_field("parentIds");
    }

    /**
     * Filter work items by global IDs of their parent items (maximum is 100 items).
     */
    public HierarchyFilterInputCgBuilder parentIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentIds", options);
    }

    /**
     * Whether to include work items of descendant parents when filtering by parent_ids.
     */
    public HierarchyFilterInputCgBuilder includeDescendantWorkItems() {
        return $_field("includeDescendantWorkItems");
    }

    /**
     * Whether to include work items of descendant parents when filtering by parent_ids.
     */
    public HierarchyFilterInputCgBuilder includeDescendantWorkItems(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeDescendantWorkItems", options);
    }

    /**
     * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.3: Status: Experiment.
     */
    public HierarchyFilterInputCgBuilder parentWildcardId() {
        return $_field("parentWildcardId");
    }

    /**
     * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.3: Status: Experiment.
     */
    public HierarchyFilterInputCgBuilder parentWildcardId(Consumer<CgInputFieldBuilder> options) {
        return $_field("parentWildcardId", options);
    }
}
