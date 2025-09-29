package org.example;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.*;
import java.lang.reflect.Array;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        try {
//            JsonToObject();
//            ObjectToJson();
//            Json100toObject();
//              FileJsonToObject();
//                UrlJsonToObject();
//                  byteJsonToObject();
//                      UrlJsonArrayToObject();
//                        ichmaIchJson();
//                            JsonToXml();
                            XmlFileToJson();


//            Todo todo1 = ichmaIchJson();
//            System.out.println(todo1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

    private static void XmlFileToJson() throws IOException {
        File file = new File("src/main/resources/test.xml");
        XmlMapper xmlMapper = new XmlMapper();
        JsonNode jsonNode = xmlMapper.readTree(file);
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(jsonNode);
        System.out.println(json);
        }

    private static void JsonToXml() throws IOException {
        String json = """
                  {
                  "userId": 1,
                  "id": 1,
                  "title": "delectus aut autem",
                  "completed": false,
                  "address": {
                  "street": "delectus aut autem",
                  "city": "delectus aut autem"
                  }
                 }
                
                """;
        XmlMapper xmlMapper = new XmlMapper();
        OutputStream outputStream = new FileOutputStream("src/main/resources/test.xml");
        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode = mapper.readTree(json);
        xmlMapper.writeValue(outputStream,jsonNode);
    }

    private static Todo ichmaIchJson() throws JsonProcessingException {
        String json = """
                 {
                 "user_id": 1,
                 "id": 1,
                 "title": "delectus aut autem",
                 "completed": false,
                 "address" : {
                  "street": "delectus aut autem",
                   "city": "delectus aut autem"
                 }
                }
                """;
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(json, Todo.class);


    }

    private static void UrlJsonArrayToObject() throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/todos");
        ObjectMapper mapper = new ObjectMapper();
        Todo[] todos = mapper.readValue(url, Todo[].class);
        Arrays.stream(todos).forEach(System.out::println);
    }

    private static void byteJsonToObject() throws IOException {
        byte[] bytes = """
                {
                    "user_id": 1,
                    "id": 1,
                    "title": "delectus aut autem",
                    "completed": false
                }                     
                """.getBytes();
        ObjectMapper mapper = new ObjectMapper();
        Todo todo = mapper.readValue(bytes, Todo.class);
        System.out.println(todo);

    }

    private static void UrlJsonToObject() throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/todos/1");
        ObjectMapper mapper = new ObjectMapper();
        Todo todo = mapper.readValue(url, Todo.class);
        System.out.println(todo);
    }

    private static void FileJsonToObject() throws IOException {
        File file = new File("src/main/resources/package.json");
        ObjectMapper mapper = new ObjectMapper();
        Todo todo = mapper.readValue(file, Todo.class);
        System.out.println(todo);
    }

    private static void Json100toObject() throws JsonProcessingException {
        String jsonArray = """
                [
                  {
                    "user_id": 1,
                    "id": 1,
                    "title": "delectus aut autem",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 2,
                    "title": "quis ut nam facilis et officia qui",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 3,
                    "title": "fugiat veniam minus",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 4,
                    "title": "et porro tempora",
                    "completed": true
                  },
                  {
                    "user_id": 1,
                    "id": 5,
                    "title": "laboriosam mollitia et enim quasi adipisci quia provident illum",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 6,
                    "title": "qui ullam ratione quibusdam voluptatem quia omnis",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 7,
                    "title": "illo expedita consequatur quia in",
                    "completed": false
                  },
                  {
                    "user_id": 1,
                    "id": 8,
                    "title": "quo adipisci enim quam ut ab",
                    "completed": true
                  },
                  {
                    "user_id": 1,
                    "id": 9,
                    "title": "molestiae perspiciatis ipsa",
                    "completed": false
                  }
                ]
                """;
        ObjectMapper mapper = new ObjectMapper();
        List<Todo> todos = mapper.readValue(jsonArray, new TypeReference<List<Todo>>() {
        });
        for (Todo t : todos){
            System.out.printf("UserId: %d, Id: %d, Title: %s, Completed: %b%n",
                    t.getUserId(), t.getId(), t.getTitle(), t.isCompleted());        }


    }

    private static void ObjectToJson() throws JsonProcessingException {
                Todo t = Todo.builder()
                .id(1)
                .userId(1)
                .title("delectus aut autem")
                .completed(true)
                .build();
        ObjectMapper mapper = new ObjectMapper();
        String todoJson = mapper.writeValueAsString(t);
        System.out.println("Todo -> Json : " + todoJson);
    }

    private static void JsonToObject() throws JsonProcessingException {
        String todoJson = """
                {
                  "user_id": 1,
                  "id": 1,
                  "title": "delectus aut autem",
                  "completed": false
                }
                """;
        ObjectMapper mapper = new ObjectMapper();
        Todo todo = mapper.readValue(todoJson,Todo.class);
        System.out.println("Json -> Todo : " + todo);
    }
}