package com.adyamishra.upsolverproject.client;

import com.adyamishra.upsolverproject.dto.leetcode.ContestDTO;
import com.adyamishra.upsolverproject.dto.leetcode.ContestQuestionDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Component
@AllArgsConstructor
public class LeetcodeClient {

    private static final String GRAPHQL_URL =
            "https://leetcode.com/graphql/";

    private final RestClient.Builder restClientBuilder;
    private final ObjectMapper objectMapper;

    public ContestDTO getLatestContest() {

       // System.out.println("INSIDE LEETCODE CLIENT");
        RestClient restClient = restClientBuilder.build();

        String query = """
                query contestV2HistoryContests($skip: Int!, $limit: Int!) {
                    contestV2HistoryContests(skip: $skip, limit: $limit) {
                        contests {
                            titleSlug
                            title
                            startTime
                            duration
                        }
                    }
                }
                """;

        Map<String, Object> variables = new HashMap<>();
        variables.put("limit", 1);
        variables.put("skip", 0);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operationName", "contestV2HistoryContests");
        requestBody.put("query", query);
        requestBody.put("variables", variables);


            String response = restClient.post()
                    .uri(GRAPHQL_URL)
                    .body(requestBody)
                    .retrieve()
                    .body(String.class);

            //System.out.println(response);




        try {

            JsonNode contestNode = objectMapper
                    .readTree(response)
                    .get("data")
                    .get("contestV2HistoryContests")
                    .get("contests")
                    .get(0);

           ContestDTO contestDTO = new ContestDTO();

            contestDTO.setTitle(
                    contestNode.get("title").asText()
            );

            contestDTO.setTitleSlug(
                    contestNode.get("titleSlug").asText()
            );

            contestDTO.setStartTime(
                    contestNode.get("startTime").asLong()
            );

            contestDTO.setDuration(
                    contestNode.get("duration").asInt()
            );

            return contestDTO;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to fetch latest contest",
                    e
            );
        }


    }

    public ArrayNode getQuestionsOfContest(ContestDTO contestDTO)
    {
        RestClient restClient = restClientBuilder.build();


        String query = """
                 query contestQuestionList($contestSlug: String!){
                  contestQuestionList(contestSlug: $contestSlug){
                  isAc
                  credit
                  titleSlug
                  titleCn
                  questionId
                  isContest
                  }
                 }
                """ ;
        Map<String, Object> variables = new HashMap<>();
        variables.put("contestSlug", contestDTO.getTitleSlug());

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operationName","contestQuestionList");
        requestBody.put("query",query);
        requestBody.put("variables",variables);

        String response = restClient.post()
                .uri(GRAPHQL_URL)
                .body(requestBody)
                .retrieve()
                .body(String.class);

       // System.out.println(response);

        /*Converting the repsonse of the questions list into a collectible of
        * type ContestQuestionDTO from the initial JsonNode*/
        try{
            ArrayNode questions = (ArrayNode) objectMapper
                    .readTree(response)
                    .get("data")
                    .get("contestQuestionList");

            return questions;
        }
        catch(Exception ex)
        {
            throw new RuntimeException("Failed to fetch the questions",ex);
        }
    }


    public ArrayNode questionDetailsContest(ContestDTO contestDTO, ContestQuestionDTO contestQuestionDTO)
    {
        /*This query allows to have additional details regarding the questions
        * {
              "operationName": "panelQuestionList",
              "query": "query panelQuestionList($currentQuestionSlug: String!, $categorySlug: String, $envId: String, $envType: String, $filters: QuestionListFilterInput) { panelQuestionList( currentQuestionSlug: $currentQuestionSlug categorySlug: $categorySlug envId: $envId envType: $envType filters: $filters ) { hasViewPermission panelName finishedLength totalLength questions { difficulty id paidOnly questionFrontendId status title titleSlug score questionNumber topicTags { name slug } } } }",
              "variables": {
                "envType": "contest-qd",
                "envId": "weekly-contest-506",
                "currentQuestionSlug": "check-good-integer"
              }
            }
        * */
        RestClient restClient = restClientBuilder.build();

        String query = """
                query panelQuestionList($currentQuestionSlug: String!, $categorySlug: String, $envId: String, $envType: String, $filters: QuestionListFilterInput) 
                { panelQuestionList( currentQuestionSlug: $currentQuestionSlug categorySlug: $categorySlug envId: $envId envType: $envType filters: $filters ) 
                { 
                hasViewPermission 
                panelName 
                finishedLength 
                totalLength 
                questions { 
                        difficulty 
                        id 
                        paidOnly 
                        questionFrontendId 
                        status 
                        title 
                        titleSlug 
                        score 
                        questionNumber 
                        topicTags { name slug } } } }
                """;
        Map<String, Object> variables = new HashMap<>();
        variables.put("envType", "contest-qd");
        variables.put("envId", contestDTO.getTitleSlug());
        variables.put("currentQuestionSlug", "check-good-integer");

        Map<String, Object> request = new HashMap<>();
        request.put("operationName","panelQuestionList");
        request.put("query",query);
        request.put("variables", variables);

//        System.out.println("Start of the request");
//        System.out.println(request);
//        System.out.println("End of te request");

        String response = restClient.post()
                .uri(GRAPHQL_URL)
                .body(request)
                .retrieve()
                .body(String.class);


        //This is a raw response
      //  System.out.println(response);
        // Changing the raw response
        try{
            ArrayNode questionDetails = (ArrayNode) objectMapper
                    .readTree(response)
                    .get("data")
                    .get("panelQuestionList")
                    .get("questions");

            return questionDetails;
        }
        catch (Exception ex)
        {
            throw new RuntimeException("Fucked up to fetch the response");
        }

    }

    public ArrayNode getRecentACQuestions()
    {
      /*this function the most recent submission of the profile*/
        RestClient restClient = restClientBuilder.build();
        /*
        * {
          "operationName": "recentAcSubmissions",
          "query": "query recentAcSubmissions($username: String!, $limit: Int!)
          * { recentAcSubmissionList(username: $username, limit: $limit)
          *  { id
          *    title
          *    titleSlug
          *    timestamp
          * }
          * }",
          "variables": {
            "username": "newbie_333",
            "limit": 15
          }
            }
            */
        String query = """
                query recentAcSubmissions($username: String!, $limit: Int!)
                           { recentAcSubmissionList(username: $username, limit: $limit)
                            { id
                              title
                              titleSlug
                              timestamp
                           }
                           }
                """;
        Map<String, Object> variables = new HashMap<>();
        variables.put("username","newbie_333");
        variables.put("limit",10);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("operationName","recentAcSubmissions");
        requestBody.put("query",query);
        requestBody.put("variables",variables);

        String response = restClient.post()
                .uri(GRAPHQL_URL)
                .body(requestBody)
                .retrieve()
                .body(String.class);

//        System.out.println("Printng the accepted list");
//        System.out.println(response);

        try{
            ArrayNode acQuestions = (ArrayNode) objectMapper
                    .readTree(response)
                    .get("data")
                    .get("recentAcSubmissionList");

            return acQuestions;
        }
        catch(Exception ex){
            throw new RuntimeException("Failed to fetch the recently accepted question slist");
        }


    }
}