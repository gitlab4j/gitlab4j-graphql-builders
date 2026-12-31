package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerability severity override
 */
public class SeverityOverrideCgBuilder extends CgTypeBuilder<SeverityOverrideCgBuilder> {

    public SeverityOverrideCgBuilder() {
        super("SeverityOverride");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SeverityOverrideCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("newSeverity");
        $_field("originalSeverity");
        return this;
    }

    /**
     * User who changed the severity.
     */
    public SeverityOverrideCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who changed the severity.
     */
    public SeverityOverrideCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who changed the severity.
     */
    public SeverityOverrideCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who changed the severity.
     */
    public SeverityOverrideCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of severity change.
     */
    public SeverityOverrideCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Time of severity change.
     */
    public SeverityOverrideCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New severity of the vulnerability.
     */
    public SeverityOverrideCgBuilder newSeverity() {
        return $_field("newSeverity");
    }

    /**
     * New severity of the vulnerability.
     */
    public SeverityOverrideCgBuilder newSeverity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newSeverity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Original severity of the vulnerability.
     */
    public SeverityOverrideCgBuilder originalSeverity() {
        return $_field("originalSeverity");
    }

    /**
     * Original severity of the vulnerability.
     */
    public SeverityOverrideCgBuilder originalSeverity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("originalSeverity", new CgFieldBuilder.WithoutArgs(), options);
    }
}
