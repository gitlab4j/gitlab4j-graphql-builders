package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a todos widget
 */
public class WorkItemWidgetCurrentUserTodosCgBuilder extends CgTypeBuilder<WorkItemWidgetCurrentUserTodosCgBuilder> {

    public WorkItemWidgetCurrentUserTodosCgBuilder() {
        super("WorkItemWidgetCurrentUserTodos");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * To-do items for the current user.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCurrentUserTodosCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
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
