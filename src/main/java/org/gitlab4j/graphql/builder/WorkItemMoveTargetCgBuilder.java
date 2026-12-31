package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Valid target work item types and a suggested target for moving work items of a given source type to a different namespace.
 */
public class WorkItemMoveTargetCgBuilder extends CgTypeBuilder<WorkItemMoveTargetCgBuilder> {

    public WorkItemMoveTargetCgBuilder() {
        super("WorkItemMoveTarget");
    }

    /**
     * Source work item type the suggestion is computed for.
     */
    public WorkItemMoveTargetCgBuilder sourceType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("sourceType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Source work item type the suggestion is computed for.
     */
    public WorkItemMoveTargetCgBuilder sourceType(WorkItemTypeCgBuilder selection) {
        return $_field("sourceType", selection);
    }

    /**
     * Source work item type the suggestion is computed for.
     */
    public WorkItemMoveTargetCgBuilder sourceType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source work item type the suggestion is computed for.
     */
    public WorkItemMoveTargetCgBuilder sourceType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recommended target work item type in the destination namespace. Matches by global ID first (covers system-defined and converted custom types across namespaces), then falls back to matching by name. Returns `null` when no clear match exists; callers should let the user pick manually.
     */
    public WorkItemMoveTargetCgBuilder suggestedTargetType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("suggestedTargetType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Recommended target work item type in the destination namespace. Matches by global ID first (covers system-defined and converted custom types across namespaces), then falls back to matching by name. Returns `null` when no clear match exists; callers should let the user pick manually.
     */
    public WorkItemMoveTargetCgBuilder suggestedTargetType(WorkItemTypeCgBuilder selection) {
        return $_field("suggestedTargetType", selection);
    }

    /**
     * Recommended target work item type in the destination namespace. Matches by global ID first (covers system-defined and converted custom types across namespaces), then falls back to matching by name. Returns `null` when no clear match exists; callers should let the user pick manually.
     */
    public WorkItemMoveTargetCgBuilder suggestedTargetType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestedTargetType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recommended target work item type in the destination namespace. Matches by global ID first (covers system-defined and converted custom types across namespaces), then falls back to matching by name. Returns `null` when no clear match exists; callers should let the user pick manually.
     */
    public WorkItemMoveTargetCgBuilder suggestedTargetType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestedTargetType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types in the destination namespace that the source type can be moved into. Includes the destination type that equals the source by global ID (if present) and the source type's conversion targets that exist in the destination namespace.
     */
    public WorkItemMoveTargetCgBuilder validTargetTypes(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("validTargetTypes", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Work item types in the destination namespace that the source type can be moved into. Includes the destination type that equals the source by global ID (if present) and the source type's conversion targets that exist in the destination namespace.
     */
    public WorkItemMoveTargetCgBuilder validTargetTypes(WorkItemTypeCgBuilder selection) {
        return $_field("validTargetTypes", selection);
    }

    /**
     * Work item types in the destination namespace that the source type can be moved into. Includes the destination type that equals the source by global ID (if present) and the source type's conversion targets that exist in the destination namespace.
     */
    public WorkItemMoveTargetCgBuilder validTargetTypes(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validTargetTypes", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work item types in the destination namespace that the source type can be moved into. Includes the destination type that equals the source by global ID (if present) and the source type's conversion targets that exist in the destination namespace.
     */
    public WorkItemMoveTargetCgBuilder validTargetTypes(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("validTargetTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
