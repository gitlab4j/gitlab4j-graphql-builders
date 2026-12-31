package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommitReferencesCgBuilder extends CgTypeBuilder<CommitReferencesCgBuilder> {

    public CommitReferencesCgBuilder() {
        super("CommitReferences");
    }

    /**
     * Get branch names containing a given commit.
     */
    public CommitReferencesCgBuilder containingBranches(Consumer<CommitParentNamesCgBuilder> selection) {
        return $_field("containingBranches", new CommitParentNamesCgBuilder(), selection);
    }

    /**
     * Get branch names containing a given commit.
     */
    public CommitReferencesCgBuilder containingBranches(CommitParentNamesCgBuilder selection) {
        return $_field("containingBranches", selection);
    }

    /**
     * Get branch names containing a given commit.
     */
    public CommitReferencesCgBuilder containingBranches(Consumer<CommitParentNamesCgBuilder> selection, Consumer<ContainingBranchesArgs> options) {
        return $_field("containingBranches", new CommitParentNamesCgBuilder(), selection, new ContainingBranchesArgs(), options);
    }

    /**
     * Get branch names containing a given commit.
     */
    public CommitReferencesCgBuilder containingBranches(CommitParentNamesCgBuilder selection, Consumer<ContainingBranchesArgs> options) {
        return $_field("containingBranches", selection, new ContainingBranchesArgs(), options);
    }

    /**
     * Get tag names containing a given commit.
     */
    public CommitReferencesCgBuilder containingTags(Consumer<CommitParentNamesCgBuilder> selection) {
        return $_field("containingTags", new CommitParentNamesCgBuilder(), selection);
    }

    /**
     * Get tag names containing a given commit.
     */
    public CommitReferencesCgBuilder containingTags(CommitParentNamesCgBuilder selection) {
        return $_field("containingTags", selection);
    }

    /**
     * Get tag names containing a given commit.
     */
    public CommitReferencesCgBuilder containingTags(Consumer<CommitParentNamesCgBuilder> selection, Consumer<ContainingTagsArgs> options) {
        return $_field("containingTags", new CommitParentNamesCgBuilder(), selection, new ContainingTagsArgs(), options);
    }

    /**
     * Get tag names containing a given commit.
     */
    public CommitReferencesCgBuilder containingTags(CommitParentNamesCgBuilder selection, Consumer<ContainingTagsArgs> options) {
        return $_field("containingTags", selection, new ContainingTagsArgs(), options);
    }

    /**
     * Get branch names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingBranches(Consumer<CommitParentNamesCgBuilder> selection) {
        return $_field("tippingBranches", new CommitParentNamesCgBuilder(), selection);
    }

    /**
     * Get branch names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingBranches(CommitParentNamesCgBuilder selection) {
        return $_field("tippingBranches", selection);
    }

    /**
     * Get branch names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingBranches(Consumer<CommitParentNamesCgBuilder> selection, Consumer<TippingBranchesArgs> options) {
        return $_field("tippingBranches", new CommitParentNamesCgBuilder(), selection, new TippingBranchesArgs(), options);
    }

    /**
     * Get branch names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingBranches(CommitParentNamesCgBuilder selection, Consumer<TippingBranchesArgs> options) {
        return $_field("tippingBranches", selection, new TippingBranchesArgs(), options);
    }

    /**
     * Get tag names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingTags(Consumer<CommitParentNamesCgBuilder> selection) {
        return $_field("tippingTags", new CommitParentNamesCgBuilder(), selection);
    }

    /**
     * Get tag names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingTags(CommitParentNamesCgBuilder selection) {
        return $_field("tippingTags", selection);
    }

    /**
     * Get tag names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingTags(Consumer<CommitParentNamesCgBuilder> selection, Consumer<TippingTagsArgs> options) {
        return $_field("tippingTags", new CommitParentNamesCgBuilder(), selection, new TippingTagsArgs(), options);
    }

    /**
     * Get tag names tipping at a given commit.
     */
    public CommitReferencesCgBuilder tippingTags(CommitParentNamesCgBuilder selection, Consumer<TippingTagsArgs> options) {
        return $_field("tippingTags", selection, new TippingTagsArgs(), options);
    }

    /**
     * Arguments of <code>containingBranches</code>. The required ones are always parameters of the method.
     */
    public static class ContainingBranchesArgs extends CgFieldBuilder<ContainingBranchesArgs> {

        public ContainingBranchesArgs $_addAllArgs() {
            $_arg("excludeTipped");
            $_arg("limit");
            return this;
        }

        /**
         * Exclude tipping refs. WARNING: This argument can be confusing, if there is a limit.<br>
         *           for example set the limit to 5 and in the 5 out a total of 25 refs there is 2 tipped refs,<br>
         *           then the method will only 3 refs, even though there is more.
         */
        public ContainingBranchesArgs excludeTipped() {
            return $_arg("excludeTipped");
        }

        /**
         * Exclude tipping refs. WARNING: This argument can be confusing, if there is a limit.<br>
         *           for example set the limit to 5 and in the 5 out a total of 25 refs there is 2 tipped refs,<br>
         *           then the method will only 3 refs, even though there is more.
         */
        public ContainingBranchesArgs excludeTipped(Consumer<CgArgBuilder> options) {
            return $_arg("excludeTipped", options);
        }

        /**
         * Number of ref names to return.
         */
        public ContainingBranchesArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of ref names to return.
         */
        public ContainingBranchesArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>containingTags</code>. The required ones are always parameters of the method.
     */
    public static class ContainingTagsArgs extends CgFieldBuilder<ContainingTagsArgs> {

        public ContainingTagsArgs $_addAllArgs() {
            $_arg("excludeTipped");
            $_arg("limit");
            return this;
        }

        /**
         * Exclude tipping refs. WARNING: This argument can be confusing, if there is a limit.<br>
         *           for example set the limit to 5 and in the 5 out a total of 25 refs there is 2 tipped refs,<br>
         *           then the method will only 3 refs, even though there is more.
         */
        public ContainingTagsArgs excludeTipped() {
            return $_arg("excludeTipped");
        }

        /**
         * Exclude tipping refs. WARNING: This argument can be confusing, if there is a limit.<br>
         *           for example set the limit to 5 and in the 5 out a total of 25 refs there is 2 tipped refs,<br>
         *           then the method will only 3 refs, even though there is more.
         */
        public ContainingTagsArgs excludeTipped(Consumer<CgArgBuilder> options) {
            return $_arg("excludeTipped", options);
        }

        /**
         * Number of ref names to return.
         */
        public ContainingTagsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of ref names to return.
         */
        public ContainingTagsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>tippingBranches</code>. The required ones are always parameters of the method.
     */
    public static class TippingBranchesArgs extends CgFieldBuilder<TippingBranchesArgs> {

        public TippingBranchesArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Number of ref names to return.
         */
        public TippingBranchesArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of ref names to return.
         */
        public TippingBranchesArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }

    /**
     * Arguments of <code>tippingTags</code>. The required ones are always parameters of the method.
     */
    public static class TippingTagsArgs extends CgFieldBuilder<TippingTagsArgs> {

        public TippingTagsArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Number of ref names to return.
         */
        public TippingTagsArgs limit() {
            return $_arg("limit");
        }

        /**
         * Number of ref names to return.
         */
        public TippingTagsArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
