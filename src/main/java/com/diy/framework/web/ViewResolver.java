package com.diy.framework.web;

import com.diy.framework.web.mvc.view.View;

public interface ViewResolver {
    View resolveViewName(final String viewName);
}
