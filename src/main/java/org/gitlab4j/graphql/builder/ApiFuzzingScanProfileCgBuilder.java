package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An API fuzzing scan profile.
 */
public class ApiFuzzingScanProfileCgBuilder extends CgTypeBuilder<ApiFuzzingScanProfileCgBuilder> {

    public ApiFuzzingScanProfileCgBuilder() {
        super("ApiFuzzingScanProfile");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApiFuzzingScanProfileCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        $_field("yaml");
        return this;
    }

    /**
     * Short description of the profile.
     */
    public ApiFuzzingScanProfileCgBuilder description() {
        return $_field("description");
    }

    /**
     * Short description of the profile.
     */
    public ApiFuzzingScanProfileCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique name of the profile.
     */
    public ApiFuzzingScanProfileCgBuilder name() {
        return $_field("name");
    }

    /**
     * Unique name of the profile.
     */
    public ApiFuzzingScanProfileCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Syntax highlighted HTML representation of the YAML.
     */
    public ApiFuzzingScanProfileCgBuilder yaml() {
        return $_field("yaml");
    }

    /**
     * Syntax highlighted HTML representation of the YAML.
     */
    public ApiFuzzingScanProfileCgBuilder yaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("yaml", new CgFieldBuilder.WithoutArgs(), options);
    }
}
