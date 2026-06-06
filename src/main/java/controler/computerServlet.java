package controler;

import entity.computer;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import service.computerService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "computerServlet", value = {
        "/computer",
        "/computer/new",
        "/computer/insert",
        "/computer/edit",
        "/computer/update",
        "/computer/delete"
})
public class computerServlet extends HttpServlet {
    private computerService service = new computerService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        switch (path) {
            case "/computer":
                computerList(request, response);
                break;
            case "/computer/new":
                shownewForm(request, response);
                break;

            case "/computer/edit":
                showEditForm(request, response);
                break;
            case "/computer/delete":
                deleteComputer(request, response);
                break;

        }
    }

    private void deleteComputer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        service.deleteComputer(id);
        response.sendRedirect(request.getContextPath() + "/computer");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        computer computer = service.getFindById(id);
        request.setAttribute("computer", computer);
        request.getRequestDispatcher("/view/computerEdit.jsp").forward(request, response);
    }

    private void shownewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/view/computerAdd.jsp").forward(request, response);
    }

    private void computerList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<computer> computers = service.getComputerList();
        request.setAttribute("computers", computers);
        request.getRequestDispatcher("/view/computerList.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        switch (path) {
            case "/computer/insert":
                insertComputer(request, response);
                break;

            case "/computer/update":
                updateComputer(request, response);
                break;

        }
    }

    private void updateComputer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        computer computer = getcomputerFormForm(request);
        service.updateComputer(computer);
        response.sendRedirect(request.getContextPath() + "/computer");

    }

    private void insertComputer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        computer computer = getcomputerFormForm(request);
        service.insertComputer(computer);
        response.sendRedirect(request.getContextPath() + "/computer");
    }

    private computer getcomputerFormForm(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String brand = request.getParameter("brand");
        double price = Double.parseDouble(request.getParameter("price"));
        return new computer(id, name, brand, price);
    }
}