package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * A node of an epic tree.
 */
public class EpicTreeNodeFieldsInputTypeCgBuilder extends CgInputBuilder<EpicTreeNodeFieldsInputTypeCgBuilder> {

    public EpicTreeNodeFieldsInputTypeCgBuilder() {
        super("EpicTreeNodeFieldsInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder $_addAllFields() {
        $_field("id");
        $_field("adjacentReferenceId");
        $_field("relativePosition");
        $_field("newParentId");
        return this;
    }

    /**
     * ID of the epic issue or epic that is being moved.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the epic issue or epic that is being moved.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * ID of the epic issue or issue the epic or issue is switched with.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder adjacentReferenceId() {
        return $_field("adjacentReferenceId");
    }

    /**
     * ID of the epic issue or issue the epic or issue is switched with.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder adjacentReferenceId(Consumer<CgInputFieldBuilder> options) {
        return $_field("adjacentReferenceId", options);
    }

    /**
     * Type of switch. Valid values are `after` or `before`.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder relativePosition() {
        return $_field("relativePosition");
    }

    /**
     * Type of switch. Valid values are `after` or `before`.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder relativePosition(Consumer<CgInputFieldBuilder> options) {
        return $_field("relativePosition", options);
    }

    /**
     * ID of the new parent epic.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder newParentId() {
        return $_field("newParentId");
    }

    /**
     * ID of the new parent epic.
     */
    public EpicTreeNodeFieldsInputTypeCgBuilder newParentId(Consumer<CgInputFieldBuilder> options) {
        return $_field("newParentId", options);
    }
}
