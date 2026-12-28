package web;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.util.concurrent.CopyOnWriteArrayList;


public class ResultsListener implements ServletContextListener {

    public static final String RESULTS = "results";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        // thread-safe: many requests use the list at the same time
        event.getServletContext().setAttribute(RESULTS, new CopyOnWriteArrayList<Result>());
    }
}
