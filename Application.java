package main.java;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.net.URL;
import java.net.HttpURLConnection;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import main.java.domain.model.Post;


// Dependências (Maven):
// https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-annotations/2.19.2
// https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-core/2.19.2
// https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind/2.19.2

public class Application {
    ObjectMapper mapper = new ObjectMapper();

    // Serializa objeto em JSON String
    public String writeObjectAsStringJson(Object object) throws JsonProcessingException {
        return mapper.writeValueAsString(object);
    }

    // GET -> Busca post por ID
    public Post fetchPost(Integer id) throws IOException {
        URL url = URI.create("https://jsonplaceholder.typicode.com/posts/" + id).toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        try (var in = con.getInputStream()) {
            return mapper.readValue(in, Post.class);
        } finally {
            con.disconnect();
        }
    }

    // POST -> Cria novo post
    public int createPost(Post post) throws IOException {
        URL url = URI.create("https://jsonplaceholder.typicode.com/posts").toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setDoOutput(true);
        con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        try (OutputStream os = con.getOutputStream();
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"))) {
            writer.write(mapper.writeValueAsString(post));
            writer.flush();
        }

        con.connect();
        return con.getResponseCode();
    }

    // PUT -> Atualiza post existente
    public int updatePost(int postId, Post post) throws IOException {
        URL url = URI.create("https://jsonplaceholder.typicode.com/posts/" + postId).toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("PUT");
        con.setDoOutput(true);
        con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        try (OutputStream os = con.getOutputStream();
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"))) {
            writer.write(mapper.writeValueAsString(post));
            writer.flush();
        }

        con.connect();
        return con.getResponseCode();
    }

    // DELETE -> Remove post por ID
    public int deletePost(int postId) throws IOException {
        URL url = URI.create("https://jsonplaceholder.typicode.com/posts/" + postId).toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        con.connect();
        return con.getResponseCode();
    }

    public static void main(String[] args) throws IOException {
        Application app = new Application();

        // Buscar post (GET)
        Post post = app.fetchPost(10);
        System.out.println("Antes do update: " + app.writeObjectAsStringJson(post));

        // Atualizar post existente (PUT)
        Post postAtualizado = new Post(10, 999, "Título Atualizado", "Conteúdo atualizado com PUT");
        int statusCodeUpdate = app.updatePost(10, postAtualizado);
        System.out.println("Status do update: " + statusCodeUpdate);

        // Deletar post (DELETE)
        int statusCodeDelete = app.deletePost(10);
        System.out.println("Status do delete: " + statusCodeDelete);
    }
}
