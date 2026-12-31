package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserCalloutCgBuilder extends CgTypeBuilder<UserCalloutCgBuilder> {

    public UserCalloutCgBuilder() {
        super("UserCallout");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserCalloutCgBuilder $_addAllFields() {
        $_field("dismissedAt");
        $_field("featureName");
        return this;
    }

    /**
     * Date when the callout was dismissed.
     */
    public UserCalloutCgBuilder dismissedAt() {
        return $_field("dismissedAt");
    }

    /**
     * Date when the callout was dismissed.
     */
    public UserCalloutCgBuilder dismissedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dismissedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the feature that the callout is for.
     */
    public UserCalloutCgBuilder featureName() {
        return $_field("featureName");
    }

    /**
     * Name of the feature that the callout is for.
     */
    public UserCalloutCgBuilder featureName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureName", new CgFieldBuilder.WithoutArgs(), options);
    }
}
