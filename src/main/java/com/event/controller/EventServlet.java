package com.event.controller;

import java.io.*;
import java.sql.Timestamp;
import java.util.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.event.model.*;

@WebServlet("/event/event.do")
public class EventServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");
		
		
		if ("getOne_For_Display".equals(action)) { // 來自select_page.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			try {
				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/
				String str = req.getParameter("eventId");
				if (str == null || (str.trim()).length() == 0) {
					errorMsgs.add("請輸入活動編號");
				}
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req.getRequestDispatcher("/event/select_page.jsp");
					failureView.forward(req, res);
					return;
				}
				
				Integer eventId = null;
				try {
					eventId = Integer.valueOf(str);
				} catch (Exception e) {
					errorMsgs.add("活動編號格式不正確");
				}
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req.getRequestDispatcher("/event/select_page.jsp");
					failureView.forward(req, res);
					return;
				}

				/***************************2.開始查詢資料*****************************************/
				EventService eventSvc = new EventService();
				EventVO eventVO = eventSvc.getOneEvent(eventId);
				if (eventVO == null) {
					errorMsgs.add("查無資料");
				}
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req.getRequestDispatcher("/event/select_page.jsp");
					failureView.forward(req, res);
					return;
				}
				
				/***************************3.查詢完成,準備轉交(Send the Success view)*************/
				req.setAttribute("eventVO", eventVO);
				String url = "/event/listOneEvent.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);
				successView.forward(req, res);

			} catch (Exception e) {
				errorMsgs.add("無法取得資料:" + e.getMessage());
				RequestDispatcher failureView = req.getRequestDispatcher("/event/select_page.jsp");
				failureView.forward(req, res);
			}
		}
		
		
		if ("getOne_For_Update".equals(action)) { // 來自listAllEvent.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);
			
			try {
				/***************************1.接收請求參數****************************************/
				Integer eventId = Integer.valueOf(req.getParameter("eventId"));
				
				/***************************2.開始查詢資料****************************************/
				EventService eventSvc = new EventService();
				EventVO eventVO = eventSvc.getOneEvent(eventId);
								
				/***************************3.查詢完成,準備轉交(Send the Success view)************/
				req.setAttribute("eventVO", eventVO);
				String url = "/event/update_event_input.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);
				successView.forward(req, res);

			} catch (Exception e) {
				errorMsgs.add("無法取得要修改的資料:" + e.getMessage());
				RequestDispatcher failureView = req.getRequestDispatcher("/event/listAllEvent.jsp");
				failureView.forward(req, res);
			}
		}
		
		
		if ("update".equals(action)) { // 來自update_event_input.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);
		
			try {
				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/
				Integer eventId = Integer.valueOf(req.getParameter("eventId").trim());
				
				Integer organizerId = Integer.valueOf(req.getParameter("organizerId").trim());
				Integer typeId = Integer.valueOf(req.getParameter("typeId").trim());
				
				String empIdStr = req.getParameter("empId").trim();
				Integer empId = empIdStr.isEmpty() ? null : Integer.valueOf(empIdStr);
				
				Integer status = Integer.valueOf(req.getParameter("status").trim());
				Integer reviewStatus = Integer.valueOf(req.getParameter("reviewStatus").trim());
				
				String title = req.getParameter("title").trim();
				if (title == null || title.trim().length() == 0) {
					errorMsgs.add("活動標題: 請勿空白");
				}
				
				String content = req.getParameter("content").trim();
				String place = req.getParameter("place").trim();
				if (place == null || place.trim().length() == 0) {
					errorMsgs.add("活動地點: 請勿空白");
				}

				Timestamp startedAt = null;
				Timestamp endedAt = null;
				Timestamp eventAt = null;
				Timestamp publishedAt = null;
				try {
					startedAt = Timestamp.valueOf(req.getParameter("startedAt").trim().replace("T", " ") + ":00");
					endedAt = Timestamp.valueOf(req.getParameter("endedAt").trim().replace("T", " ") + ":00");
					eventAt = Timestamp.valueOf(req.getParameter("eventAt").trim().replace("T", " ") + ":00");
					String pubStr = req.getParameter("publishedAt").trim();
					if (!pubStr.isEmpty()) {
						publishedAt = Timestamp.valueOf(pubStr.replace("T", " ") + ":00");
					}
				} catch (Exception e) {
					errorMsgs.add("日期格式不正確");
				}

				EventVO eventVO = new EventVO();
				eventVO.setEventId(eventId);
				eventVO.setOrganizerId(organizerId);
				eventVO.setTypeId(typeId);
				eventVO.setEmpId(empId);
				eventVO.setStatus(status);
				eventVO.setReviewStatus(reviewStatus);
				eventVO.setTitle(title);
				eventVO.setContent(content);
				eventVO.setPlace(place);
				eventVO.setStartedAt(startedAt);
				eventVO.setEndedAt(endedAt);
				eventVO.setEventAt(eventAt);
				eventVO.setPublishedAt(publishedAt);

				if (!errorMsgs.isEmpty()) {
					req.setAttribute("eventVO", eventVO);
					RequestDispatcher failureView = req.getRequestDispatcher("/event/update_event_input.jsp");
					failureView.forward(req, res);
					return;
				}
				
				/***************************2.開始修改資料*****************************************/
				EventService eventSvc = new EventService();
				eventVO = eventSvc.updateEvent(eventId, organizerId, typeId, empId, status, 
					reviewStatus, title, content, place, startedAt, endedAt, eventAt, publishedAt);
				
				/***************************3.修改完成,準備轉交(Send the Success view)*************/
				req.setAttribute("eventVO", eventVO);
				String url = "/event/listOneEvent.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);
				successView.forward(req, res);

			} catch (Exception e) {
				errorMsgs.add("修改資料失敗:"+e.getMessage());
				RequestDispatcher failureView = req.getRequestDispatcher("/event/update_event_input.jsp");
				failureView.forward(req, res);
			}
		}

		
        if ("insert".equals(action)) { // 來自addEvent.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			try {
				/***********************1.接收請求參數 - 輸入格式的錯誤處理*************************/
				Integer organizerId = Integer.valueOf(req.getParameter("organizerId").trim());
				Integer typeId = Integer.valueOf(req.getParameter("typeId").trim());
				
				String empIdStr = req.getParameter("empId").trim();
				Integer empId = empIdStr.isEmpty() ? null : Integer.valueOf(empIdStr);
				
				Integer status = Integer.valueOf(req.getParameter("status").trim());
				Integer reviewStatus = Integer.valueOf(req.getParameter("reviewStatus").trim());
				
				String title = req.getParameter("title").trim();
				if (title == null || title.trim().length() == 0) {
					errorMsgs.add("活動標題: 請勿空白");
				}
				
				String content = req.getParameter("content").trim();
				String place = req.getParameter("place").trim();
				if (place == null || place.trim().length() == 0) {
					errorMsgs.add("活動地點: 請勿空白");
				}

				Timestamp startedAt = null;
				Timestamp endedAt = null;
				Timestamp eventAt = null;
				Timestamp publishedAt = null;
				try {
					startedAt = Timestamp.valueOf(req.getParameter("startedAt").trim().replace("T", " ") + ":00");
					endedAt = Timestamp.valueOf(req.getParameter("endedAt").trim().replace("T", " ") + ":00");
					eventAt = Timestamp.valueOf(req.getParameter("eventAt").trim().replace("T", " ") + ":00");
					String pubStr = req.getParameter("publishedAt").trim();
					if (!pubStr.isEmpty()) {
						publishedAt = Timestamp.valueOf(pubStr.replace("T", " ") + ":00");
					}
				} catch (Exception e) {
					errorMsgs.add("日期格式不正確");
				}

				EventVO eventVO = new EventVO();
				eventVO.setOrganizerId(organizerId);
				eventVO.setTypeId(typeId);
				eventVO.setEmpId(empId);
				eventVO.setStatus(status);
				eventVO.setReviewStatus(reviewStatus);
				eventVO.setTitle(title);
				eventVO.setContent(content);
				eventVO.setPlace(place);
				eventVO.setStartedAt(startedAt);
				eventVO.setEndedAt(endedAt);
				eventVO.setEventAt(eventAt);
				eventVO.setPublishedAt(publishedAt);

				if (!errorMsgs.isEmpty()) {
					req.setAttribute("eventVO", eventVO);
					RequestDispatcher failureView = req.getRequestDispatcher("/event/addEvent.jsp");
					failureView.forward(req, res);
					return;
				}
				
				/***************************2.開始新增資料***************************************/
				EventService eventSvc = new EventService();
				eventVO = eventSvc.addEvent(organizerId, typeId, empId, status, reviewStatus, 
					title, content, place, startedAt, endedAt, eventAt, publishedAt);
				
				/***************************3.新增完成,準備轉交(Send the Success view)***********/
				String url = "/event/listAllEvent.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);
				successView.forward(req, res);
				
			} catch (Exception e) {
				errorMsgs.add("新增資料失敗:"+e.getMessage());
				RequestDispatcher failureView = req.getRequestDispatcher("/event/addEvent.jsp");
				failureView.forward(req, res);
			}
		}
		
		
		if ("delete".equals(action)) { // 來自listAllEvent.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);
	
			try {
				/***************************1.接收請求參數***************************************/
				Integer eventId = Integer.valueOf(req.getParameter("eventId"));
	
				/***************************2.開始刪除資料***************************************/
				EventService eventSvc = new EventService();
				eventSvc.deleteEvent(eventId);
	
				/***************************3.刪除完成,準備轉交(Send the Success view)***********/
				String url = "/event/listAllEvent.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);
				successView.forward(req, res);
	
			} catch (Exception e) {
				errorMsgs.add("刪除資料失敗:"+e.getMessage());
				RequestDispatcher failureView = req.getRequestDispatcher("/event/listAllEvent.jsp");
				failureView.forward(req, res);
			}
		}
	}
}
