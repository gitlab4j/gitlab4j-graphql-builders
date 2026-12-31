package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an issuable resource link for incident issues
 */
public class IssuableResourceLinkCgBuilder extends CgTypeBuilder<IssuableResourceLinkCgBuilder> {

    public IssuableResourceLinkCgBuilder() {
        super("IssuableResourceLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssuableResourceLinkCgBuilder $_addAllFields() {
        $_field("id");
        $_field("link");
        $_field("linkText");
        $_field("linkType");
        return this;
    }

    /**
     * ID of the Issuable resource link.
     */
    public IssuableResourceLinkCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the Issuable resource link.
     */
    public IssuableResourceLinkCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident of the resource link.
     */
    public IssuableResourceLinkCgBuilder issue(Consumer<IssueCgBuilder> selection) {
        return $_field("issue", new IssueCgBuilder(), selection);
    }

    /**
     * Incident of the resource link.
     */
    public IssuableResourceLinkCgBuilder issue(IssueCgBuilder selection) {
        return $_field("issue", selection);
    }

    /**
     * Incident of the resource link.
     */
    public IssuableResourceLinkCgBuilder issue(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident of the resource link.
     */
    public IssuableResourceLinkCgBuilder issue(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issue", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web Link to the resource.
     */
    public IssuableResourceLinkCgBuilder link() {
        return $_field("link");
    }

    /**
     * Web Link to the resource.
     */
    public IssuableResourceLinkCgBuilder link(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("link", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional text for the link.
     */
    public IssuableResourceLinkCgBuilder linkText() {
        return $_field("linkText");
    }

    /**
     * Optional text for the link.
     */
    public IssuableResourceLinkCgBuilder linkText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the resource link.
     */
    public IssuableResourceLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * Type of the resource link.
     */
    public IssuableResourceLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
