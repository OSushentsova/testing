package ru.courses;

import java.util.*;

import lombok.*;
import org.apache.http.client.methods.*;
import org.apache.http.impl.client.*;
import org.apache.http.*;
import org.apache.http.util.EntityUtils;

@ToString
@EqualsAndHashCode
public class Student {

    @Getter @Setter
    private String name;
    private List<Integer> grades = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }

    @SneakyThrows
    public void addGrade(int grade) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpGet request = new HttpGet("http://localhost:5352/checkGrade?grade=" + grade);
        CloseableHttpResponse httpResponse = httpClient.execute(request);
        HttpEntity entity = httpResponse.getEntity();

        if (!Boolean.parseBoolean(EntityUtils.toString(entity))) {
            throw new IllegalArgumentException(grade + " is wrong grade");
        }

        grades.add(grade);
    }

    @SneakyThrows
    public int raiting() {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        int sum = grades.stream().mapToInt(x -> x).sum();
        HttpGet request = new HttpGet("http://localhost:5352/educ?sum=" + sum);
        CloseableHttpResponse httpResponse = httpClient.execute(request);
        HttpEntity entity = httpResponse.getEntity();
        return Integer.parseInt(EntityUtils.toString(entity));
    }
}