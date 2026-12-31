package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a targeted message
 */
public class TargetedMessageCgBuilder extends CgTypeBuilder<TargetedMessageCgBuilder> {

    public TargetedMessageCgBuilder() {
        super("TargetedMessage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TargetedMessageCgBuilder $_addAllFields() {
        $_field("id");
        $_field("roles");
        $_field("targetType");
        return this;
    }

    /**
     * ID of the targeted message.
     */
    public TargetedMessageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the targeted message.
     */
    public TargetedMessageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Roles targeted by the message. Empty array means all roles.
     */
    public TargetedMessageCgBuilder roles() {
        return $_field("roles");
    }

    /**
     * Roles targeted by the message. Empty array means all roles.
     */
    public TargetedMessageCgBuilder roles(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("roles", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the targeted message (e.g., banner_page_level).
     */
    public TargetedMessageCgBuilder targetType() {
        return $_field("targetType");
    }

    /**
     * Type of the targeted message (e.g., banner_page_level).
     */
    public TargetedMessageCgBuilder targetType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
