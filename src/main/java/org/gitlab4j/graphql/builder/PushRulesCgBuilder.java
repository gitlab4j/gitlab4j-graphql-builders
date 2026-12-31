package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents rules that commit pushes must follow.
 */
public class PushRulesCgBuilder extends CgTypeBuilder<PushRulesCgBuilder> {

    public PushRulesCgBuilder() {
        super("PushRules");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushRulesCgBuilder $_addAllFields() {
        $_field("authorEmailRegex");
        $_field("branchNameRegex");
        $_field("commitCommitterCheck");
        $_field("commitCommitterNameCheck");
        $_field("commitMessageNegativeRegex");
        $_field("commitMessageRegex");
        $_field("denyDeleteTag");
        $_field("fileNameRegex");
        $_field("maxFileSize");
        $_field("memberCheck");
        $_field("preventSecrets");
        $_field("rejectNonDcoCommits");
        $_field("rejectUnsignedCommits");
        return this;
    }

    /**
     * All commit author emails must match the regular expression.
     */
    public PushRulesCgBuilder authorEmailRegex() {
        return $_field("authorEmailRegex");
    }

    /**
     * All commit author emails must match the regular expression.
     */
    public PushRulesCgBuilder authorEmailRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("authorEmailRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All branch names must match the regular expression.
     */
    public PushRulesCgBuilder branchNameRegex() {
        return $_field("branchNameRegex");
    }

    /**
     * All branch names must match the regular expression.
     */
    public PushRulesCgBuilder branchNameRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branchNameRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Only allow commits where the committer email matches a verified GitLab user email.
     */
    public PushRulesCgBuilder commitCommitterCheck() {
        return $_field("commitCommitterCheck");
    }

    /**
     * Only allow commits where the committer email matches a verified GitLab user email.
     */
    public PushRulesCgBuilder commitCommitterCheck(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitCommitterCheck", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Only allow commits where the author name matches the GitLab user name.
     */
    public PushRulesCgBuilder commitCommitterNameCheck() {
        return $_field("commitCommitterNameCheck");
    }

    /**
     * Only allow commits where the author name matches the GitLab user name.
     */
    public PushRulesCgBuilder commitCommitterNameCheck(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitCommitterNameCheck", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * No commit message is allowed to match the regular expression.
     */
    public PushRulesCgBuilder commitMessageNegativeRegex() {
        return $_field("commitMessageNegativeRegex");
    }

    /**
     * No commit message is allowed to match the regular expression.
     */
    public PushRulesCgBuilder commitMessageNegativeRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitMessageNegativeRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commit messages must match the regular expression.
     */
    public PushRulesCgBuilder commitMessageRegex() {
        return $_field("commitMessageRegex");
    }

    /**
     * All commit messages must match the regular expression.
     */
    public PushRulesCgBuilder commitMessageRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitMessageRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deny deleting a tag with `git push`.
     */
    public PushRulesCgBuilder denyDeleteTag() {
        return $_field("denyDeleteTag");
    }

    /**
     * Deny deleting a tag with `git push`.
     */
    public PushRulesCgBuilder denyDeleteTag(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("denyDeleteTag", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All committed filenames must not match the regular expression.
     */
    public PushRulesCgBuilder fileNameRegex() {
        return $_field("fileNameRegex");
    }

    /**
     * All committed filenames must not match the regular expression.
     */
    public PushRulesCgBuilder fileNameRegex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fileNameRegex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maximum file size (MB).
     */
    public PushRulesCgBuilder maxFileSize() {
        return $_field("maxFileSize");
    }

    /**
     * Maximum file size (MB).
     */
    public PushRulesCgBuilder maxFileSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("maxFileSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Restrict commits by author (email) to existing GitLab users.
     */
    public PushRulesCgBuilder memberCheck() {
        return $_field("memberCheck");
    }

    /**
     * Restrict commits by author (email) to existing GitLab users.
     */
    public PushRulesCgBuilder memberCheck(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberCheck", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab rejects any files that are likely to contain secrets.
     */
    public PushRulesCgBuilder preventSecrets() {
        return $_field("preventSecrets");
    }

    /**
     * GitLab rejects any files that are likely to contain secrets.
     */
    public PushRulesCgBuilder preventSecrets(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preventSecrets", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reject commit when it is not DCO certified.
     */
    public PushRulesCgBuilder rejectNonDcoCommits() {
        return $_field("rejectNonDcoCommits");
    }

    /**
     * Reject commit when it is not DCO certified.
     */
    public PushRulesCgBuilder rejectNonDcoCommits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rejectNonDcoCommits", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reject commit when it is not signed through GPG.
     */
    public PushRulesCgBuilder rejectUnsignedCommits() {
        return $_field("rejectUnsignedCommits");
    }

    /**
     * Reject commit when it is not signed through GPG.
     */
    public PushRulesCgBuilder rejectUnsignedCommits(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rejectUnsignedCommits", new CgFieldBuilder.WithoutArgs(), options);
    }
}
