package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A quick action available to the current user on a noteable.
 */
public class QuickActionCommandCgBuilder extends CgTypeBuilder<QuickActionCommandCgBuilder> {

    public QuickActionCommandCgBuilder() {
        super("QuickActionCommand");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public QuickActionCommandCgBuilder $_addAllFields() {
        $_field("aliases");
        $_field("description");
        $_field("icon");
        $_field("name");
        $_field("params");
        $_field("warning");
        return this;
    }

    /**
     * Aliases that also invoke the command.
     */
    public QuickActionCommandCgBuilder aliases() {
        return $_field("aliases");
    }

    /**
     * Aliases that also invoke the command.
     */
    public QuickActionCommandCgBuilder aliases(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aliases", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of what the command does.
     */
    public QuickActionCommandCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of what the command does.
     */
    public QuickActionCommandCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the icon associated with the command.
     */
    public QuickActionCommandCgBuilder icon() {
        return $_field("icon");
    }

    /**
     * Name of the icon associated with the command.
     */
    public QuickActionCommandCgBuilder icon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("icon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Primary name of the command, rendered as `/name`.
     */
    public QuickActionCommandCgBuilder name() {
        return $_field("name");
    }

    /**
     * Primary name of the command, rendered as `/name`.
     */
    public QuickActionCommandCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Parameter hints shown after the command.
     */
    public QuickActionCommandCgBuilder params() {
        return $_field("params");
    }

    /**
     * Parameter hints shown after the command.
     */
    public QuickActionCommandCgBuilder params(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("params", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warning about side effects of running the command.
     */
    public QuickActionCommandCgBuilder warning() {
        return $_field("warning");
    }

    /**
     * Warning about side effects of running the command.
     */
    public QuickActionCommandCgBuilder warning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warning", new CgFieldBuilder.WithoutArgs(), options);
    }
}
