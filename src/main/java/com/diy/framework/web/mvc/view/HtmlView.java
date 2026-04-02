package com.diy.framework.web.mvc.view;

import com.diy.framework.web.Model;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class HtmlView implements View{
    private final String viewName;

    public HtmlView(String viewName) {
        this.viewName = viewName;
    }

    public void render(final Map<String, Object> model, final HttpServletRequest req, final HttpServletResponse res) throws IOException {
        String viewFile = readViewFile(req);
        res.setContentType("text/html;charset=utf-8");
        PrintWriter writer = res.getWriter();
        writer.print(viewFile);
    }

    private String readViewFile(final HttpServletRequest request) {
        StringBuilder content = new StringBuilder();
        String viewPath = request.getServletContext().getRealPath(viewName);
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(viewPath), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return content.toString();
    }
}

