package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Version-related warning for a connected Agent
 */
public class AgentVersionWarningCgBuilder extends CgTypeBuilder<AgentVersionWarningCgBuilder> {

    public AgentVersionWarningCgBuilder() {
        super("AgentVersionWarning");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentVersionWarningCgBuilder $_addAllFields() {
        $_field("message");
        $_field("type");
        return this;
    }

    /**
     * Warning message related to the version.
     */
    public AgentVersionWarningCgBuilder message() {
        return $_field("message");
    }

    /**
     * Warning message related to the version.
     */
    public AgentVersionWarningCgBuilder message(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("message", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warning type related to the version.
     */
    public AgentVersionWarningCgBuilder type() {
        return $_field("type");
    }

    /**
     * Warning type related to the version.
     */
    public AgentVersionWarningCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
