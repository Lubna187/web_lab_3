package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * The single entry point (the "C" in MVC). It only decides who handles the request:
 * with coordinates -> AreaCheckServlet, without them -> index.jsp.
 */
public class ControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (hasPointData(req)) {
            // the variant requires POST for point checks
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "Use POST");
            return;
        }
        showForm(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if (hasPointData(req)) {
            // AreaCheckServlet has no URL, so it can only be reached by its name
            getServletContext().getNamedDispatcher("AreaCheckServlet").forward(req, resp);
        } else {
            showForm(req, resp);
        }
    }

    private boolean hasPointData(HttpServletRequest req) {
        return req.getParameter("x") != null
                || req.getParameter("y") != null
                || req.getParameter("r") != null;
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/index.jsp").forward(req, resp);
    }
}
