package com.college.crm.controller;

import com.college.crm.dao.ProductDao;
import com.college.crm.model.Product;
import com.college.crm.util.ValidationUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends BaseServlet {

    private final ProductDao dao = new ProductDao();

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse p) throws ServletException, IOException {
        try {
            String a = r.getParameter("action");
            if ("delete".equals(a)) {
                dao.delete(id(r));
                flash(r, "success", "Product deleted.");
                go(p, "products");
                return;
            }
            r.setAttribute("products", dao.all(r.getParameter("search")));
            if ("edit".equals(a)) {
                r.setAttribute("editProduct", dao.find(id(r)));
            }
            r.getRequestDispatcher("/products.jsp").forward(r, p);
        } catch (Exception e) {
            flash(r, "danger", "Product cannot be deleted because sales may exist.");
            go(p, "products");
        }
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse p) throws IOException {
        try {
            Product x = new Product();
            if (!ValidationUtil.blank(r.getParameter("id"))) {
                x.setProductId(Integer.parseInt(r.getParameter("id")));
            }
            x.setProductName(r.getParameter("productName").trim());
            x.setCategory(r.getParameter("category").trim());
            x.setPrice(ValidationUtil.nonNegativeMoney(r.getParameter("price")));
            x.setStockQuantity(Integer.parseInt(r.getParameter("stock")));
            
            dao.save(x);
            flash(r, "success", "Product saved successfully.");
        } catch (Exception e) {
            flash(r, "danger", e.getMessage());
        }
        go(p, "products");
    }
}
