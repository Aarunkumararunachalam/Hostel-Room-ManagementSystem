package com.hostel.servlet;

import com.hostel.dao.RoomDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * DeleteRoomServlet.java
 * -------------------------------------------------
 * Handles GET requests to delete a hostel room.
 * URL mapping: /DeleteRoom?id=X
 *
 * Flow:
 *   1. Read the 'id' query parameter.
 *   2. Validate it is a valid integer.
 *   3. Call DAO to delete from the database.
 *   4. Redirect to ViewRooms with a status message.
 * -------------------------------------------------
 */
@WebServlet("/DeleteRoom")
public class DeleteRoomServlet extends HttpServlet {

    private final RoomDAO dao = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ---- Step 1: Read the room ID from query string ----
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            // No ID provided — go back to the list
            response.sendRedirect("ViewRooms");
            return;
        }

        // ---- Step 2: Parse and validate the ID ----
        int roomId;
        try {
            roomId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.sendRedirect("ViewRooms?msg=delete_error");
            return;
        }

        // ---- Step 3: Delete via DAO ----
        boolean success = dao.deleteRoom(roomId);

        // ---- Step 4: Redirect with appropriate message ----
        if (success) {
            response.sendRedirect("ViewRooms?msg=delete_success");
        } else {
            response.sendRedirect("ViewRooms?msg=delete_error");
        }
    }
}
