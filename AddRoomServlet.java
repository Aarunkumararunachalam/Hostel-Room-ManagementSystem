package com.hostel.servlet;

import com.hostel.dao.RoomDAO;
import com.hostel.model.Room;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * AddRoomServlet.java
 * -------------------------------------------------
 * Handles POST requests to add a new hostel room.
 * URL mapping: /AddRoom
 *
 * Flow:
 *   1. Read form parameters from the request.
 *   2. Validate basic inputs.
 *   3. Create a Room object and call DAO.
 *   4. Redirect with a success/error message.
 * -------------------------------------------------
 */
@WebServlet("/AddRoom")
public class AddRoomServlet extends HttpServlet {

    private final RoomDAO dao = new RoomDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ---- Step 1: Read form parameters ----
        String roomNumber   = request.getParameter("roomNumber").trim();
        String roomType     = request.getParameter("roomType").trim();
        String capacityStr  = request.getParameter("capacity").trim();
        String occupiedStr  = request.getParameter("occupiedBeds").trim();
        String status       = request.getParameter("status").trim();

        // ---- Step 2: Basic server-side validation ----
        if (roomNumber.isEmpty() || roomType.isEmpty() || capacityStr.isEmpty()) {
            response.sendRedirect("index.html?msg=error_empty&action=add");
            return;
        }

        int capacity, occupiedBeds;
        try {
            capacity     = Integer.parseInt(capacityStr);
            occupiedBeds = occupiedStr.isEmpty() ? 0 : Integer.parseInt(occupiedStr);
        } catch (NumberFormatException e) {
            response.sendRedirect("index.html?msg=error_numeric&action=add");
            return;
        }

        // Occupied beds cannot exceed capacity
        if (occupiedBeds > capacity) {
            response.sendRedirect("index.html?msg=error_overflow&action=add");
            return;
        }

        // Auto-compute status if not explicitly set
        if (status == null || status.isEmpty()) {
            status = (occupiedBeds >= capacity) ? "Full" : "Available";
        }

        // ---- Step 3: Build Room object and persist ----
        Room room = new Room(0, roomNumber, roomType, capacity, occupiedBeds, status);
        boolean success = dao.addRoom(room);

        // ---- Step 4: Redirect with result message ----
        if (success) {
            response.sendRedirect("ViewRooms?msg=add_success");
        } else {
            response.sendRedirect("index.html?msg=add_error&action=add");
        }
    }
}
