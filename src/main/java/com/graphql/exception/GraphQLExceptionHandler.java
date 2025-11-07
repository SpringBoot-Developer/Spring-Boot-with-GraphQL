package com.graphql.exception;

import com.graphql.controller.OrderController;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;

@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {
    private static final Logger logger = LoggerFactory.getLogger(GraphQLExceptionHandler.class);

    /*@Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        // Customize message and type
        if (ex instanceof ResourceNotFoundException) {
            return GraphqlErrorBuilder.newError(env)
                    .message(ex.getMessage())
                    .errorType(ErrorType.NOT_FOUND)
                    .build();
        }

        // fallback for any unhandled exception
        return GraphqlErrorBuilder.newError(env)
                .message("An unexpected error occurred: " + ex.getMessage())
                .errorType(ErrorType.INTERNAL_ERROR)
                .build();
    }*/

   /* @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        logger.error("GraphQL error: {}", ex.getMessage(), ex);
        // Return only the message (no extensions/classification)
        return GraphqlErrorBuilder.newError(env)
                .message(ex.getMessage())
                .build();
    }*/
}