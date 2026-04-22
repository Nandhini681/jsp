package com.hotel.servlet;

import com.hotel.dao.BookingDAO;
import com.hotel.dao.RoomDAO;
import com.hotel.model.Booking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

/**
 * Main Booking Controller Servlet.
 * Handles all booking-related HTTP requests.
 * 
 * URL Patterns:
 *   GET  /booking          → Dashboard (list all bookings)
 *   GET  /booking?action=new   → Show booking form
 *   GET  /booking?action=edit&id=X → Show edit form
 *   GET  /booking?action=delete&id=X → Delete booking
 *   GET  /booking?action=view&id=X  → View booking details
 *   GET  /booking?action=status&id=X&status=Y → Update status
 *   GET  /booking?action=search&q=keyword → Search bookings
 *   POST /booking          → Create or Update booking
 */
@WebServlet(name = "BookingServlet", urlPatterns = {"/booking", "/dashboard"})
public class BookingServlet extends HttpServlet {

    private BookingDAO bookingDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
        bookingDAO = new BookingDAO();
        roomDAO = new RoomDAO();
        System.out.println("[BookingServlet] Initialized successfully.");
    }

    // ==================== GET Handler ====================
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                showNewBookingForm(req, resp);
                break;
            case "edit":
                showEditForm(req, resp);
                break;
            case "delete":
                deleteBooking(req, resp);
                break;
            case "view":
                viewBooking(req, resp);
                break;
            case "status":
                updateStatus(req, resp);
                break;
            case "search":
                searchBookings(req, resp);
                break;
            case "filter":
                filterBookings(req, resp);
                break;
            default:
                listBookings(req, resp);
                break;
        }
    }

    // ==================== POST Handler ====================
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("update".equals(action)) {
            processUpdateBooking(req, resp);
        } else {
            processCreateBooking(req, resp);
        }
    }

    // ==================== Action Handlers ====================

    /** Shows the dashboard with all bookings and stats */
    private void listBookings(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Booking> bookings = bookingDAO.getAllBookings();
        int[] stats = bookingDAO.getBookingStats();

        req.setAttribute("bookings", bookings);
        req.setAttribute("totalBookings", stats[0]);
        req.setAttribute("confirmedBookings", stats[1]);
        req.setAttribute("pendingBookings", stats[2]);
        req.setAttribute("checkedInBookings", stats[3]);
        req.setAttribute("cancelledBookings", stats[4]);

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }

    /** Shows the new booking form */
    private void showNewBookingForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("rooms", roomDAO.getAllRooms());
        req.getRequestDispatcher("/WEB-INF/views/booking-form.jsp").forward(req, resp);
    }

    /** Shows the edit booking form */
    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/booking");
            return;
        }

        int id = Integer.parseInt(idStr);
        Booking booking = bookingDAO.getBookingById(id);

        if (booking == null) {
            setFlashMessage(req, "error", "Booking not found.");
            resp.sendRedirect(req.getContextPath() + "/booking");
            return;
        }

        req.setAttribute("booking", booking);
        req.setAttribute("rooms", roomDAO.getAllRooms());
        req.getRequestDispatcher("/WEB-INF/views/edit-booking.jsp").forward(req, resp);
    }

    /** Shows booking detail view */
    private void viewBooking(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Booking booking = bookingDAO.getBookingById(id);

        if (booking == null) {
            setFlashMessage(req, "error", "Booking not found.");
            resp.sendRedirect(req.getContextPath() + "/booking");
            return;
        }

        req.setAttribute("booking", booking);
        req.getRequestDispatcher("/WEB-INF/views/view-booking.jsp").forward(req, resp);
    }

    /** Handles booking deletion */
    private void deleteBooking(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        boolean deleted = bookingDAO.deleteBooking(id);

        HttpSession session = req.getSession();
        if (deleted) {
            session.setAttribute("flashType", "success");
            session.setAttribute("flashMessage", "Booking deleted successfully.");
        } else {
            session.setAttribute("flashType", "error");
            session.setAttribute("flashMessage", "Failed to delete booking.");
        }

        resp.sendRedirect(req.getContextPath() + "/booking");
    }

    /** Updates booking status (AJAX-friendly) */
    private void updateStatus(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String status = req.getParameter("status");

        boolean updated = bookingDAO.updateBookingStatus(id, status);

        HttpSession session = req.getSession();
        if (updated) {
            session.setAttribute("flashType", "success");
            session.setAttribute("flashMessage", "Status updated to '" + status + "' successfully.");
        } else {
            session.setAttribute("flashType", "error");
            session.setAttribute("flashMessage", "Failed to update status.");
        }

        resp.sendRedirect(req.getContextPath() + "/booking");
    }

    /** Searches bookings by keyword */
    private void searchBookings(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("q");
        List<Booking> bookings;

        if (keyword != null && !keyword.trim().isEmpty()) {
            bookings = bookingDAO.searchBookings(keyword.trim());
        } else {
            bookings = bookingDAO.getAllBookings();
        }

        int[] stats = bookingDAO.getBookingStats();

        req.setAttribute("bookings", bookings);
        req.setAttribute("searchKeyword", keyword);
        req.setAttribute("totalBookings", stats[0]);
        req.setAttribute("confirmedBookings", stats[1]);
        req.setAttribute("pendingBookings", stats[2]);
        req.setAttribute("checkedInBookings", stats[3]);
        req.setAttribute("cancelledBookings", stats[4]);

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }

    /** Filters bookings by status */
    private void filterBookings(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String status = req.getParameter("status");
        List<Booking> bookings;

        if (status != null && !status.isEmpty() && !status.equals("All")) {
            bookings = bookingDAO.getBookingsByStatus(status);
        } else {
            bookings = bookingDAO.getAllBookings();
        }

        int[] stats = bookingDAO.getBookingStats();

        req.setAttribute("bookings", bookings);
        req.setAttribute("filterStatus", status);
        req.setAttribute("totalBookings", stats[0]);
        req.setAttribute("confirmedBookings", stats[1]);
        req.setAttribute("pendingBookings", stats[2]);
        req.setAttribute("checkedInBookings", stats[3]);
        req.setAttribute("cancelledBookings", stats[4]);

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }

    /** Processes the create booking form submission */
    private void processCreateBooking(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Booking booking = buildBookingFromRequest(req);
            booking.setBookingStatus("Pending");

            // Calculate total amount based on room type and nights
            double pricePerNight = roomDAO.getPriceByRoomType(booking.getRoomType());
            long nights = booking.getNumberOfNights();
            booking.setTotalAmount(pricePerNight * nights);

            boolean created = bookingDAO.createBooking(booking);

            HttpSession session = req.getSession();
            if (created) {
                session.setAttribute("flashType", "success");
                session.setAttribute("flashMessage", "Booking created successfully! Confirmation will be sent to " + booking.getEmail());
            } else {
                session.setAttribute("flashType", "error");
                session.setAttribute("flashMessage", "Failed to create booking. Please try again.");
            }

            resp.sendRedirect(req.getContextPath() + "/booking");

        } catch (Exception e) {
            req.setAttribute("error", "Invalid form data: " + e.getMessage());
            req.setAttribute("rooms", roomDAO.getAllRooms());
            req.getRequestDispatcher("/WEB-INF/views/booking-form.jsp").forward(req, resp);
        }
    }

    /** Processes the update booking form submission */
    private void processUpdateBooking(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            Booking booking = buildBookingFromRequest(req);
            booking.setId(Integer.parseInt(req.getParameter("id")));
            booking.setBookingStatus(req.getParameter("bookingStatus"));

            // Recalculate total
            double pricePerNight = roomDAO.getPriceByRoomType(booking.getRoomType());
            long nights = booking.getNumberOfNights();
            booking.setTotalAmount(pricePerNight * nights);

            boolean updated = bookingDAO.updateBooking(booking);

            HttpSession session = req.getSession();
            if (updated) {
                session.setAttribute("flashType", "success");
                session.setAttribute("flashMessage", "Booking updated successfully!");
            } else {
                session.setAttribute("flashType", "error");
                session.setAttribute("flashMessage", "Failed to update booking.");
            }

            resp.sendRedirect(req.getContextPath() + "/booking");

        } catch (Exception e) {
            req.setAttribute("error", "Invalid form data: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/edit-booking.jsp").forward(req, resp);
        }
    }

    // ==================== Helpers ====================

    /** Builds a Booking object from request parameters */
    private Booking buildBookingFromRequest(HttpServletRequest req) {
        Booking booking = new Booking();
        booking.setGuestName(req.getParameter("guestName").trim());
        booking.setEmail(req.getParameter("email").trim());
        booking.setPhone(req.getParameter("phone").trim());
        booking.setRoomType(req.getParameter("roomType"));
        booking.setCheckInDate(Date.valueOf(req.getParameter("checkInDate")));
        booking.setCheckOutDate(Date.valueOf(req.getParameter("checkOutDate")));
        booking.setNumGuests(Integer.parseInt(req.getParameter("numGuests")));

        String specialRequests = req.getParameter("specialRequests");
        booking.setSpecialRequests(specialRequests != null ? specialRequests.trim() : "");

        return booking;
    }

    /** Sets a flash message in session */
    private void setFlashMessage(HttpServletRequest req, String type, String message) {
        HttpSession session = req.getSession();
        session.setAttribute("flashType", type);
        session.setAttribute("flashMessage", message);
    }
}
