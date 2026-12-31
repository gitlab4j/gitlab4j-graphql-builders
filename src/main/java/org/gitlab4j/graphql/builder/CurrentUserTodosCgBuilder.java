package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CurrentUserTodosCgBuilder extends CgTypeBuilder<CurrentUserTodosCgBuilder> {

    public CurrentUserTodosCgBuilder() {
        super("CurrentUserTodos");
    }

    /**
     * To-do items for the current user.
     */
    public CurrentUserTodosCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public CurrentUserTodosCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public CurrentUserTodosCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public CurrentUserTodosCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    public CurrentUserTodosCgBuilder $_onBoardEpic(Consumer<BoardEpicCgBuilder> selection) {
        return $_on(new BoardEpicCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onBoardEpic(BoardEpicCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onEpicIssue(Consumer<EpicIssueCgBuilder> selection) {
        return $_on(new EpicIssueCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onEpicIssue(EpicIssueCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public CurrentUserTodosCgBuilder $_onWorkItemWidgetCurrentUserTodos(Consumer<WorkItemWidgetCurrentUserTodosCgBuilder> selection) {
        return $_on(new WorkItemWidgetCurrentUserTodosCgBuilder(), selection);
    }

    public CurrentUserTodosCgBuilder $_onWorkItemWidgetCurrentUserTodos(WorkItemWidgetCurrentUserTodosCgBuilder selection) {
        return $_on(selection);
    }

    /**
     * Arguments of <code>currentUserTodos</code>. The required ones are always parameters of the method.
     */
    public static class CurrentUserTodosArgs extends CgFieldBuilder<CurrentUserTodosArgs> {

        public CurrentUserTodosArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("state");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }
    }
}
