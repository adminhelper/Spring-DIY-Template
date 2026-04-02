package com.diy.framework.web;

import com.diy.framework.web.mvc.view.JspView;
import com.diy.framework.web.mvc.view.View;

public class JspViewResolver implements ViewResolver {
    private static final String PREFIX = "/WEB-INF/views/";
    private static final String SUFFIX = ".jsp";

    @Override
    public View resolveViewName(String viewName) {
        return new JspView(PREFIX + viewName + SUFFIX);
    }
}
