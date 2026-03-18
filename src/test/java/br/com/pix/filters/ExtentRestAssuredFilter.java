package br.com.pix.filters;

import br.com.pix.support.ExtentLogger;
import br.com.pix.support.JsonUtils;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.util.Map;

public class ExtentRestAssuredFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        logRequest(requestSpec);

        try {
            Response response = ctx.next(requestSpec, responseSpec);
            logResponse(response);
            return response;
        } catch (Exception e) {
            ExtentLogger.info("Erro ao executar chamada HTTP: " + e.getMessage());
            throw e;
        }
    }

    private void logRequest(FilterableRequestSpecification requestSpec) {
        StringBuilder sb = new StringBuilder();

        sb.append("Method: ").append(requestSpec.getMethod()).append("\n");
        sb.append("URI: ").append(requestSpec.getURI()).append("\n");

        if (!requestSpec.getHeaders().asList().isEmpty()) {
            sb.append("\nHeaders:\n");
            requestSpec.getHeaders().asList()
                    .forEach(header -> sb.append(header.getName())
                            .append(": ")
                            .append(header.getValue())
                            .append("\n"));
        }

        Map<String, String> pathParams = requestSpec.getPathParams();
        if (!pathParams.isEmpty()) {
            sb.append("\nPath Params:\n");
            pathParams.forEach((k, v) -> sb.append(k).append(": ").append(v).append("\n"));
        }

        Map<String, String> queryParams = requestSpec.getQueryParams();
        if (!queryParams.isEmpty()) {
            sb.append("\nQuery Params:\n");
            queryParams.forEach((k, v) -> sb.append(k).append(": ").append(v).append("\n"));
        }

        ExtentLogger.textBlock("Detalhes da Request", sb.toString());

        Object body = requestSpec.getBody();
        if (body != null) {
            String rawBody = String.valueOf(body);
            String formattedBody = JsonUtils.isJson(rawBody) ? JsonUtils.prettyJson(rawBody) : rawBody;

            if (JsonUtils.isJson(rawBody)) {
                ExtentLogger.jsonBlock("Request Body", formattedBody);
            } else {
                ExtentLogger.textBlock("Request Body", formattedBody);
            }
        }
    }

    private void logResponse(Response response) {
        StringBuilder sb = new StringBuilder();

        sb.append("Status Code: ").append(response.getStatusCode()).append("\n");
        sb.append("Status Line: ").append(response.getStatusLine()).append("\n");
        sb.append("Time: ").append(response.getTime()).append(" ms\n");

        if (!response.getHeaders().asList().isEmpty()) {
            sb.append("\nHeaders:\n");
            response.getHeaders().asList()
                    .forEach(header -> sb.append(header.getName())
                            .append(": ")
                            .append(header.getValue())
                            .append("\n"));
        }

        ExtentLogger.textBlock("Detalhes da Response", sb.toString());

        String responseBody = response.getBody() == null ? "" : response.getBody().asString();
        if (!responseBody.isBlank()) {
            String formattedBody = JsonUtils.isJson(responseBody)
                    ? JsonUtils.prettyJson(responseBody)
                    : responseBody;

            if (JsonUtils.isJson(responseBody)) {
                ExtentLogger.jsonBlock("Response Body", formattedBody);
            } else {
                ExtentLogger.textBlock("Response Body", formattedBody);
            }
        }
    }
}