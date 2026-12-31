package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserGroupCalloutCgBuilder extends CgTypeBuilder<UserGroupCalloutCgBuilder> {

    public UserGroupCalloutCgBuilder() {
        super("UserGroupCallout");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserGroupCalloutCgBuilder $_addAllFields() {
        $_field("dismissedAt");
        $_field("featureName");
        $_field("groupId");
        return this;
    }

    /**
     * Date when the callout was dismissed.
     */
    public UserGroupCalloutCgBuilder dismissedAt() {
        return $_field("dismissedAt");
    }

    /**
     * Date when the callout was dismissed.
     */
    public UserGroupCalloutCgBuilder dismissedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the feature that the callout is for.
     */
    public UserGroupCalloutCgBuilder featureName() {
        return $_field("featureName");
    }

    /**
     * Name of the feature that the callout is for.
     */
    public UserGroupCalloutCgBuilder featureName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group id that the callout applies.
     */
    public UserGroupCalloutCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * Group id that the callout applies.
     */
    public UserGroupCalloutCgBuilder groupId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupId", new CgFieldBuilder.WithoutArgs(), options);
    }
}
