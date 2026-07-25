package com.hostel.servlet;

import com.hostel.dao.RoomDAO;
import com.hostel.model.Room;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.*;

/**
 * EditRoomServlet.java
 * -------------------------------------------------
 * Handles GET and POST requests for editing a room.
 *
 * GET  /EditRoom?id=X  → Render the pre-filled form.
 * POST /EditRoom       → Process the update submission.
 *
 * Flow (GET):
 *   1. Read id param.
 *   2. Fetch room by ID from database.
 *   3. Render an HTML form pre-filled with room data.
 *
 * Flow (POST):
 *   1. Read updated form parameters.
 *   2. Validate inputs.
 *   3. Update room via DAO.
 *   4. Redirect with success/error message.
 * -------------------------------------------------
 */
@WebServlet("/EditRoom")
public class EditRoomServlet extends HttpServlet {

    private final RoomDAO dao = new RoomDAO();

    // ============================================================
    // GET — Show pre-filled edit form
    // ============================================================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect("ViewRooms");
            return;
        }

        int roomId;
        try {
            roomId = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.sendRedirect("ViewRooms");
            return;
        }

        // Fetch room from DB
        Room room = dao.getRoomById(roomId);
        if (room == null) {
            response.sendRedirect("ViewRooms?msg=not_found");
            return;
        }

        // Render edit form
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("  <title>Edit Room - Hostel Room Management System</title>");
        out.println("  <link rel='stylesheet' href='style.css'>");
        out.println("</head>");
        out.println("<body>");

        // Header
        out.println("<div class='header'>");
        out.println("  <h1>🏨 Hostel Room Management System</h1>");
        out.println("  <p class='subtitle'>Manage all hostel rooms efficiently</p>");
        out.println("</div>");

        // Navigation
        out.println("<div class='nav'>");
        out.println("  <a href='index.html?action=add' class='btn btn-primary'>➕ Add Room</a>");
        out.println("  <a href='ViewRooms'             class='btn btn-secondary'>📋 View Rooms</a>");
        out.println("</div>");

        // Edit form
        out.println("<div class='container'>");
        out.println("  <h2 class='section-title'>✏️ Edit Room — #" + escapeHtml(room.getRoomNumber()) + "</h2>");
        out.println("  <form action='EditRoom' method='POST' class='room-form' onsubmit='return validateForm()'>");
        out.println("    <input type='hidden' name='roomId' value='" + room.getRoomId() + "'>");

        out.println("    <div class='form-group'>");
        out.println("      <label for='roomNumber'>Room Number <span class='req'>*</span></label>");
        out.println("      <input type='text' id='roomNumber' name='roomNumber' required maxlength='10'");
        out.println("             placeholder='e.g. 101' value='" + escapeHtml(room.getRoomNumber()) + "'>");
        out.println("    </div>");

        out.println("    <div class='form-group'>");
        out.println("      <label for='roomType'>Room Type <span class='req'>*</span></label>");
        out.println("      <select id='roomType' name='roomType' required>");
        String[] types = {"Single", "Double", "Triple", "Dormitory"};
        for (String type : types) {
            String sel = type.equalsIgnoreCase(room.getRoomType()) ? " selected" : "";
            out.println("        <option value='" + type + "'" + sel + ">" + type + "</option>");
        }
        out.println("      </select>");
        out.println("    </div>");

        out.println("    <div class='form-group'>");
        out.println("      <label for='capacity'>Capacity (beds) <span class='req'>*</span></label>");
        out.println("      <input type='number' id='capacity' name='capacity' required min='1' max='20'");
        out.println("             placeholder='e.g. 2' value='" + room.getCapacity() + "'>");
        out.println("    </div>");

        out.println("    <div class='form-group'>");
        out.println("      <label for='occupiedBeds'>Occupied Beds</label>");
        out.println("      <input type='number' id='occupiedBeds' name='occupiedBeds' min='0' max='20'");
        out.println("             placeholder='e.g. 1' value='" + room.getOccupiedBeds() + "'>");
        out.println("    </div>");

        out.println("    <div class='form-group'>");
        out.println("      <label for='status'>Status <span class='req'>*</span></label>");
        out.println("      <select id='status' name='status' required>");
        String[] statuses = {"Available", "Full"};
        for (String s : statuses) {
            String sel = s.equalsIgnoreCase(room.getStatus()) ? " selected" : "";
            out.println("        <option value='" + s + "'" + sel + ">" + s + "</option>");
        }
        out.println("      </select>");
        out.println("    </div>");

        out.println("    <div class='form-actions'>");
        out.println("      <button type='submit' class='btn btn-success'>💾 Update Room</button>");
        out.println("      <a href='ViewRooms' class='btn btn-secondary'>Cancel</a>");
        out.println("    </div>");

        out.println("  </form>");
        out.println("</div>");

        // Footer + JS validation
        out.println("<div class='footer'><p>&copy; 2024 Hostel Room Management System</p></div>");
        out.println("<script>");
        out.println("function validateForm() {");
        out.println("  var cap = parseInt(document.getElementById('capacity').value);");
        out.println("  var occ = parseInt(document.getElementById('occupiedBeds').value) || 0;");
        out.println("  if (occ > cap) {");
        out.println("    alert('Occupied beds cannot exceed the room capacity.');");
        out.println("    return false;");
        out.println("  }");
        out.println("  return true;");
        out.println("}");
        out.println("</script>");
        out.println("</body>");
        out.println("</html>");
    }

    // ============================================================
    // POST — Process the update form submission
    // ============================================================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ---- Read form parameters ----
        String idParam      = request.getParameter("roomId");
        String roomNumber   = request.getParameter("roomNumber").trim();
        String roomType     = request.getParameter("roomType").trim();
        String capacityStr  = request.getParameter("capacity").trim();
        String occupiedStr  = request.getParameter("occupiedBeds").trim();
        String status       = request.getParameter("status").trim();

        // ---- Validate ----
        if (roomNumber.isEmpty() || roomType.isEmpty() || capacityStr.isEmpty()) {
            response.sendRedirect("ViewRooms?msg=error_empty");
            return;
        }

        int roomId, capacity, occupiedBeds;
        try {
            roomId       = Integer.parseInt(idParam);
            capacity     = Integer.parseInt(capacityStr);
            occupiedBeds = occupiedStr.isEmpty() ? 0 : Integer.parseInt(occupiedStr);
        } catch (NumberFormatException e) {
            response.sendRedirect("ViewRooms?msg=error_numeric");
            return;
        }

        if (occupiedBeds > capacity) {
            response.sendRedirect("ViewRooms?msg=error_overflow");
            return;
        }

        // ---- Update via DAO ----
        Room room = new Room(roomId, roomNumber, roomType, capacity, occupiedBeds, status);
        boolean success = dao.updateRoom(room);

        if (success) {
            response.sendRedirect("ViewRooms?msg=update_success");
        } else {
            response.sendRedirect("ViewRooms?msg=update_error");
        }
    }

    /** Simple HTML escaping to prevent XSS. */
    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
