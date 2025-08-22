package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.util.Timeout;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
//        System.out.println("Hello world!");

        String url = "https://api.nasa.gov/planetary/apod?api_key=gkYGNvXCRqu6tSg7mjBaVubukAqUOQXinDxPk42J";



        String proxyApiUrl = "https://api.allorigins.win/raw?url=" + URLEncoder.encode(url);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(proxyApiUrl))
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .header("Accept", "application/json")
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            ObjectMapper mapper = new ObjectMapper();
            Answer answer = mapper.readValue(response.body(),Answer.class);
            request = HttpRequest.newBuilder()
                    .uri(URI.create(answer.url))
                    .GET()
                    .build();
            HttpResponse<byte[]> response1 = client.send(request, HttpResponse.BodyHandlers.ofByteArray());
            Path path = Paths.get("images/image.jpg");
            Files.write(path,response1.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    }
