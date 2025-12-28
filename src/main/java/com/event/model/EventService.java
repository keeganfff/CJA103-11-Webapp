package com.event.model;

import java.sql.Timestamp;
import java.util.List;

public class EventService {

	private EventDAO_interface dao;

	public EventService() {
		dao = new EventJDBCDAO();
	}

	public EventVO addEvent(Integer organizerId, Integer typeId, Integer empId,
			Integer status, Integer reviewStatus, String title, String content,
			String place, Timestamp startedAt, Timestamp endedAt, 
			Timestamp eventAt, Timestamp publishedAt) {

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
		dao.insert(eventVO);

		return eventVO;
	}

	public EventVO updateEvent(Integer eventId, Integer organizerId, Integer typeId, 
			Integer empId, Integer status, Integer reviewStatus, String title, 
			String content, String place, Timestamp startedAt, Timestamp endedAt, 
			Timestamp eventAt, Timestamp publishedAt) {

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
		dao.update(eventVO);

		return eventVO;
	}

	public void deleteEvent(Integer eventId) {
		dao.delete(eventId);
	}

	public EventVO getOneEvent(Integer eventId) {
		return dao.findByPrimaryKey(eventId);
	}

	public List<EventVO> getAll() {
		return dao.getAll();
	}
}
