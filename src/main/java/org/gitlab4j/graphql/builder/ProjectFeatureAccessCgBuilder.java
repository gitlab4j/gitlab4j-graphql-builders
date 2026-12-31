package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the access level required by the user to access a project feature
 */
public class ProjectFeatureAccessCgBuilder extends CgTypeBuilder<ProjectFeatureAccessCgBuilder> {

    public ProjectFeatureAccessCgBuilder() {
        super("ProjectFeatureAccess");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectFeatureAccessCgBuilder $_addAllFields() {
        $_field("integerValue");
        $_field("stringValue");
        return this;
    }

    /**
     * Integer representation of access level.
     */
    public ProjectFeatureAccessCgBuilder integerValue() {
        return $_field("integerValue");
    }

    /**
     * Integer representation of access level.
     */
    public ProjectFeatureAccessCgBuilder integerValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("integerValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * String representation of access level.
     */
    public ProjectFeatureAccessCgBuilder stringValue() {
        return $_field("stringValue");
    }

    /**
     * String representation of access level.
     */
    public ProjectFeatureAccessCgBuilder stringValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stringValue", new CgFieldBuilder.WithoutArgs(), options);
    }
}
