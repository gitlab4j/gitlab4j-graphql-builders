package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.SelectedOperations;

/**
 * Selects the operations of a client.
 */
public class GitLabCg {

    private QueryCgBuilder query = new QueryCgBuilder();

    private MutationCgBuilder mutation = new MutationCgBuilder();

    public GitLabCg query(Consumer<QueryCgBuilder> selection) {
        selection.accept(this.query);
        return this;
    }

    public GitLabCg mutation(Consumer<MutationCgBuilder> selection) {
        selection.accept(this.mutation);
        return this;
    }

    public SelectedOperations build() {
        return new SelectedOperations(this.query.$_build(), this.mutation.$_build());
    }
}
