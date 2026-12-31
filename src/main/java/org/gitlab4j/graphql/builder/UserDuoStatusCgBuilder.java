package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the Duo status for a user.
 */
public class UserDuoStatusCgBuilder extends CgTypeBuilder<UserDuoStatusCgBuilder> {

    public UserDuoStatusCgBuilder() {
        super("UserDuoStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserDuoStatusCgBuilder $_addAllFields() {
        $_field("disabled");
        $_field("disabledReason");
        $_field("flowTriggerEvents");
        return this;
    }

    /**
     * Indicates if the user is disabled for assignment in Duo features.
     */
    public UserDuoStatusCgBuilder disabled() {
        return $_field("disabled");
    }

    /**
     * Indicates if the user is disabled for assignment in Duo features.
     */
    public UserDuoStatusCgBuilder disabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason why the user is disabled for assignment in Duo features.
     */
    public UserDuoStatusCgBuilder disabledReason() {
        return $_field("disabledReason");
    }

    /**
     * Reason why the user is disabled for assignment in Duo features.
     */
    public UserDuoStatusCgBuilder disabledReason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabledReason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of available flow trigger events for the user in Duo features.
     */
    public UserDuoStatusCgBuilder flowTriggerEvents() {
        return $_field("flowTriggerEvents");
    }

    /**
     * List of available flow trigger events for the user in Duo features.
     */
    public UserDuoStatusCgBuilder flowTriggerEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTriggerEvents", new CgFieldBuilder.WithoutArgs(), options);
    }
}
