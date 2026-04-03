package com.diy.app.controller;

import com.diy.app.model.Lecture;
import com.diy.framework.web.Model;
import com.diy.framework.web.ModelAndView;
import com.diy.framework.web.controller.Controller;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class LectureController implements Controller {

    private  final Map<Long, Lecture> lectureRepository = new HashMap<>();
    private long sequence = 0;

    @Override
    public ModelAndView handleRequest(final HttpServletRequest request, final HttpServletResponse response) throws Exception {
        final Map<String, ?> params = parseParams(request);
        final String method = request.getMethod();

        if ("GET".equals(method)) {
            return doGet(request, response);
        } else if ("POST".equals(method)) {
            return doPost(params, response);
        } else if ("PUT".equals(method)) {
            return doPut(params, request);
        } else if ("DELETE".equals(method)) {
            return doDelete(request);
        }
        throw new RuntimeException("404 Not Found");
    }

    private ModelAndView doGet(final HttpServletRequest request, final HttpServletResponse response) {
        // 강의 목록 조회
        final Model model = new Model();
        model.addAttribute("lectures", lectureRepository.values());
        return new ModelAndView("lecture-list", model.getAttribute());
    }

    private ModelAndView doPost(final Map<String, ?> params, final HttpServletResponse response) {
        // 강의 등록
        Lecture lecture = new Lecture();
        lecture.setId(++sequence);
        lecture.setName((String) params.get("name"));
        lecture.setPrice(Long.parseLong(params.get("price").toString()));

        lectureRepository.put(lecture.getId(), lecture);
        return new ModelAndView("redirect:/lectures");
    }

    private ModelAndView doPut(final Map<String, ?> params, final HttpServletRequest request) {
        // 강의 수정
        Long id = parseId(request.getRequestURI());
        Lecture lecture = new Lecture();
        lecture.setId(id);
        lecture.setName((String) params.get("name"));
        lecture.setPrice(Long.parseLong(params.get("price").toString()));

        lectureRepository.put(id, lecture);
        return new ModelAndView("redirect:/lectures");
    }

    private ModelAndView doDelete(final HttpServletRequest request) {
        // 강의 삭제
        Long id = parseId(request.getRequestURI());
        lectureRepository.remove(id);
        return new ModelAndView("redirect:/lectures");
    }

    private Map<String, ?> parseParams(final HttpServletRequest req) throws IOException {
        if ("application/json".equals(req.getHeader("Content-Type"))) {
            final byte[] bodyBytes = req.getInputStream().readAllBytes();
            final String body = new String(bodyBytes, StandardCharsets.UTF_8);

            return new ObjectMapper().readValue(body, new TypeReference<Map<String, Object>>() {});
        } else {
            return req.getParameterMap();
        }
    }

    private Long parseId(final String uri) {
        String[] parts = uri.split("/");
        return Long.parseLong(parts[parts.length - 1]);
    }
}
