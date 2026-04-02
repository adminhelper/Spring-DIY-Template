package com.diy.app.servlet;

import com.diy.app.Lecture;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class LecturesServlet extends HttpServlet {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final Map<Long, Lecture> lectureRepository = new HashMap<>();
    private long sequence = 0;

    @Override
    public void init(final ServletConfig config) throws ServletException {
        System.out.println("LecturesServlet init called.");
        super.init(config);
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String urlPattern = req.getMethod();

        if (urlPattern.equals("GET"))
            doGet(req, resp);
        if (urlPattern.equals("POST"))
            doPost(req, resp);
        if (urlPattern.equals("PUT"))
            doPut(req, resp);
        if (urlPattern.equals("DELETE"))
            doDelete(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        final RequestDispatcher requestDispatcher = req.getRequestDispatcher("/lecture-list.jsp");
        final Collection<Lecture> lectures = lectureRepository.values();
        req.setAttribute("lectures", lectures);
        requestDispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Lecture lecture = readLecture(req);
        lecture.setId(sequence++);
        lectureRepository.put(lecture.getId(), lecture);
        resp.sendRedirect("/lectures");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getPathInfo().substring(1));
        Lecture lecture = readLecture(req);

        lecture.setId(id);
        lectureRepository.put(lecture.getId(), lecture);

        resp.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Long.parseLong(req.getPathInfo().substring(1));
        lectureRepository.remove(id);

        resp.setStatus(HttpServletResponse.SC_OK);
    }

    private Lecture readLecture(HttpServletRequest req) throws IOException {
        req.setCharacterEncoding("UTF-8");
        return objectMapper.readValue(req.getInputStream(), Lecture.class);
    }

}
