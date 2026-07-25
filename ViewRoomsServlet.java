package com.hostel.servlet;

import com.hostel.dao.RoomDAO;
import com.hostel.model.Room;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.*;
import java.util.List;

/**
 * ViewRoomsServlet.java
 * -------------------------------------------------
 * Handles GET requests to display all rooms in an
 * HTML table with Edit and Delete action buttons.
 * URL mapping: /ViewRooms
 *
 * Flow:
 *   1. Fetch all rooms from the database via RoomDAO.
 *   2. Write an HTML page with a styled table.
 *   3. Show a success/error banner from query param.
 * -------------------------------------------------
 */
@WebServlet("/ViewRooms")
public class ViewRoomsServlet extends HttpServlet {

    private final RoomDAO dao = new RoomDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ---- Step 1: Fetch all room records ----
        List<Room> rooms = dao.getAllRooms();

        // Optional success message passed as URL param
        String msg = request.getParameter("msg");

        // ---- Step 2: Write HTML response ----
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("  <title>View Rooms - Hostel Room Management System</title>");
        out.println("  <link rel='stylesheet' href='style.css'>");
        out.println("</head>");
        out.println("<body>");

        // -- Header --
        out.println("<div class='header'>");
        out.println("  <h1>🏨 Hostel Room Management System</h1>");
        out.println("  <p class='subtitle'>Manage all hostel rooms efficiently</p>");
        out.println("</div>");

        // -- Navigation --
        out.println("<div class='nav'>");
        out.println("  <a href='index.html?action=add' class='btn btn-primary'>➕ Add Room</a>");
        out.println("  <a href='ViewRooms'             class='btn btn-secondary'>📋 View Rooms</a>");
        out.println("</div>");

        // ---- Step 3: Show success/error banner ----
        if (msg != null) {
            String bannerClass = msg.contains("error") ? "banner banner-error" : "banner banner-success";
            String bannerText  = getBannerText(msg);
            out.println("<div class='" + bannerClass + "'>" + bannerText + "</div>");
        }

        // -- Section title --
        out.println("<div class='container'>");
        out.println("  <h2 class='section-title'>📋 All Rooms <span class='badge'>" + rooms.size() + "</span></h2>");

        if (rooms.isEmpty()) {
            out.println("  <p class='no-data'>No rooms found. <a href='index.html?action=add'>Add the first room</a>.</p>");
        } else {
            // -- Rooms table --
            out.println("  <div class='table-wrapper'>");
            out.println("  <table>");
            out.println("    <thead>");
            out.println("      <tr>");
            out.println("        <th>#</th>");
            out.println("        <th>Room Number</th>");
            out.println("        <th>Room Type</th>");
            out.println("        <th>Capacity</th>");
            out.println("        <th>Occupied Beds</th>");
            out.println("        <th>Available Beds</th>");
            out.println("        <th>Status</th>");
            out.println("        <th>Actions</th>");
            out.println("      </tr>");
            out.println("    </thead>");
            out.println("    <tbody>");

            // -- Row for each room --
            int sno = 1;
            for (Room room : rooms) {
                int available = room.getCapacity() - room.getOccupiedBeds();
                String statusClass = room.getStatus().equalsIgnoreCase("Full") ? "badge-full" : "badge-available";

                out.println("      <tr>");
                out.println("        <td>" + sno++ + "</td>");
                out.println("        <td><strong>" + escapeHtml(room.getRoomNumber()) + "</strong></td>");
                out.println("        <td>" + escapeHtml(room.getRoomType()) + "</td>");
                out.println("        <td>" + room.getCapacity() + "</td>");
                out.println("        <td>" + room.getOccupiedBeds() + "</td>");
                out.println("        <td>" + available + "</td>");
                out.println("        <td><span class='status-badge " + statusClass + "'>"
                                + escapeHtml(room.getStatus()) + "</span></td>");
                out.println("        <td class='action-btns'>");
                out.println("          <a href='index.html?action=edit&id=" + room.getRoomId() + "' class='btn btn-edit'>✏️ Edit</a>");
                out.println("          <a href='DeleteRoom?id=" + room.getRoomId() + "' class='btn btn-delete' "
                                + "onclick=\"return confirm('Delete Room " + escapeHtml(room.getRoomNumber()) + "? This cannot be undone.')\">🗑️ Delete</a>");
                out.println("        </td>");
                out.println("      </tr>");
            }

            out.println("    </tbody>");
            out.println("  </table>");
            out.println("  </div>"); // table-wrapper
        }

        out.println("</div>"); // container

        // -- Footer --
        out.println("<div class='footer'><p>&copy; 2024 Hostel Room Management System</p></div>");
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * Maps a msg param to a human-readable banner message.
     */
    private String getBannerText(String msg) {
        switch (msg) {
            case "add_success":    return "✅ Room added successfully!";
            case "update_success": return "✅ Room updated successfully!";
            case "delete_success": return "✅ Room deleted successfully!";
            case "add_error":      return "❌ Failed to add room. Please try again.";
            case "update_error":   return "❌ Failed to update room. Please try again.";
            case "delete_error":   return "❌ Failed to delete room. Please try again.";
            case "error_empty":    return "⚠️ Please fill in all required fields.";
            case "error_numeric":  return "⚠️ Capacity and occupied beds must be numbers.";
            case "error_overflow": return "⚠️ Occupied beds cannot exceed capacity.";
            default:               return msg;
        }
    }

    /**
     * Simple HTML escaping to prevent XSS.
     */
    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
}
