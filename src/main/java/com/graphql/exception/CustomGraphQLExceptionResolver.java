package com.graphql.exception;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.execution.DataFetcherExceptionResolver;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;

@Slf4j
@Component
public class CustomGraphQLExceptionResolver implements DataFetcherExceptionResolver {

   /* @Override
    public Mono<List<GraphQLError>> resolveException(Throwable ex, DataFetchingEnvironment env) {
        log.error("GraphQL Error: {}", ex.getMessage(), ex);
        // Build a clean GraphQL error with only the message
        return Mono.just(
                Collections.singletonList(GraphqlErrorBuilder.newError()
                        .message(ex.getMessage())
                        .build())
        );
    }*/

    @Override
    public Mono<List<GraphQLError>> resolveException(Throwable ex, DataFetchingEnvironment env) {
        log.error("GraphQL Error: {}", ex.getMessage(), ex);

        // Build your error manually to avoid extra metadata
        GraphQLError error = GraphqlErrorBuilder.newError()
                .message(ex.getMessage())
                .build();

        // Return a List containing just one error
        return Mono.just(List.of(error));
    }
}