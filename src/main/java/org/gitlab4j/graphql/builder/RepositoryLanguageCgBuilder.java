package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RepositoryLanguageCgBuilder extends CgTypeBuilder<RepositoryLanguageCgBuilder> {

    public RepositoryLanguageCgBuilder() {
        super("RepositoryLanguage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RepositoryLanguageCgBuilder $_addAllFields() {
        $_field("color");
        $_field("name");
        $_field("share");
        return this;
    }

    /**
     * Color to visualize the repository language.
     */
    public RepositoryLanguageCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color to visualize the repository language.
     */
    public RepositoryLanguageCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the repository language.
     */
    public RepositoryLanguageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the repository language.
     */
    public RepositoryLanguageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Percentage of the repository's languages.
     */
    public RepositoryLanguageCgBuilder share() {
        return $_field("share");
    }

    /**
     * Percentage of the repository's languages.
     */
    public RepositoryLanguageCgBuilder share(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("share", new CgFieldBuilder.WithoutArgs(), options);
    }
}
