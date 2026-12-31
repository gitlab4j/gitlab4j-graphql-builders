package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the access level of a relationship between a User and object that it is related to
 */
public class AccessLevelCgBuilder extends CgTypeBuilder<AccessLevelCgBuilder> {

    public AccessLevelCgBuilder() {
        super("AccessLevel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessLevelCgBuilder $_addAllFields() {
        $_field("humanAccess");
        $_field("integerValue");
        $_field("stringValue");
        return this;
    }

    /**
     * Human-readable display name for the access level.
     */
    public AccessLevelCgBuilder humanAccess() {
        return $_field("humanAccess");
    }

    /**
     * Human-readable display name for the access level.
     */
    public AccessLevelCgBuilder humanAccess(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanAccess", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Integer number of the access level.
     */
    public AccessLevelCgBuilder integerValue() {
        return $_field("integerValue");
    }

    /**
     * Integer number of the access level.
     */
    public AccessLevelCgBuilder integerValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("integerValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enum string of the the access level.
     */
    public AccessLevelCgBuilder stringValue() {
        return $_field("stringValue");
    }

    /**
     * Enum string of the the access level.
     */
    public AccessLevelCgBuilder stringValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stringValue", new CgFieldBuilder.WithoutArgs(), options);
    }
}
