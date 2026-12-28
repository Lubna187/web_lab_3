package web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/** Validates the point, checks the area, stores the result and prepares the result page. */
public class AreaCheckServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        long start = System.nanoTime();
        try {
            // a click on the picture is not limited by the ranges of the text fields
            boolean fromGraph = "graph".equals(req.getParameter("source"));
            BigDecimal r = Validator.radius(req.getParameter("r"));
            BigDecimal limit = r.multiply(new BigDecimal("1.5")); // edge of the picture
            BigDecimal x = fromGraph
                    ? Validator.number("X", req.getParameter("x"), limit.negate(), limit)
                    : Validator.number("X", req.getParameter("x"), new BigDecimal("-5"), new BigDecimal("3"));
            BigDecimal y = fromGraph
                    ? Validator.number("Y", req.getParameter("y"), limit.negate(), limit)
                    : Validator.number("Y", req.getParameter("y"), new BigDecimal("-5"), new BigDecimal("5"));

            boolean hit = AreaChecker.isHit(x, y, r);
            Result result = new Result(x.toPlainString(), y.toPlainString(), r.toPlainString(),
                    hit, System.currentTimeMillis(), (System.nanoTime() - start) / 1000);

            // the list lives in the application (servlet) context, see ResultsListener
            List<Result> results = (List<Result>) getServletContext().getAttribute(ResultsListener.RESULTS);
            results.add(0, result);
            req.setAttribute("result", result);
        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            req.setAttribute("error", e.getMessage());
        }
        req.getRequestDispatcher("/WEB-INF/result.jsp").forward(req, resp);
    }
}
