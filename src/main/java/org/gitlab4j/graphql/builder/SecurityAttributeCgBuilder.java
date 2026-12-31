package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A security attribute
 */
public class SecurityAttributeCgBuilder extends CgTypeBuilder<SecurityAttributeCgBuilder> {

    public SecurityAttributeCgBuilder() {
        super("SecurityAttribute");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityAttributeCgBuilder $_addAllFields() {
        $_field("color");
        $_field("description");
        $_field("editableState");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Color of the security attribute.
     */
    public SecurityAttributeCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the security attribute.
     */
    public SecurityAttributeCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the security attribute.
     */
    public SecurityAttributeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the security attribute.
     */
    public SecurityAttributeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Editable state of the security attribute.
     */
    public SecurityAttributeCgBuilder editableState() {
        return $_field("editableState");
    }

    /**
     * Editable state of the security attribute.
     */
    public SecurityAttributeCgBuilder editableState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editableState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the security attribute.
     */
    public SecurityAttributeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the security attribute.
     */
    public SecurityAttributeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security attribute.
     */
    public SecurityAttributeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security attribute.
     */
    public SecurityAttributeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security category the attribute belongs to.
     */
    public SecurityAttributeCgBuilder securityCategory(Consumer<SecurityCategoryCgBuilder> selection) {
        return $_field("securityCategory", new SecurityCategoryCgBuilder(), selection);
    }

    /**
     * Security category the attribute belongs to.
     */
    public SecurityAttributeCgBuilder securityCategory(SecurityCategoryCgBuilder selection) {
        return $_field("securityCategory", selection);
    }

    /**
     * Security category the attribute belongs to.
     */
    public SecurityAttributeCgBuilder securityCategory(Consumer<SecurityCategoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityCategory", new SecurityCategoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security category the attribute belongs to.
     */
    public SecurityAttributeCgBuilder securityCategory(SecurityCategoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityCategory", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
