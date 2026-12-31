package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A security category
 */
public class SecurityCategoryCgBuilder extends CgTypeBuilder<SecurityCategoryCgBuilder> {

    public SecurityCategoryCgBuilder() {
        super("SecurityCategory");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityCategoryCgBuilder $_addAllFields() {
        $_field("description");
        $_field("editableState");
        $_field("id");
        $_field("multipleSelection");
        $_field("name");
        $_field("templateType");
        return this;
    }

    /**
     * Description of the security category.
     */
    public SecurityCategoryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the security category.
     */
    public SecurityCategoryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Editable state of the security category.
     */
    public SecurityCategoryCgBuilder editableState() {
        return $_field("editableState");
    }

    /**
     * Editable state of the security category.
     */
    public SecurityCategoryCgBuilder editableState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editableState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the security category.
     */
    public SecurityCategoryCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the security category.
     */
    public SecurityCategoryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether multiple attributes can be selected.
     */
    public SecurityCategoryCgBuilder multipleSelection() {
        return $_field("multipleSelection");
    }

    /**
     * Whether multiple attributes can be selected.
     */
    public SecurityCategoryCgBuilder multipleSelection(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("multipleSelection", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security category.
     */
    public SecurityCategoryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security category.
     */
    public SecurityCategoryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security attributes belonging to the category.
     */
    public SecurityCategoryCgBuilder securityAttributes(Consumer<SecurityAttributeCgBuilder> selection) {
        return $_field("securityAttributes", new SecurityAttributeCgBuilder(), selection);
    }

    /**
     * Security attributes belonging to the category.
     */
    public SecurityCategoryCgBuilder securityAttributes(SecurityAttributeCgBuilder selection) {
        return $_field("securityAttributes", selection);
    }

    /**
     * Security attributes belonging to the category.
     */
    public SecurityCategoryCgBuilder securityAttributes(Consumer<SecurityAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityAttributes", new SecurityAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Security attributes belonging to the category.
     */
    public SecurityCategoryCgBuilder securityAttributes(SecurityAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Template type for predefined categories.
     */
    public SecurityCategoryCgBuilder templateType() {
        return $_field("templateType");
    }

    /**
     * Template type for predefined categories.
     */
    public SecurityCategoryCgBuilder templateType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("templateType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
