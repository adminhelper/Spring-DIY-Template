package com.diy.framework.web;

import com.diy.app.controller.LectureController;
import com.diy.framework.web.controller.Controller;
import com.diy.framework.web.mvc.view.View;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DispatcherServlet extends HttpServlet {

    private final Map<String, Controller> controllerMap = new HashMap<>();
    private final ViewResolver viewResolver = new JspViewResolver();

    @Override
    public void init() throws ServletException {
        controllerMap.put("/lectures", new LectureController());
    }

    @Override
    protected void service(final HttpServletRequest req, final HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();

        String key = controllerMap.keySet().stream()
                .filter(uri::startsWith)
                .findFirst().orElse(null);

        Controller controller = controllerMap.get(key);

        if (controller == null) {
            req.getServletContext().getNamedDispatcher("jsp").forward(req, resp);
            return;
        }

        try {
            ModelAndView mav = controller.handleRequest(req, resp);
            render(mav, req, resp);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private void render(final ModelAndView mav, final HttpServletRequest req, final HttpServletResponse resp) throws Exception {
        final String viewName = mav.getViewName();

        if (viewName.startsWith("redirect:")) {
            resp.sendRedirect(viewName.substring("redirect:".length()));
            return;
        }

        final View view = viewResolver.resolveViewName(viewName);

        if (view == null) {
            throw new RuntimeException("View not found: " + viewName);
        }

        view.render(mav.getModel(), req, resp);
    }
}
