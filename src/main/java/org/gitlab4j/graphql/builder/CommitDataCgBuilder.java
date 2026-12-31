package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommitDataCgBuilder extends CgTypeBuilder<CommitDataCgBuilder> {

    public CommitDataCgBuilder() {
        super("CommitData");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommitDataCgBuilder $_addAllFields() {
        $_field("ageMapClass");
        $_field("authorAvatar");
        $_field("commitAuthorLink");
        $_field("commitLink");
        $_field("previousBlamePath");
        $_field("projectBlameLink");
        $_field("timeAgoTooltip");
        return this;
    }

    /**
     * CSS class for age of commit.
     */
    public CommitDataCgBuilder ageMapClass() {
        return $_field("ageMapClass");
    }

    /**
     * CSS class for age of commit.
     */
    public CommitDataCgBuilder ageMapClass(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ageMapClass", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to author avatar.
     */
    public CommitDataCgBuilder authorAvatar() {
        return $_field("authorAvatar");
    }

    /**
     * Link to author avatar.
     */
    public CommitDataCgBuilder authorAvatar(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorAvatar", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to the commit author.
     */
    public CommitDataCgBuilder commitAuthorLink() {
        return $_field("commitAuthorLink");
    }

    /**
     * Link to the commit author.
     */
    public CommitDataCgBuilder commitAuthorLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitAuthorLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to the commit.
     */
    public CommitDataCgBuilder commitLink() {
        return $_field("commitLink");
    }

    /**
     * Link to the commit.
     */
    public CommitDataCgBuilder commitLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to blame prior to the change.
     */
    public CommitDataCgBuilder previousBlamePath() {
        return $_field("previousBlamePath");
    }

    /**
     * Path to blame prior to the change.
     */
    public CommitDataCgBuilder previousBlamePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("previousBlamePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Link to blame prior to the change.
     */
    public CommitDataCgBuilder projectBlameLink() {
        return $_field("projectBlameLink");
    }

    /**
     * Link to blame prior to the change.
     */
    public CommitDataCgBuilder projectBlameLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectBlameLink", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of commit.
     */
    public CommitDataCgBuilder timeAgoTooltip() {
        return $_field("timeAgoTooltip");
    }

    /**
     * Time of commit.
     */
    public CommitDataCgBuilder timeAgoTooltip(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeAgoTooltip", new CgFieldBuilder.WithoutArgs(), options);
    }
}
