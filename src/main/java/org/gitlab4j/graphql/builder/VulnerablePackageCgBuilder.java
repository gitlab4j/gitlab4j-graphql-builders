package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerable package. Used in vulnerability dependency data
 */
public class VulnerablePackageCgBuilder extends CgTypeBuilder<VulnerablePackageCgBuilder> {

    public VulnerablePackageCgBuilder() {
        super("VulnerablePackage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerablePackageCgBuilder $_addAllFields() {
        $_field("name");
        $_field("path");
        return this;
    }

    /**
     * Name of the vulnerable package.
     */
    public VulnerablePackageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the vulnerable package.
     */
    public VulnerablePackageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path of the vulnerable package.
     */
    public VulnerablePackageCgBuilder path() {
        return $_field("path");
    }

    /**
     * Path of the vulnerable package.
     */
    public VulnerablePackageCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }
}
